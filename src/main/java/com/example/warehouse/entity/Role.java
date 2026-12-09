package com.example.warehouse.entity;

public enum Role {
    ADMIN("Администратор"),
    EMPLOYEE("Сотрудник");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
