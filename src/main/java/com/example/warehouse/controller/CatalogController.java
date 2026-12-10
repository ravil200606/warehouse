package com.example.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.ParameterObject;

import com.example.warehouse.dto.ProductSearchCriteria;
import com.example.warehouse.entity.Product;
import com.example.warehouse.service.CategoryService;
import com.example.warehouse.service.OperationService;
import com.example.warehouse.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class CatalogController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final OperationService operationService;

    public CatalogController(ProductService productService,
                             CategoryService categoryService,
                             OperationService operationService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.operationService = operationService;
    }

    @Operation(summary = "Каталог активных товаров с поиском и фильтрацией")
    @GetMapping("/")
    public String catalog(@ParameterObject @ModelAttribute("criteria") ProductSearchCriteria criteria, Model model) {
        List<Product> products = productService.search(criteria);
        model.addAttribute("products", products);
        model.addAttribute("categories", categoryService.findAll());
        return "index";
    }

    @Operation(summary = "Карточка товара")
    @GetMapping("/products/{id}")
    public String product(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findActiveById(id));
        return "products/detail";
    }

    @Operation(summary = "История операций по товару")
    @GetMapping("/products/{id}/history")
    public String history(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        model.addAttribute("operations", operationService.history(id));
        return "products/history";
    }
}
