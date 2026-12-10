package com.example.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @Operation(summary = "Страница входа")
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @Operation(summary = "Страница отказа в доступе")
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/403";
    }
}
