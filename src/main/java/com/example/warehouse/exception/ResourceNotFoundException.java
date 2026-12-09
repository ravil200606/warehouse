package com.example.warehouse.exception;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException product(Long id) {
        return new ResourceNotFoundException("Товар не найден (id=" + id + ").");
    }

    public static ResourceNotFoundException category(Long id) {
        return new ResourceNotFoundException("Категория не найдена (id=" + id + ").");
    }

    public static ResourceNotFoundException user(Long id) {
        return new ResourceNotFoundException("Пользователь не найден (id=" + id + ").");
    }
}
