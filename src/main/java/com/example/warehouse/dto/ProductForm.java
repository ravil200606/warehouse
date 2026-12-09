package com.example.warehouse.dto;

import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Unit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductForm {

    private Long id;

    @NotBlank(message = "Название обязательно.")
    @Size(max = 150, message = "Название не должно быть длиннее 150 символов.")
    private String name;

    @NotBlank(message = "Артикул обязателен.")
    @Size(max = 50, message = "Артикул не должен быть длиннее 50 символов.")
    private String article;

    @NotNull(message = "Выберите категорию.")
    private Long categoryId;

    @NotNull(message = "Выберите единицу измерения.")
    private Unit unit;

    @Size(max = 500, message = "Описание не должно быть длиннее 500 символов.")
    private String description;

    public static ProductForm from(Product product) {
        ProductForm form = new ProductForm();
        form.setId(product.getId());
        form.setName(product.getName());
        form.setArticle(product.getArticle());
        form.setCategoryId(product.getCategory().getId());
        form.setUnit(product.getUnit());
        form.setDescription(product.getDescription());
        return form;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArticle() {
        return article;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
