package com.example.warehouse.config;

import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@Order(20)
@ConditionalOnProperty(prefix = "warehouse.demo-data", name = "enabled", havingValue = "true")
public class DemoDataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoDataInitializer.class);

    private final UserRepository userRepository;
    private final UserService userService;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DemoDataInitializer(UserRepository userRepository,
                               UserService userService,
                               CategoryRepository categoryRepository,
                               ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        createDemoEmployee();
        if (productRepository.count() > 0) {
            return;
        }

        Category computers = category("Компьютерная техника", "Компьютеры, мониторы и периферия");
        Category office = category("Канцелярия", "Бумага, ручки и офисные принадлежности");
        Category tools = category("Инструменты", "Ручной и измерительный инструмент");

        product("Ноутбук Lenovo ThinkPad", "LAP-001", computers, "14 дюймов, 16 ГБ ОЗУ", Unit.PIECE, 12);
        product("Монитор Dell UltraSharp", "MON-001", computers, "27 дюймов, IPS", Unit.PIECE, 4);
        product("Клавиатура Logitech", "KB-001", computers, "Проводная, USB", Unit.PIECE, 0);
        product("Ручка шариковая синяя", "PEN-001", office, "Толщина линии 0,7 мм", Unit.PIECE, 100);
        product("Бумага А4", "PAP-001", office, "500 листов, 80 г/м²", Unit.PACK, 30);
        product("Рулетка измерительная", "TOOL-001", tools, "5 метров", Unit.PIECE, 7);

        log.info("Демонстрационные данные профиля dev созданы.");
    }

    private void createDemoEmployee() {
        if (userRepository.existsByUsernameIgnoreCase("employee")) {
            return;
        }
        UserForm form = new UserForm();
        form.setUsername("employee");
        form.setDisplayName("Кладовщик Петров");
        form.setRole(Role.EMPLOYEE);
        form.setPassword("employee");
        userService.create(form);
    }

    private Category category(String name, String description) {
        return categoryRepository.findByNameIgnoreCase(name)
                .orElseGet(() -> categoryRepository.save(new Category(name, description)));
    }

    /**
     * Демо-товар создаётся сразу с ненулевым остатком в обход {@code OperationService}.
     * Это осознанное исключение только для профиля {@code dev}: спецификация (§ 14)
     * и AGENTS.md разрешают задавать начальные остатки отдельно от пользовательских
     * сценариев, пока операция поступления не входит в первую версию.
     */
    private void product(String name, String article, Category category,
                         String description, Unit unit, int quantity) {
        Product product = new Product(name, article, category, description, unit);
        product.setQuantity(quantity);
        productRepository.save(product);
    }
}
