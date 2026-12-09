package com.example.warehouse.entity;

public enum Unit {
    PIECE("шт."),
    KILOGRAM("кг"),
    LITER("л"),
    METER("м"),
    PACK("упак.");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
