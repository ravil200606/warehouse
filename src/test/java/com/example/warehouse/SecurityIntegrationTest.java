package com.example.warehouse;

import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private User admin;
    private User employee;

    @BeforeEach
    void setUp() {
        admin = userService.create(userForm("security_admin", Role.ADMIN, "password123"));
        employee = userService.create(userForm("security_employee", Role.EMPLOYEE, "password123"));
    }

    @Test
    void anonymousUserIsRedirectedToLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    void loginPageIsPublic() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Вход в систему")));
    }

    @Test
    void employeeCanOpenCatalogAndJournal() throws Exception {
        mockMvc.perform(get("/").with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isOk());
        mockMvc.perform(get("/operations").with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isOk());
    }

    @Test
    void employeeCannotOpenAdminPages() throws Exception {
        mockMvc.perform(get("/admin/products").with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/admin/categories").with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/admin/users").with(user("employee").roles("EMPLOYEE")))
                .andExpect(status().isForbidden());
    }

    @Test
    void employeeCannotPostAdminAction() throws Exception {
        mockMvc.perform(post("/admin/products")
                        .with(user("employee").roles("EMPLOYEE"))
                        .with(csrf())
                        .param("name", "Товар")
                        .param("article", "HACK-001")
                        .param("categoryId", "1")
                        .param("unit", "PIECE"))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCanOpenAdminPages() throws Exception {
        mockMvc.perform(get("/admin/products").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());
        mockMvc.perform(get("/admin/categories").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());
        mockMvc.perform(get("/admin/users").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());
    }

    @Test
    void realLoginWithValidCredentialsWorks() throws Exception {
        mockMvc.perform(formLogin().user(admin.getUsername()).password("password123"))
                .andExpect(authenticated().withUsername(admin.getUsername()));
    }

    @Test
    void loginWithWrongPasswordFails() throws Exception {
        mockMvc.perform(formLogin().user(employee.getUsername()).password("wrongPassword"))
                .andExpect(unauthenticated());
    }

    @Test
    void inactiveUserCannotLogin() throws Exception {
        employee.setActive(false);
        userRepository.saveAndFlush(employee);

        mockMvc.perform(formLogin().user(employee.getUsername()).password("password123"))
                .andExpect(unauthenticated());
    }

    @Test
    void logoutWorks() throws Exception {
        mockMvc.perform(post("/logout").with(user("employee").roles("EMPLOYEE")).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout"));
    }

    @Test
    void passwordChangeEndpointUpdatesPasswordAndClearsFlag() throws Exception {
        employee.setMustChangePassword(true);
        userRepository.saveAndFlush(employee);

        mockMvc.perform(post("/profile/password")
                        .with(user(employee.getUsername()))
                        .with(csrf())
                        .param("currentPassword", "password123")
                        .param("newPassword", "newPassword123")
                        .param("confirmPassword", "newPassword123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        User updated = userRepository.findById(employee.getId()).orElseThrow();
        assertThat(updated.isMustChangePassword()).isFalse();
        assertThat(passwordEncoder.matches("newPassword123", updated.getPassword())).isTrue();
    }

    private UserForm userForm(String username, Role role, String password) {
        UserForm form = new UserForm();
        form.setUsername(username);
        form.setDisplayName(username);
        form.setRole(role);
        form.setPassword(password);
        return form;
    }
}
