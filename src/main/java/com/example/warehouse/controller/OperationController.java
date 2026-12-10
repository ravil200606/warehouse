package com.example.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ReturnForm;
import com.example.warehouse.entity.Product;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.service.OperationService;
import com.example.warehouse.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
public class OperationController {

    private final ProductService productService;
    private final OperationService operationService;

    public OperationController(ProductService productService, OperationService operationService) {
        this.productService = productService;
        this.operationService = operationService;
    }

    @Operation(summary = "Форма выдачи товара")
    @GetMapping("/products/{id}/issue")
    public String issueForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findActiveById(id));
        IssueForm form = new IssueForm();
        form.setRequestId(UUID.randomUUID());
        model.addAttribute("issueForm", form);
        return "operations/issue";
    }

    @Operation(summary = "Оформить выдачу товара", requestBody = @RequestBody(required = true,
            content = @Content(mediaType = "application/x-www-form-urlencoded", schema = @Schema(implementation = IssueForm.class))))
    @ApiResponse(responseCode = "200", description = "Форма с ошибками", content = @Content(mediaType = "text/html"))
    @ApiResponse(responseCode = "302", description = "Перенаправление на /products/{id} или /products/{id}/history", content = @Content)
    @PostMapping("/products/{id}/issue")
    public String issue(@PathVariable Long id,
                        @Parameter(hidden = true) @Valid @ModelAttribute("issueForm") IssueForm form,
                        BindingResult bindingResult,
                        Authentication authentication,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("product", productService.findById(id));
            return "operations/issue";
        }
        com.example.warehouse.entity.Operation operation;
        try {
            operation = operationService.issue(id, form, authentication.getName());
        } catch (BusinessException ex) {
            bindingResult.reject("operation", ex.getMessage());
            model.addAttribute("product", productService.findById(id));
            return "operations/issue";
        }
        redirectAttributes.addFlashAttribute("message", "Выдача оформлена.");
        return "redirect:/products/" + id + (operation.getProduct().isActive() ? "" : "/history");
    }

    @Operation(summary = "Форма возврата товара")
    @GetMapping("/products/{id}/return")
    public String returnForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findActiveById(id));
        model.addAttribute("returnForm", new ReturnForm());
        return "operations/return";
    }

    @Operation(summary = "Оформить возврат товара", requestBody = @RequestBody(required = true,
            content = @Content(mediaType = "application/x-www-form-urlencoded", schema = @Schema(implementation = ReturnForm.class))))
    @ApiResponse(responseCode = "200", description = "Форма с ошибками", content = @Content(mediaType = "text/html"))
    @ApiResponse(responseCode = "302", description = "Перенаправление на /products/{id}", content = @Content)
    @PostMapping("/products/{id}/return")
    public String returnProduct(@PathVariable Long id,
                                @Parameter(hidden = true) @Valid @ModelAttribute("returnForm") ReturnForm form,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        Product product = productService.findActiveById(id);
        if (bindingResult.hasErrors()) {
            model.addAttribute("product", product);
            return "operations/return";
        }
        try {
            operationService.returnProduct(id, form, authentication.getName());
        } catch (BusinessException ex) {
            bindingResult.reject("operation", ex.getMessage());
            model.addAttribute("product", product);
            return "operations/return";
        }
        redirectAttributes.addFlashAttribute("message", "Возврат оформлен.");
        return "redirect:/products/" + id;
    }

    @Operation(summary = "Журнал складских операций")
    @GetMapping("/operations")
    public String operations(Model model) {
        model.addAttribute("operations", operationService.findAll());
        return "operations/list";
    }
}
