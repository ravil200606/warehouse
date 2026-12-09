package com.example.warehouse.controller;

import com.example.warehouse.dto.CategoryForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.exception.DuplicateCategoryException;
import com.example.warehouse.service.CategoryService;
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
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    private static final String FORM_VIEW = "categories/form";

    private final CategoryService categoryService;

    public AdminCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "categories/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        prepareForm(model, new CategoryForm(), false, "/admin/categories", "Новая категория");
        return FORM_VIEW;
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("categoryForm") CategoryForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, form, false, "/admin/categories", "Новая категория");
            return FORM_VIEW;
        }
        try {
            categoryService.create(form);
        } catch (DuplicateCategoryException ex) {
            bindingResult.rejectValue("name", "duplicate", ex.getMessage());
            prepareForm(model, form, false, "/admin/categories", "Новая категория");
            return FORM_VIEW;
        }
        redirectAttributes.addFlashAttribute("message", "Категория создана.");
        return "redirect:/admin/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Category category = categoryService.findById(id);
        prepareForm(model, CategoryForm.from(category), true,
                "/admin/categories/" + id, "Редактирование категории");
        return FORM_VIEW;
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("categoryForm") CategoryForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        form.setId(id);
        String action = "/admin/categories/" + id;
        if (bindingResult.hasErrors()) {
            prepareForm(model, form, true, action, "Редактирование категории");
            return FORM_VIEW;
        }
        try {
            categoryService.update(id, form);
        } catch (DuplicateCategoryException ex) {
            bindingResult.rejectValue("name", "duplicate", ex.getMessage());
            prepareForm(model, form, true, action, "Редактирование категории");
            return FORM_VIEW;
        }
        redirectAttributes.addFlashAttribute("message", "Категория сохранена.");
        return "redirect:/admin/categories";
    }

    @PostMapping("/{id}/archive")
    public String archive(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categoryService.archive(id);
        redirectAttributes.addFlashAttribute("message", "Категория архивирована.");
        return "redirect:/admin/categories";
    }

    private void prepareForm(Model model, CategoryForm form, boolean edit, String action, String title) {
        model.addAttribute("categoryForm", form);
        model.addAttribute("formAction", action);
        model.addAttribute("isEdit", edit);
        model.addAttribute("title", title);
    }
}
