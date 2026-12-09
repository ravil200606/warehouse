package com.example.warehouse.entity;

public enum OperationType {
    ISSUE("Выдача"),
    RETURN("Возврат");

    private final String label;

    OperationType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
