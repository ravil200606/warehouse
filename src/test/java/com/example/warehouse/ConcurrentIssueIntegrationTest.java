package com.example.warehouse;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.InsufficientStockException;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.OperationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class ConcurrentIssueIntegrationTest {

    @Autowired
    private OperationService operationService;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private Product product;
    private String username;

    @BeforeEach
    void setUp() {
        String token = UUID.randomUUID().toString().substring(0, 8);
        username = "concurrent_" + token;
        userRepository.save(new User(
                username,
                passwordEncoder.encode("password123"),
                "Конкурентный сотрудник",
                Role.EMPLOYEE));
        Category category = categoryRepository.save(new Category("Конкурентная категория " + token, null));
        product = new Product("Конкурентный товар " + token, "CONC-" + token,
                category, null, Unit.PIECE);
        product.setQuantity(5);
        product = productRepository.saveAndFlush(product);
    }

    @Test
    void concurrentIssuesDoNotLoseUpdates() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        try {
            Callable<String> attempt = () -> {
                ready.countDown();
                if (!start.await(5, TimeUnit.SECONDS)) {
                    return "TIMEOUT";
                }
                try {
                    operationService.issue(product.getId(), issueForm(4), username);
                    return "OK";
                } catch (InsufficientStockException ex) {
                    return "INSUFFICIENT";
                }
            };
            Future<String> first = executor.submit(attempt);
            Future<String> second = executor.submit(attempt);

            assertThat(ready.await(5, TimeUnit.SECONDS)).isTrue();
            start.countDown();

            List<String> results = List.of(
                    first.get(20, TimeUnit.SECONDS),
                    second.get(20, TimeUnit.SECONDS));

            assertThat(results).containsExactlyInAnyOrder("OK", "INSUFFICIENT");
            assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(1);
            assertThat(operationService.history(product.getId())).hasSize(1);
        } finally {
            executor.shutdownNow();
        }
    }

    private IssueForm issueForm(int quantity) {
        IssueForm form = new IssueForm();
        form.setQuantity(quantity);
        form.setRecipient("Получатель");
        return form;
    }
}
