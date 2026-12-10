package com.example.warehouse;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.OperationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class PageRenderingIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private OperationService operationService;

    private Product product;
    private Category category;
    private User performer;

    @BeforeEach
    void setUp() {
        category = categoryRepository.save(new Category("Тестовая категория для страниц", "Описание"));
        performer = userRepository.save(new User(
                "render_user",
                passwordEncoder.encode("password123"),
                "Тестовый пользователь",
                Role.EMPLOYEE));
        product = new Product("Тестовый товар для страниц", "RENDER-001", category,
                "Описание товара", Unit.PIECE);
        product.setQuantity(10);
        product = productRepository.save(product);

        IssueForm form = new IssueForm();
        form.setRequestId(UUID.randomUUID());
        form.setQuantity(2);
        form.setRecipient("Получатель");
        form.setComment("Комментарий");
        operationService.issue(product.getId(), form, performer.getUsername());
    }

    @Test
    void repeatedIssuePostCreatesOnlyOneOperation() throws Exception {
        String issueUrl = "/products/" + product.getId() + "/issue";
        var employee = user(performer.getUsername()).roles("EMPLOYEE");
        var page = mockMvc.perform(get(issueUrl).with(employee))
                .andExpect(status().isOk())
                .andReturn();
        IssueForm form = (IssueForm) page.getModelAndView().getModel().get("issueForm");
        String requestId = form.getRequestId().toString();
        assertThat(page.getResponse().getContentAsString()).contains("name=\"requestId\" value=\"" + requestId + "\"");

        for (int attempt = 0; attempt < 2; attempt++) {
            mockMvc.perform(post(issueUrl).with(employee).with(csrf())
                            .param("requestId", requestId).param("quantity", "1").param("recipient", "Получатель"))
                    .andExpect(redirectedUrl("/products/" + product.getId()));
        }

        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(7);
        assertThat(operationService.history(product.getId())).hasSize(2); // Includes the setup issue.
    }

    @Test
    void issuePostWithoutRequestIdDoesNotChangeStock() throws Exception {
        mockMvc.perform(post("/products/{id}/issue", product.getId())
                        .with(user(performer.getUsername()).roles("EMPLOYEE")).with(csrf())
                        .param("quantity", "1").param("recipient", "Получатель"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Не удалось определить номер заявки.")));

        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(8);
        assertThat(operationService.history(product.getId())).hasSize(1);
    }

    @Test
    void catalogAndProductPagesRender() throws Exception {
        mockMvc.perform(get("/").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Каталог товаров")))
                .andExpect(content().string(containsString(product.getName())));

        mockMvc.perform(get("/products/{id}", product.getId()).with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(product.getName())));

        mockMvc.perform(get("/products/{id}/history", product.getId()).with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("История операций")))
                .andExpect(content().string(containsString("Выдача")));

        mockMvc.perform(get("/products/{id}/issue", product.getId()).with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Выдача товара")));

        mockMvc.perform(get("/products/{id}/return", product.getId()).with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Возврат товара")));

        mockMvc.perform(get("/operations").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Журнал операций")));

        mockMvc.perform(get("/profile/password").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Смена пароля")));
    }

    @Test
    void adminPagesRender() throws Exception {
        mockMvc.perform(get("/admin/products").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Добавить товар")));

        mockMvc.perform(get("/admin/products/new").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Новый товар")));

        mockMvc.perform(get("/admin/products/{id}/edit", product.getId()).with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Редактирование товара")));

        mockMvc.perform(get("/admin/categories").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Добавить категорию")));

        mockMvc.perform(get("/admin/categories/new").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Новая категория")));

        mockMvc.perform(get("/admin/categories/{id}/edit", category.getId()).with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Редактирование категории")));

        mockMvc.perform(get("/admin/users").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Добавить пользователя")));

        mockMvc.perform(get("/admin/users/new").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Новый пользователь")));
    }

    @Test
    void missingProductRendersNotFoundPage() throws Exception {
        mockMvc.perform(get("/products/999999").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isNotFound())
                .andExpect(content().string(containsString("Не найдено")));
    }

    @Test
    void archivedProductHistoryAvoidsLinkToUnavailableCard() throws Exception {
        product.setActive(false);
        productRepository.saveAndFlush(product);

        mockMvc.perform(get("/products/{id}/history", product.getId()).with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Товар в архиве")))
                .andExpect(content().string(containsString("href=\"/operations\"")))
                .andExpect(content().string(containsString(
                        "text-decoration-none\">← К журналу операций</a>")))
                .andExpect(content().string(not(containsString("href=\"/products/"))));

        mockMvc.perform(get("/operations").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(product.getName())))
                .andExpect(content().string(containsString("в архиве")));
    }

    @Test
    void invalidPathVariableReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/products/not-a-number").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Некорректный параметр запроса.")));
    }

    @Test
    void invalidQueryParameterReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/").param("categoryId", "abc").with(user("viewer").roles("EMPLOYEE")))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Некорректный параметр запроса.")));
    }

    @Test
    void unsupportedHttpMethodReturnsMethodNotAllowed() throws Exception {
        mockMvc.perform(post("/").with(user("viewer").roles("EMPLOYEE")).with(csrf()))
                .andExpect(status().isMethodNotAllowed());
    }

    @Test
    void unknownStaticResourceReturnsNotFound() throws Exception {
        mockMvc.perform(get("/vendor/missing.css"))
                .andExpect(status().isNotFound());
    }
}
