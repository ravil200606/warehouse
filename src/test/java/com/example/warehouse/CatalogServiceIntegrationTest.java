package com.example.warehouse;

import com.example.warehouse.dto.CategoryForm;
import com.example.warehouse.dto.ProductForm;
import com.example.warehouse.dto.ProductSearchCriteria;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateArticleException;
import com.example.warehouse.exception.DuplicateCategoryException;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.service.CategoryService;
import com.example.warehouse.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CatalogServiceIntegrationTest {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private ProductRepository productRepository;

    private Category category;
    private String token;

    @BeforeEach
    void setUp() {
        token = UUID.randomUUID().toString().substring(0, 8);
        category = categoryService.create(categoryForm("Категория " + token));
    }

    @Test
    void newProductStartsWithZeroQuantity() {
        Product product = productService.create(productForm("Товар", "NEW-" + token));

        Product stored = productRepository.findById(product.getId()).orElseThrow();
        assertThat(stored.getQuantity()).isZero();
        assertThat(stored.isActive()).isTrue();
    }

    @Test
    void duplicateArticleIsRejectedIgnoringCase() {
        productService.create(productForm("Товар", "DUP-" + token));

        assertThatThrownBy(() -> productService.create(productForm("Другой товар", ("dup-" + token).toUpperCase())))
                .isInstanceOf(DuplicateArticleException.class);
    }

    @Test
    void updateDoesNotChangeQuantity() {
        Product product = productService.create(productForm("Товар", "UPD-" + token));
        product.setQuantity(7);
        productRepository.saveAndFlush(product);

        ProductForm form = ProductForm.from(product);
        form.setName("Товар с новым именем");
        productService.update(product.getId(), form);

        Product stored = productRepository.findById(product.getId()).orElseThrow();
        assertThat(stored.getName()).isEqualTo("Товар с новым именем");
        assertThat(stored.getQuantity()).isEqualTo(7);
    }

    @Test
    void archivedProductIsExcludedFromCatalog() {
        Product product = productService.create(productForm("Архивный товар", "ARC-" + token));
        productService.archive(product.getId());

        Product stored = productRepository.findById(product.getId()).orElseThrow();
        assertThat(stored.isActive()).isFalse();
        assertThat(productService.search(criteriaWithToken()))
                .extracting(Product::getId)
                .doesNotContain(product.getId());
        assertThatThrownBy(() -> productService.findActiveById(product.getId()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("архивирован");
    }

    @Test
    void duplicateCategoryNameIsRejectedIgnoringCase() {
        assertThatThrownBy(() -> categoryService.create(categoryForm(category.getName().toUpperCase())))
                .isInstanceOf(DuplicateCategoryException.class);
    }

    @Test
    void archivedCategoryCanNoLongerBeUsedForNewProduct() {
        Category archived = categoryService.create(categoryForm("Архивная категория " + UUID.randomUUID()));
        categoryService.archive(archived.getId());

        assertThatThrownBy(() -> productService.create(
                productFormWithCategory("Товар", "ARCAT-" + token, archived.getId())))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("архивную категорию");
    }

    private ProductSearchCriteria criteriaWithToken() {
        ProductSearchCriteria criteria = new ProductSearchCriteria();
        criteria.setQuery(token);
        return criteria;
    }

    private ProductForm productForm(String name, String article) {
        return productFormWithCategory(name, article, category.getId());
    }

    private ProductForm productFormWithCategory(String name, String article, Long categoryId) {
        ProductForm form = new ProductForm();
        form.setName(name + " " + token);
        form.setArticle(article);
        form.setCategoryId(categoryId);
        form.setUnit(Unit.PIECE);
        form.setDescription("Описание");
        return form;
    }

    private CategoryForm categoryForm(String name) {
        CategoryForm form = new CategoryForm();
        form.setName(name);
        form.setDescription("Описание");
        return form;
    }
}
