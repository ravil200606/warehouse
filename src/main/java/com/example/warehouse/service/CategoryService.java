package com.example.warehouse.service;

import com.example.warehouse.dto.CategoryForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.exception.DuplicateCategoryException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public List<Category> findActive() {
        return categoryRepository.findByActiveTrueOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.category(id));
    }

    @Transactional
    public Category create(CategoryForm form) {
        String name = normalizeName(form.getName());
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateCategoryException(name);
        }
        Category category = new Category(name, trimToNull(form.getDescription()));
        return categoryRepository.save(category);
    }

    @Transactional
    public Category update(Long id, CategoryForm form) {
        Category category = findById(id);
        String name = normalizeName(form.getName());
        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new DuplicateCategoryException(name);
        }
        category.setName(name);
        category.setDescription(trimToNull(form.getDescription()));
        return category;
    }

    @Transactional
    public void archive(Long id) {
        Category category = findById(id);
        category.setActive(false);
    }

    private String normalizeName(String name) {
        return name == null ? "" : name.trim();
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
