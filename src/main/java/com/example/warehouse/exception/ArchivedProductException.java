package com.example.warehouse.exception;

public class ArchivedProductException extends BusinessException {

    public ArchivedProductException(String productName) {
        super("Товар «" + productName + "» архивирован. Складские операции недоступны.");
    }
}
