package com.example.warehouse.exception;

public class DuplicateCategoryException extends BusinessException {

    public DuplicateCategoryException(String name) {
        super("Категория «" + name + "» уже существует.");
    }
}
