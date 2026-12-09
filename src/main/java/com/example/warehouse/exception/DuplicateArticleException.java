package com.example.warehouse.exception;

public class DuplicateArticleException extends BusinessException {

    public DuplicateArticleException(String article) {
        super("Товар с артикулом «" + article + "» уже существует.");
    }
}
