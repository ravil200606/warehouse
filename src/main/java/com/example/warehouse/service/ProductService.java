package com.example.warehouse.service;

import com.example.warehouse.dto.ProductForm;
import com.example.warehouse.dto.ProductSearchCriteria;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.exception.ArchivedProductException;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateArticleException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> search(ProductSearchCriteria criteria) {
        String pattern = toPattern(criteria.getQuery());
        Long categoryId = criteria.getCategoryId();
        String availability = normalizeAvailability(criteria.getAvailability());
        return productRepository.search(pattern, categoryId, availability);
    }

    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepository.findAllByOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public List<Product> findActive() {
        return productRepository.findByActiveTrueOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return productRepository.findWithCategoryById(id)
                .orElseThrow(() -> ResourceNotFoundException.product(id));
    }

    @Transactional(readOnly = true)
    public Product findActiveById(Long id) {
        Product product = findById(id);
        if (!product.isActive()) {
            throw new ArchivedProductException(product.getName());
        }
        return product;
    }

    @Transactional
    public Product create(ProductForm form) {
        String article = normalizeArticle(form.getArticle());
        if (productRepository.existsByArticleIgnoreCase(article)) {
            throw new DuplicateArticleException(article);
        }
        Category category = findCategoryForCreate(form.getCategoryId());
        Product product = new Product(
                form.getName().trim(),
                article,
                category,
                trimToNull(form.getDescription()),
                form.getUnit());
        return productRepository.save(product);
    }

    @Transactional
    public Product update(Long id, ProductForm form) {
        Product product = findById(id);
        String article = normalizeArticle(form.getArticle());
        if (productRepository.existsByArticleIgnoreCaseAndIdNot(article, id)) {
            throw new DuplicateArticleException(article);
        }
        Category category = findCategoryForUpdate(form.getCategoryId(), product.getCategory().getId());

        product.setName(form.getName().trim());
        product.setArticle(article);
        product.setCategory(category);
        product.setDescription(trimToNull(form.getDescription()));
        product.setUnit(form.getUnit());
        return product;
    }

    @Transactional
    public void archive(Long id) {
        Product product = findById(id);
        product.setActive(false);
    }

    private Category findCategoryForCreate(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> ResourceNotFoundException.category(categoryId));
        if (!category.isActive()) {
            throw new BusinessException("Нельзя выбрать архивную категорию.");
        }
        return category;
    }

    private Category findCategoryForUpdate(Long categoryId, Long currentCategoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> ResourceNotFoundException.category(categoryId));
        if (!category.isActive() && !category.getId().equals(currentCategoryId)) {
            throw new BusinessException("Нельзя выбрать архивную категорию.");
        }
        return category;
    }

    private String normalizeArticle(String article) {
        return article == null ? "" : article.trim();
    }

    private String toPattern(String query) {
        if (query == null || query.isBlank()) {
            return null;
        }
        return "%" + query.trim().toLowerCase(Locale.ROOT) + "%";
    }

    private String normalizeAvailability(String availability) {
        if (ProductSearchCriteria.AVAILABILITY_IN_STOCK.equals(availability)
                || ProductSearchCriteria.AVAILABILITY_OUT_OF_STOCK.equals(availability)) {
            return availability;
        }
        return ProductSearchCriteria.AVAILABILITY_ALL;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
