package com.example.warehouse.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ReturnForm {

    @NotNull(message = "Укажите количество.")
    @Positive(message = "Количество должно быть больше нуля.")
    @Max(value = 1_000_000, message = "Количество слишком велико.")
    private Integer quantity;

    @NotBlank(message = "Укажите, кто возвращает товар.")
    @Size(max = 120, message = "Поле не должно быть длиннее 120 символов.")
    private String recipient;

    @Size(max = 500, message = "Комментарий не должен быть длиннее 500 символов.")
    private String comment;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
