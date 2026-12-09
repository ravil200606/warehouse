package com.example.warehouse.exception;

public class InvalidPasswordException extends BusinessException {

    public InvalidPasswordException(String message) {
        super(message);
    }
}
