package com.example.warehouse.service;

import com.example.warehouse.dto.ChangePasswordForm;
import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateUsernameException;
import com.example.warehouse.exception.InvalidPasswordException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAllByOrderByUsernameAsc();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.user(id));
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь «" + username + "» не найден."));
    }

    @Transactional(readOnly = true)
    public User findActiveByUsername(String username) {
        User user = findByUsername(username);
        if (!user.isActive()) {
            throw new BusinessException("Учётная запись «" + username + "» деактивирована.");
        }
        return user;
    }

    @Transactional
    public User create(UserForm form) {
        String username = form.getUsername().trim();
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new DuplicateUsernameException(username);
        }
        User user = new User(
                username,
                passwordEncoder.encode(form.getPassword()),
                form.getDisplayName().trim(),
                form.getRole());
        return userRepository.save(user);
    }

    @Transactional
    public User toggleActive(Long userId, String currentUsername) {
        User user = findById(userId);
        if (user.getUsername().equals(currentUsername)) {
            throw new BusinessException("Нельзя деактивировать собственную учётную запись.");
        }
        if (user.isActive() && user.getRole() == Role.ADMIN
                && userRepository.countByRoleAndActiveTrue(Role.ADMIN) <= 1) {
            throw new BusinessException("Нельзя деактивировать последнего активного администратора.");
        }
        user.setActive(!user.isActive());
        return user;
    }

    @Transactional
    public void changePassword(String username, ChangePasswordForm form) {
        User user = findByUsername(username);
        if (!passwordEncoder.matches(form.getCurrentPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Текущий пароль указан неверно.");
        }
        if (!form.getNewPassword().equals(form.getConfirmPassword())) {
            throw new InvalidPasswordException("Новый пароль и подтверждение не совпадают.");
        }
        if (passwordEncoder.matches(form.getNewPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Новый пароль должен отличаться от текущего.");
        }
        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
        user.setMustChangePassword(false);
    }

    @Transactional
    public boolean createAdminIfNoUsers(String username, String rawPassword, String displayName) {
        if (userRepository.count() > 0) {
            return false;
        }
        User admin = new User(
                username.trim(),
                passwordEncoder.encode(rawPassword),
                displayName.trim(),
                Role.ADMIN);
        admin.setMustChangePassword(true);
        userRepository.save(admin);
        return true;
    }
}
