package com.example.warehouse.dto;

import com.example.warehouse.entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserForm {

    @NotBlank(message = "Логин обязателен.")
    @Size(max = 50, message = "Логин не должен быть длиннее 50 символов.")
    @Pattern(regexp = "[A-Za-z0-9_.-]+",
            message = "Логин может содержать только латинские буквы, цифры, точку, дефис и подчёркивание.")
    private String username;

    @NotBlank(message = "Имя обязательно.")
    @Size(max = 100, message = "Имя не должно быть длиннее 100 символов.")
    private String displayName;

    @NotNull(message = "Выберите роль.")
    private Role role;

    @NotBlank(message = "Пароль обязателен.")
    @Size(min = 8, max = 100, message = "Пароль должен быть от 8 до 100 символов.")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
