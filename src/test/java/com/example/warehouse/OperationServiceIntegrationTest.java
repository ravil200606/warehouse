package com.example.warehouse;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ReturnForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Operation;
import com.example.warehouse.entity.OperationType;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.ArchivedProductException;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.InsufficientStockException;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.OperationRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.OperationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class OperationServiceIntegrationTest {

    @Autowired
    private OperationService operationService;
    @Autowired
    private OperationRepository operationRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private User performer;
    private Category category;

    @BeforeEach
    void setUp() {
        performer = userRepository.save(new User(
                "issue_user_" + UUID.randomUUID().toString().substring(0, 8),
                passwordEncoder.encode("password123"),
                "Тестовый сотрудник",
                Role.EMPLOYEE));
        category = categoryRepository.save(new Category(
                "Категория операций " + UUID.randomUUID().toString().substring(0, 8),
                "Описание"));
    }

    @Test
    void reusedRequestIdWithDifferentQuantityIsRejected() {
        Product product = product(10, true);
        IssueForm form = issueForm(2, "Иванов", null);
        operationService.issue(product.getId(), form, performer.getUsername());
        form.setQuantity(3);

        assertThatThrownBy(() -> operationService.issue(product.getId(), form, performer.getUsername()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("выдача уже оформлена");

        assertThat(product.getQuantity()).isEqualTo(8);
        assertThat(operationService.history(product.getId())).hasSize(1);
    }

    @Test
    void issueDecreasesQuantityAndWritesOperation() {
        Product product = product(10, true);

        IssueForm form = issueForm(3, "Иванов Иван", "Для отдела продаж");
        Operation operation = operationService.issue(product.getId(), form, performer.getUsername());

        Product updated = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updated.getQuantity()).isEqualTo(7);
        assertThat(operation.getType()).isEqualTo(OperationType.ISSUE);
        assertThat(operation.getQuantity()).isEqualTo(3);
        assertThat(operation.getRecipient()).isEqualTo("Иванов Иван");
        assertThat(operation.getPerformedBy().getUsername()).isEqualTo(performer.getUsername());
        assertThat(operation.getBalanceBefore()).isEqualTo(10);
        assertThat(operation.getBalanceAfter()).isEqualTo(7);
        assertThat(operation.getComment()).isEqualTo("Для отдела продаж");
        assertThat(operation.getTimestamp()).isNotNull();
        assertThat(operationRepository.findByProductIdOrderByTimestampDescIdDesc(product.getId())).hasSize(1);
    }

    @Test
    void issueMoreThanAvailableFailsAndLeavesStateUnchanged() {
        Product product = product(2, true);

        assertThatThrownBy(() -> operationService.issue(
                product.getId(), issueForm(5, "Петров", null), performer.getUsername()))
                .isInstanceOf(InsufficientStockException.class)
                .hasMessageContaining("Доступно: 2")
                .hasMessageContaining("запрошено: 5");

        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(2);
        assertThat(operationRepository.findByProductIdOrderByTimestampDescIdDesc(product.getId())).isEmpty();
    }

    @Test
    void issueArchivedProductFailsAndLeavesStateUnchanged() {
        Product product = product(5, false);

        assertThatThrownBy(() -> operationService.issue(
                product.getId(), issueForm(1, "Сидоров", null), performer.getUsername()))
                .isInstanceOf(ArchivedProductException.class);

        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(5);
        assertThat(operationRepository.findByProductIdOrderByTimestampDescIdDesc(product.getId())).isEmpty();
    }

    @Test
    void returnIncreasesQuantityAndWritesOperation() {
        Product product = product(5, true);

        ReturnForm form = new ReturnForm();
        form.setQuantity(4);
        form.setRecipient("Иванов Иван");
        form.setComment("Возврат после командировки");

        Operation operation = operationService.returnProduct(product.getId(), form, performer.getUsername());

        Product updated = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updated.getQuantity()).isEqualTo(9);
        assertThat(operation.getType()).isEqualTo(OperationType.RETURN);
        assertThat(operation.getBalanceBefore()).isEqualTo(5);
        assertThat(operation.getBalanceAfter()).isEqualTo(9);
        assertThat(operation.getPerformedBy().getUsername()).isEqualTo(performer.getUsername());
        assertThat(operationRepository.findByProductIdOrderByTimestampDescIdDesc(product.getId())).hasSize(1);
    }

    @Test
    void operationByInactiveUserIsRejected() {
        performer.setActive(false);
        userRepository.saveAndFlush(performer);
        Product product = product(5, true);

        assertThatThrownBy(() -> operationService.issue(
                product.getId(), issueForm(1, "Иванов", null), performer.getUsername()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("деактивирована");

        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(5);
        assertThat(operationRepository.findByProductIdOrderByTimestampDescIdDesc(product.getId())).isEmpty();
    }

    private Product product(int quantity, boolean active) {
        Product product = new Product(
                "Товар " + UUID.randomUUID().toString().substring(0, 8),
                "ART-" + UUID.randomUUID().toString().substring(0, 8),
                category,
                "Описание товара",
                Unit.PIECE);
        product.setQuantity(quantity);
        product.setActive(active);
        return productRepository.save(product);
    }

    private IssueForm issueForm(int quantity, String recipient, String comment) {
        IssueForm form = new IssueForm();
        form.setRequestId(UUID.randomUUID());
        form.setQuantity(quantity);
        form.setRecipient(recipient);
        form.setComment(comment);
        return form;
    }
}
