package com.example.warehouse;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ProductForm;
import com.example.warehouse.dto.ReturnForm;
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
import com.example.warehouse.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ConcurrentIssueIntegrationTest {

    @Autowired
    private OperationService operationService;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ProductService productService;
    @Autowired
    private TransactionTemplate transactionTemplate;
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
        assertThat(runConcurrently(issueForm(4), issueForm(4))).containsExactlyInAnyOrder("OK", "INSUFFICIENT");
        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(1);
        assertThat(operationService.history(product.getId())).hasSize(1);
    }

    @Test
    void concurrentDuplicateIssuesAreAppliedOnceEvenWhenStockIsSufficientForBoth() throws Exception {
        IssueForm form = issueForm(2);
        assertThat(runConcurrently(form, form)).containsExactly("OK", "OK");
        assertThat(productRepository.findById(product.getId()).orElseThrow().getQuantity()).isEqualTo(3);
        assertThat(operationService.history(product.getId())).singleElement()
                .satisfies(operation -> assertThat(operation.getBalanceAfter()).isEqualTo(3));
    }

    @Test
    void committedIssueCanBeReplayedAfterArchiveButNewIssueIsRejected() throws Exception {
        Long id = product.getId();
        String productUrl = "/products/" + id;
        String requestId = UUID.randomUUID().toString();
        var employee = user(username).roles("EMPLOYEE");

        mockMvc.perform(post(productUrl + "/issue").with(employee).with(csrf())
                        .param("requestId", requestId).param("quantity", "1").param("recipient", "Получатель"))
                .andExpect(redirectedUrl(productUrl));
        productService.archive(id);

        mockMvc.perform(post(productUrl + "/issue").with(employee).with(csrf())
                        .param("requestId", requestId).param("quantity", "1").param("recipient", "Получатель"))
                .andExpect(redirectedUrl(productUrl + "/history"));
        mockMvc.perform(post(productUrl + "/issue").with(employee).with(csrf())
                        .param("requestId", UUID.randomUUID().toString())
                        .param("quantity", "1").param("recipient", "Получатель"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Товар архивирован. Складские операции недоступны.")))
                .andExpect(content().string(containsString("href=\"" + productUrl + "/history\"")))
                .andExpect(content().string(not(containsString("Оформить выдачу"))));

        assertThat(productService.findById(id).getQuantity()).isEqualTo(4);
        assertThat(operationService.history(id)).singleElement()
                .satisfies(operation -> assertThat(operation.getBalanceAfter()).isEqualTo(4));
    }

    @Test
    void archiveWithStaleProductDoesNotOverwriteIssuedQuantity() {
        Long id = product.getId();
        transactionTemplate.executeWithoutResult(status -> {
            assertThat(productService.findById(id).getQuantity()).isEqualTo(5);
            // Commit the issue separately while the archive transaction retains its old snapshot.
            runInOtherTransaction(() -> operationService.issue(id, issueForm(2), username));
            productService.archive(id);
        });

        Product stored = productService.findById(id);
        assertThat(stored.isActive()).isFalse();
        assertThat(stored.getQuantity()).isEqualTo(3);
        assertThat(operationService.history(id)).singleElement()
                .satisfies(operation -> assertThat(operation.getBalanceAfter()).isEqualTo(stored.getQuantity()));
    }

    @Test
    void editWithStaleProductDoesNotOverwriteReturnedQuantity() {
        Long id = product.getId();
        transactionTemplate.executeWithoutResult(status -> {
            ProductForm edit = ProductForm.from(productService.findById(id));
            edit.setName("Новое название");
            ReturnForm form = new ReturnForm();
            form.setQuantity(2);
            form.setRecipient("Получатель");
            runInOtherTransaction(() -> operationService.returnProduct(id, form, username));
            productService.update(id, edit);
        });

        Product stored = productService.findById(id);
        assertThat(stored.getName()).isEqualTo("Новое название");
        assertThat(stored.getQuantity()).isEqualTo(7);
        assertThat(operationService.history(id)).singleElement()
                .satisfies(operation -> assertThat(operation.getBalanceAfter()).isEqualTo(stored.getQuantity()));
    }

    @Test
    void rolledBackIssueDoesNotChangeStockOrConsumeRequestId() {
        Long id = product.getId();
        IssueForm form = issueForm(2);
        transactionTemplate.executeWithoutResult(status -> {
            operationService.issue(id, form, username);
            productRepository.flush();
            status.setRollbackOnly();
        });

        assertThat(productService.findById(id).getQuantity()).isEqualTo(5);
        assertThat(operationService.history(id)).isEmpty();

        operationService.issue(id, form, username);
        assertThat(productService.findById(id).getQuantity()).isEqualTo(3);
        assertThat(operationService.history(id)).hasSize(1);
    }

    private void runInOtherTransaction(Runnable operation) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            executor.submit(operation).get(10, TimeUnit.SECONDS);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new AssertionError("Прервана параллельная операция", ex);
        } catch (ExecutionException | TimeoutException ex) {
            throw new AssertionError("Не завершилась параллельная операция", ex);
        } finally {
            executor.shutdownNow();
        }
    }

    private List<String> runConcurrently(IssueForm firstForm, IssueForm secondForm) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        try {
            Function<IssueForm, Callable<String>> attempt = form -> () -> {
                ready.countDown();
                if (!start.await(5, TimeUnit.SECONDS)) {
                    return "TIMEOUT";
                }
                try {
                    operationService.issue(product.getId(), form, username);
                    return "OK";
                } catch (InsufficientStockException ex) {
                    return "INSUFFICIENT";
                }
            };
            Future<String> first = executor.submit(attempt.apply(firstForm));
            Future<String> second = executor.submit(attempt.apply(secondForm));

            assertThat(ready.await(5, TimeUnit.SECONDS)).isTrue();
            start.countDown();

            return List.of(
                    first.get(20, TimeUnit.SECONDS),
                    second.get(20, TimeUnit.SECONDS));
        } finally {
            executor.shutdownNow();
        }
    }

    private IssueForm issueForm(int quantity) {
        IssueForm form = new IssueForm();
        form.setRequestId(UUID.randomUUID());
        form.setQuantity(quantity);
        form.setRecipient("Получатель");
        return form;
    }
}
