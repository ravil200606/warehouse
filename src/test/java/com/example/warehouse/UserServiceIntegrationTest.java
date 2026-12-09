package com.example.warehouse;

import com.example.warehouse.dto.ChangePasswordForm;
import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateUsernameException;
import com.example.warehouse.exception.InvalidPasswordException;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UserServiceIntegrationTest {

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
        String token = UUID.randomUUID().toString().substring(0, 8);
        admin = userService.create(userForm("admin_" + token, "Администратор", Role.ADMIN, "password123"));
        employee = userService.create(userForm("employee_" + token, "Сотрудник", Role.EMPLOYEE, "password123"));
    }

    @Test
    void createdPasswordIsHashed() {
        User stored = userRepository.findById(employee.getId()).orElseThrow();
        assertThat(stored.getPassword()).isNotEqualTo("password123");
        assertThat(passwordEncoder.matches("password123", stored.getPassword())).isTrue();
    }

    @Test
    void duplicateUsernameIsRejectedIgnoringCase() {
        UserForm duplicate = userForm(admin.getUsername().toUpperCase(), "Другой", Role.EMPLOYEE, "password123");

        assertThatThrownBy(() -> userService.create(duplicate))
                .isInstanceOf(DuplicateUsernameException.class);
    }

    @Test
    void changePasswordUpdatesHashAndClearsFlag() {
        admin.setMustChangePassword(true);
        userRepository.saveAndFlush(admin);

        ChangePasswordForm form = passwordForm("password123", "newPassword123", "newPassword123");
        userService.changePassword(admin.getUsername(), form);

        User updated = userRepository.findById(admin.getId()).orElseThrow();
        assertThat(passwordEncoder.matches("newPassword123", updated.getPassword())).isTrue();
        assertThat(updated.isMustChangePassword()).isFalse();
    }

    @Test
    void changePasswordRejectsWrongCurrentPassword() {
        ChangePasswordForm form = passwordForm("wrongPassword", "newPassword123", "newPassword123");

        assertThatThrownBy(() -> userService.changePassword(employee.getUsername(), form))
                .isInstanceOf(InvalidPasswordException.class)
                .hasMessageContaining("Текущий пароль");
    }

    @Test
    void changePasswordRejectsMismatchedConfirmation() {
        ChangePasswordForm form = passwordForm("password123", "newPassword123", "anotherPassword123");

        assertThatThrownBy(() -> userService.changePassword(employee.getUsername(), form))
                .isInstanceOf(InvalidPasswordException.class)
                .hasMessageContaining("не совпадают");
    }

    @Test
    void userCannotDeactivateOwnAccount() {
        assertThatThrownBy(() -> userService.toggleActive(employee.getId(), employee.getUsername()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("собственную");
    }

    @Test
    void lastActiveAdminCannotBeDeactivated() {
        assertThatThrownBy(() -> userService.toggleActive(admin.getId(), employee.getUsername()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("последнего активного администратора");
    }

    @Test
    void employeeCanBeDeactivatedAndActivated() {
        userService.toggleActive(employee.getId(), admin.getUsername());
        assertThat(userRepository.findById(employee.getId()).orElseThrow().isActive()).isFalse();

        userService.toggleActive(employee.getId(), admin.getUsername());
        assertThat(userRepository.findById(employee.getId()).orElseThrow().isActive()).isTrue();
    }

    private UserForm userForm(String username, String displayName, Role role, String password) {
        UserForm form = new UserForm();
        form.setUsername(username);
        form.setDisplayName(displayName);
        form.setRole(role);
        form.setPassword(password);
        return form;
    }

    private ChangePasswordForm passwordForm(String current, String newPassword, String confirm) {
        ChangePasswordForm form = new ChangePasswordForm();
        form.setCurrentPassword(current);
        form.setNewPassword(newPassword);
        form.setConfirmPassword(confirm);
        return form;
    }
}
