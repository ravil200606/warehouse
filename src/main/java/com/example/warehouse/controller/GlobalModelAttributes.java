package com.example.warehouse.controller;

import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.security.WarehouseUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("currentUser")
    public WarehouseUserDetails currentUser(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof WarehouseUserDetails details) {
            return details;
        }
        return null;
    }

    @ModelAttribute("unitOptions")
    public Unit[] unitOptions() {
        return Unit.values();
    }

    @ModelAttribute("roleOptions")
    public Role[] roleOptions() {
        return Role.values();
    }
}
