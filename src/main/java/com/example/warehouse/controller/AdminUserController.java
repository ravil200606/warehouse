package com.example.warehouse.controller;

import com.example.warehouse.dto.UserForm;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateUsernameException;
import com.example.warehouse.security.WarehouseUserDetails;
import com.example.warehouse.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "users/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("userForm") UserForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "users/form";
        }
        try {
            userService.create(form);
        } catch (DuplicateUsernameException ex) {
            bindingResult.rejectValue("username", "duplicate", ex.getMessage());
            return "users/form";
        }
        redirectAttributes.addFlashAttribute("message", "Пользователь создан.");
        return "redirect:/admin/users";
    }

    @PostMapping("/{id}/toggle-active")
    public String toggleActive(@PathVariable Long id,
                               @AuthenticationPrincipal WarehouseUserDetails currentUser,
                               RedirectAttributes redirectAttributes) {
        try {
            userService.toggleActive(id, currentUser.getUsername());
        } catch (BusinessException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/admin/users";
        }
        redirectAttributes.addFlashAttribute("message", "Статус пользователя изменён.");
        return "redirect:/admin/users";
    }
}
