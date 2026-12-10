package com.example.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import com.example.warehouse.dto.ProductForm;
import com.example.warehouse.entity.Product;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateArticleException;
import com.example.warehouse.service.CategoryService;
import com.example.warehouse.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private static final String FORM_VIEW = "products/form";

    private final ProductService productService;
    private final CategoryService categoryService;

    public AdminProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @Operation(summary = "Список товаров для администратора")
    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "products/admin-list";
    }

    @Operation(summary = "Форма создания товара")
    @GetMapping("/new")
    public String createForm(Model model) {
        prepareForm(model, new ProductForm(), false, "/admin/products", "Новый товар");
        return FORM_VIEW;
    }

    @Operation(summary = "Создать товар", requestBody = @RequestBody(required = true,
            content = @Content(mediaType = "application/x-www-form-urlencoded", schema = @Schema(implementation = ProductForm.class))))
    @ApiResponse(responseCode = "200", description = "Форма с ошибками", content = @Content(mediaType = "text/html"))
    @ApiResponse(responseCode = "302", description = "Перенаправление на /admin/products", content = @Content)
    @PostMapping
    public String create(@Parameter(hidden = true) @Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, form, false, "/admin/products", "Новый товар");
            return FORM_VIEW;
        }
        try {
            productService.create(form);
        } catch (DuplicateArticleException ex) {
            bindingResult.rejectValue("article", "duplicate", ex.getMessage());
            prepareForm(model, form, false, "/admin/products", "Новый товар");
            return FORM_VIEW;
        } catch (BusinessException ex) {
            bindingResult.reject("business", ex.getMessage());
            prepareForm(model, form, false, "/admin/products", "Новый товар");
            return FORM_VIEW;
        }
        redirectAttributes.addFlashAttribute("message", "Товар создан.");
        return "redirect:/admin/products";
    }

    @Operation(summary = "Форма редактирования товара")
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Product product = productService.findById(id);
        prepareForm(model, ProductForm.from(product), true,
                "/admin/products/" + id, "Редактирование товара");
        return FORM_VIEW;
    }

    @Operation(summary = "Изменить товар", requestBody = @RequestBody(required = true,
            content = @Content(mediaType = "application/x-www-form-urlencoded", schema = @Schema(implementation = ProductForm.class))))
    @ApiResponse(responseCode = "200", description = "Форма с ошибками", content = @Content(mediaType = "text/html"))
    @ApiResponse(responseCode = "302", description = "Перенаправление на /admin/products", content = @Content)
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Parameter(hidden = true) @Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        form.setId(id);
        String action = "/admin/products/" + id;
        if (bindingResult.hasErrors()) {
            prepareForm(model, form, true, action, "Редактирование товара");
            return FORM_VIEW;
        }
        try {
            productService.update(id, form);
        } catch (DuplicateArticleException ex) {
            bindingResult.rejectValue("article", "duplicate", ex.getMessage());
            prepareForm(model, form, true, action, "Редактирование товара");
            return FORM_VIEW;
        } catch (BusinessException ex) {
            bindingResult.reject("business", ex.getMessage());
            prepareForm(model, form, true, action, "Редактирование товара");
            return FORM_VIEW;
        }
        redirectAttributes.addFlashAttribute("message", "Товар сохранён.");
        return "redirect:/admin/products";
    }

    @Operation(summary = "Архивировать товар")
    @ApiResponse(responseCode = "302", description = "Перенаправление на /admin/products", content = @Content)
    @PostMapping("/{id}/archive")
    public String archive(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        productService.archive(id);
        redirectAttributes.addFlashAttribute("message", "Товар архивирован.");
        return "redirect:/admin/products";
    }

    private void prepareForm(Model model, ProductForm form, boolean edit, String action, String title) {
        model.addAttribute("productForm", form);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("formAction", action);
        model.addAttribute("isEdit", edit);
        model.addAttribute("title", title);
    }
}
