package com.example.warehouse.dto;

import com.example.warehouse.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryForm {

    private Long id;

    @NotBlank(message = "Название категории обязательно.")
    @Size(max = 100, message = "Название не должно быть длиннее 100 символов.")
    private String name;

    @Size(max = 500, message = "Описание не должно быть длиннее 500 символов.")
    private String description;

    public static CategoryForm from(Category category) {
        CategoryForm form = new CategoryForm();
        form.setId(category.getId());
        form.setName(category.getName());
        form.setDescription(category.getDescription());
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
