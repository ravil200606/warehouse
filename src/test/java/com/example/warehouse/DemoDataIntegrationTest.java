package com.example.warehouse;

import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Operation;
import com.example.warehouse.entity.OperationType;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.OperationRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.context.ServletWebServerInitializedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.groupingBy;

class DemoDataIntegrationTest {

    @Test
    void seedsPreviouslyInitializedWarehouseAndPreservesChangesOnRestart() throws Exception {
        String url = "jdbc:h2:mem:demo-restart-" + UUID.randomUUID();
        // Keep the same in-memory database alive while the application restarts.
        try (var keepAlive = DriverManager.getConnection(url, "sa", "")) {
            String adminPassword;
            try (var existing = start(url, "admin", "--warehouse.demo-data.enabled=false")) {
                var users = existing.getBean(UserRepository.class);
                assertThat(users.findAll()).hasSize(1);
                assertThat(existing.getBean(ProductRepository.class).count()).isZero();
                adminPassword = users.findByUsername("admin").orElseThrow().getPassword();
            }

            String updatedPassword;
            try (var first = start(url, "admin")) {
                assertDemoData(first);
                var users = first.getBean(UserRepository.class);
                assertThat(users.findByUsername("admin").orElseThrow().getPassword()).isEqualTo(adminPassword);
                var encoder = first.getBean(PasswordEncoder.class);
                User firstEmployee = users.findByUsername("emp1").orElseThrow();
                assertThat(encoder.matches("employee1", firstEmployee.getPassword())).isTrue();
                assertThat(encoder.matches("employee2", users.findByUsername("emp2").orElseThrow().getPassword())).isTrue();

                updatedPassword = encoder.encode("changedDemoPassword");
                firstEmployee.setPassword(updatedPassword);
                users.save(firstEmployee);

                var products = first.getBean(ProductRepository.class);
                Product laptop = products.findByArticleIgnoreCase("LAP-101").orElseThrow();
                laptop.setName("Обновлённое название");
                products.save(laptop);
            }

            try (var restarted = start(url, "admin")) {
                assertDemoData(restarted);
                assertThat(restarted.getBean(UserRepository.class).findByUsername("emp1").orElseThrow().getPassword())
                        .isEqualTo(updatedPassword);
                assertThat(restarted.getBean(ProductRepository.class)
                        .findByArticleIgnoreCase("LAP-101").orElseThrow().getName())
                        .isEqualTo("Обновлённое название");
            }
        }
    }

    @Test
    void skipsWarehouseWithExistingCatalog() throws Exception {
        String url = "jdbc:h2:mem:demo-existing-" + UUID.randomUUID();
        try (var keepAlive = DriverManager.getConnection(url, "sa", "")) {
            try (var existing = start(url, "admin", "--warehouse.demo-data.enabled=false")) {
                existing.getBean(CategoryRepository.class).save(new Category("Рабочая категория", null));
            }

            try (var restarted = start(url, "admin")) {
                assertThat(restarted.getBean(UserRepository.class).count()).isEqualTo(1);
                assertThat(restarted.getBean(CategoryRepository.class).count()).isEqualTo(1);
                assertThat(restarted.getBean(ProductRepository.class).count()).isZero();
                assertThat(restarted.getBean(OperationRepository.class).count()).isZero();
            }
        }
    }

    @Test
    void reservedAdminLoginDoesNotPreventStartup() throws Exception {
        String url = "jdbc:h2:mem:demo-reserved-" + UUID.randomUUID();
        try (var context = start(url, "EMP2")) {
            var users = context.getBean(UserRepository.class);
            assertThat(users.findAll()).hasSize(1);
            assertThat(users.findByUsername("EMP2").orElseThrow().getRole()).isEqualTo(Role.ADMIN);
            assertThat(context.getBean(ProductRepository.class).count()).isZero();
        }
    }

    @Test
    void seedsFreshDatabase() {
        String url = "jdbc:h2:mem:demo-fresh-" + UUID.randomUUID();
        ApplicationListener<ServletWebServerInitializedEvent> checkDataAtServerStartup = event ->
                assertDemoData(event.getApplicationContext());
        try (var context = application().listeners(checkDataAtServerStartup)
                .run(arguments(url, "admin"))) {
            assertThat(context.isActive()).isTrue();
        }
    }

