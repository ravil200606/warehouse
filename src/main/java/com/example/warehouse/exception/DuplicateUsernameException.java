package com.example.warehouse.exception;

public class DuplicateUsernameException extends BusinessException {

    public DuplicateUsernameException(String username) {
        super("Пользователь с логином «" + username + "» уже существует.");
    }
}
