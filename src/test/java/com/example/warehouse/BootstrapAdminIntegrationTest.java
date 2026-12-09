package com.example.warehouse;

import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "warehouse.bootstrap-admin.enabled=true",
        "warehouse.bootstrap-admin.username=bootstrap_admin",
        "warehouse.bootstrap-admin.password=ADMIN",
        "warehouse.bootstrap-admin.display-name=Стартовый администратор",
        "warehouse.demo-data.enabled=false"
})
@AutoConfigureMockMvc
@ActiveProfiles("test")
class BootstrapAdminIntegrationTest {

    private static final String USERNAME = "bootstrap_admin";
    private static final String START_PASSWORD = "ADMIN";
    private static final String NEW_PASSWORD = "newAdminPassword123";

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void bootstrapCreatesAdminWithForcedPasswordChangeAndPopup() throws Exception {
        User admin = userRepository.findByUsername(USERNAME).orElseThrow();
        assertThat(admin.getRole()).isEqualTo(Role.ADMIN);
        assertThat(admin.isActive()).isTrue();
        assertThat(admin.isMustChangePassword()).isTrue();
        assertThat(passwordEncoder.matches(START_PASSWORD, admin.getPassword())).isTrue();

        MvcResult loginResult = mockMvc.perform(formLogin().user(USERNAME).password(START_PASSWORD))
                .andExpect(authenticated().withUsername(USERNAME))
                .andReturn();
        MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);
        assertThat(session).isNotNull();

        mockMvc.perform(get("/").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Смените стартовый пароль")))
                .andExpect(content().string(containsString("Сменить пароль")));

        mockMvc.perform(post("/profile/password")
                        .session(session)
                        .with(csrf())
                        .param("currentPassword", START_PASSWORD)
                        .param("newPassword", NEW_PASSWORD)
                        .param("confirmPassword", NEW_PASSWORD))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        User updated = userRepository.findById(admin.getId()).orElseThrow();
        assertThat(updated.isMustChangePassword()).isFalse();
        assertThat(passwordEncoder.matches(NEW_PASSWORD, updated.getPassword())).isTrue();

        mockMvc.perform(get("/").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Смените стартовый пароль"))));
    }
}