    @Test
    void failedSeedRollsBackCatalogAndOperations() throws Exception {
        String url = "jdbc:h2:mem:demo-rollback-" + UUID.randomUUID();
        try (var keepAlive = DriverManager.getConnection(url, "sa", "");
             var sql = keepAlive.createStatement()) {
            try (var schema = start(url, "admin", "--warehouse.bootstrap-admin.enabled=false")) {
                assertThat(schema.getBean(UserRepository.class).count()).isZero();
            }
            // The first issue leaves 1 in stock; the following return fails when it reaches 2.
            sql.execute("alter table operations add constraint test_seed_failure check (balance_after <> 2)");
            assertThatThrownBy(() -> start(url, "admin"))
                    .isInstanceOf(DataIntegrityViolationException.class)
                    .hasMessageContaining("TEST_SEED_FAILURE");
            try (var existing = start(url, "admin", "--warehouse.bootstrap-admin.enabled=false")) {
                assertThat(existing.getBean(UserRepository.class).count()).isZero();
                assertThat(existing.getBean(CategoryRepository.class).count()).isZero();
                assertThat(existing.getBean(ProductRepository.class).count()).isZero();
                assertThat(existing.getBean(OperationRepository.class).count()).isZero();
            }
            sql.execute("alter table operations drop constraint test_seed_failure");

            try (var restarted = start(url, "admin")) {
                assertDemoData(restarted);
            }
        }
    }

    private ConfigurableApplicationContext start(String url, String adminUsername, String... overrides) {
        return application().run(arguments(url, adminUsername, overrides));
    }

    private SpringApplicationBuilder application() {
        return new SpringApplicationBuilder(WarehouseApplication.class).web(WebApplicationType.SERVLET);
    }

    private String[] arguments(String url, String adminUsername, String... overrides) {
        var args = new ArrayList<>(List.of("--server.port=0", "--spring.datasource.url=" + url,
                "--warehouse.bootstrap-admin.username=" + adminUsername));
        args.addAll(List.of(overrides));
        return args.toArray(String[]::new);
    }

    private void assertDemoData(ConfigurableApplicationContext context) {
        var users = context.getBean(UserRepository.class);
        assertThat(users.findAll()).hasSize(3);
        assertThat(users.findByUsername("admin").orElseThrow().getRole()).isEqualTo(Role.ADMIN);
        for (String username : List.of("emp1", "emp2")) {
            User employee = users.findByUsername(username).orElseThrow();
            assertThat(employee.getRole()).isEqualTo(Role.EMPLOYEE);
            assertThat(employee.isActive()).isTrue();
        }

        var products = context.getBean(ProductRepository.class);
        assertThat(products.findByActiveTrueOrderByNameAsc()).hasSize(55);
        assertThat(products.findByArticleIgnoreCase("LAP-101").orElseThrow().getQuantity()).isEqualTo(2);

        List<Operation> operations = context.getBean(OperationRepository.class).findAllByOrderByTimestampDescIdDesc();
        assertThat(operations).hasSize(25);
        assertThat(operations).filteredOn(op -> op.getType() == OperationType.ISSUE).hasSize(15);
        assertThat(operations).filteredOn(op -> op.getType() == OperationType.RETURN).hasSize(10);
        assertThat(operations).extracting(op -> op.getPerformedBy().getUsername())
                .containsOnly("emp1", "emp2");
        assertThat(operations).allSatisfy(op -> {
            int change = op.getType() == OperationType.ISSUE ? -op.getQuantity() : op.getQuantity();
            assertThat(op.getBalanceAfter()).isEqualTo(op.getBalanceBefore() + change).isNotNegative();
        });
        operations.stream().collect(groupingBy(op -> op.getProduct().getId())).forEach((id, history) -> {
            history.sort(comparing(Operation::getId));
            for (int i = 1; i < history.size(); i++) {
                assertThat(history.get(i).getBalanceBefore()).isEqualTo(history.get(i - 1).getBalanceAfter());
            }
            assertThat(products.findById(id).orElseThrow().getQuantity())
                    .isEqualTo(history.get(history.size() - 1).getBalanceAfter());
        });
    }
}
