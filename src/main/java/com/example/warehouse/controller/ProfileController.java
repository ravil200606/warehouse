package com.example.warehouse.controller;

import com.example.warehouse.dto.ChangePasswordForm;
import com.example.warehouse.exception.InvalidPasswordException;
import com.example.warehouse.security.WarehouseUserDetails;
import com.example.warehouse.security.WarehouseUserDetailsService;
import com.example.warehouse.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile/password")
public class ProfileController {

    private final UserService userService;
    private final WarehouseUserDetailsService userDetailsService;

    public ProfileController(UserService userService, WarehouseUserDetailsService userDetailsService) {
        this.userService = userService;
        this.userDetailsService = userDetailsService;
    }

    @GetMapping
    public String form(Model model) {
        model.addAttribute("passwordForm", new ChangePasswordForm());
        return "profile/password";
    }

    @PostMapping
    public String change(@Valid @ModelAttribute("passwordForm") ChangePasswordForm form,
                         BindingResult bindingResult,
                         Authentication authentication,
                         HttpServletRequest request,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "profile/password";
        }
        try {
            userService.changePassword(authentication.getName(), form);
        } catch (InvalidPasswordException ex) {
            bindingResult.reject("password", ex.getMessage());
            return "profile/password";
        }

        WarehouseUserDetails updated = (WarehouseUserDetails)
                userDetailsService.loadUserByUsername(authentication.getName());
        UsernamePasswordAuthenticationToken newAuthentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        updated, null, updated.getAuthorities());
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(newAuthentication);
        SecurityContextHolder.setContext(context);
        request.getSession(true).setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

        redirectAttributes.addFlashAttribute("message", "Пароль изменён.");
        return "redirect:/";
    }
}
