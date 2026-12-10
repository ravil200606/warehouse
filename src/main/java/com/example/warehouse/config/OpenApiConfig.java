package com.example.warehouse.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Склад — веб-маршруты",
        description = "Приложение возвращает HTML-страницы и перенаправления, а не данные JSON. "
                + "Маршруты /admin/** требуют роль ADMIN. Для отправки форм используется CSRF-токен. "
                + "Успешная отправка формы обычно приводит к перенаправлению, "
                + "а при ошибках валидации приложение показывает форму повторно."))
public class OpenApiConfig {
}
