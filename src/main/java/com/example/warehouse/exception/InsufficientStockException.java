package com.example.warehouse.exception;

public class InsufficientStockException extends BusinessException {

    private final int available;
    private final int requested;

    public InsufficientStockException(int available, int requested) {
        super("Недостаточно товара на складе. Доступно: " + available + ", запрошено: " + requested + ".");
        this.available = available;
        this.requested = requested;
    }

    public int getAvailable() {
        return available;
    }

    public int getRequested() {
        return requested;
    }
}
