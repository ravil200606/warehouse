package com.example.warehouse.config;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ReturnForm;
import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.OperationRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.OperationService;
import com.example.warehouse.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@ConditionalOnProperty(prefix = "warehouse.demo-data", name = "enabled", havingValue = "true")
public class DemoDataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DemoDataInitializer.class);

    private final UserRepository userRepository;
    private final UserService userService;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final OperationRepository operationRepository;
    private final OperationService operationService;

    public DemoDataInitializer(UserRepository userRepository,
                               UserService userService,
                               CategoryRepository categoryRepository,
                               ProductRepository productRepository,
                               OperationRepository operationRepository,
                               OperationService operationService) {
        this.userRepository = userRepository;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
        this.operationService = operationService;
    }

    // После bootstrap администратора, включая обновление существующей базы с одним администратором.
    boolean seedUnusedWarehouse() {
        if (userRepository.count() != 1 || userRepository.countByRoleAndActiveTrue(Role.ADMIN) != 1
                || categoryRepository.count() != 0 || productRepository.count() != 0 || operationRepository.count() != 0) {
            return false;
        }
        if (userRepository.existsByUsernameIgnoreCase("emp1") || userRepository.existsByUsernameIgnoreCase("emp2")) {
            log.warn("Демо-данные не загружены: стартовый администратор занимает логин emp1 или emp2.");
            return false;
        }
        createEmployee("emp1", "employee1", "Кладовщик Петров");
        createEmployee("emp2", "employee2", "Кладовщик Смирнова");

        seedCategory("Ноутбуки", "LAP", "Ноутбук",
                "Lenovo ThinkPad T14", "Lenovo IdeaPad Slim 5", "Dell Latitude 5450",
                "Dell XPS 13", "HP ProBook 440", "HP EliteBook 840", "ASUS Zenbook 14",
                "ASUS Vivobook 15", "Acer Swift Go 14", "Apple MacBook Air M3", "MSI Modern 15");
        seedCategory("Видеокарты", "GPU", "Видеокарта",
                "GeForce RTX 3050", "GeForce RTX 3060", "GeForce RTX 4060", "GeForce RTX 4060 Ti",
                "GeForce RTX 4070", "GeForce RTX 4070 Super", "Radeon RX 6600", "Radeon RX 7600",
                "Radeon RX 7700 XT", "Radeon RX 7800 XT", "Intel Arc A770");
        seedCategory("Принтеры и МФУ", "PRN", "",
                "Принтер HP LaserJet M209dw", "МФУ HP LaserJet MFP M234dw", "Принтер Canon i-SENSYS LBP243dw",
                "МФУ Canon PIXMA G3470", "Принтер Brother HL-L2445DW", "МФУ Brother DCP-L2620DW",
                "МФУ Epson EcoTank L3250", "МФУ Epson EcoTank L4260", "Принтер Xerox Phaser 3020",
                "Принтер Kyocera ECOSYS P2235dn", "Принтер Pantum P2500W");
        seedCategory("Мониторы", "MON", "Монитор",
                "Dell UltraSharp U2723QE", "Dell P2422H", "LG 27UP850", "LG 24MP400", "Samsung S27A600",
                "Samsung Odyssey G5", "BenQ GW2480", "ASUS ProArt PA278QV", "AOC Q27G2S",
                "Philips 243V7QDSB", "ViewSonic VA2432-H");
        seedCategory("Периферия", "PER", "",
                "Клавиатура Logitech K120", "Клавиатура Logitech MX Keys S", "Клавиатура Keychron K2",
                "Мышь Logitech M185", "Мышь Logitech MX Master 3S", "Мышь Razer DeathAdder Essential",
                "Веб-камера Logitech C920", "Веб-камера Microsoft LifeCam HD-3000", "Гарнитура Jabra Evolve2 40",
                "Гарнитура HyperX Cloud III", "USB-концентратор Anker 341");
        return true;
    }

    private void createEmployee(String username, String password, String displayName) {
        UserForm form = new UserForm();
        form.setUsername(username);
        form.setDisplayName(displayName);
        form.setRole(Role.EMPLOYEE);
        form.setPassword(password);
        userService.create(form);
    }

    private void seedCategory(String categoryName, String articlePrefix, String productType, String... models) {
        Category category = categoryRepository.save(new Category(categoryName, null));
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < models.length; i++) {
            String article = articlePrefix + "-" + (101 + i);
            String name = productType.isEmpty() ? models[i] : productType + " " + models[i];
            Product product = new Product(name, article, category, null, Unit.PIECE);
            // Начальный остаток демо-склада задаётся без операции поступления (спецификация, § 14).
            product.setQuantity(i == models.length - 1 ? 0 : 3 + i);
            products.add(productRepository.save(product));
        }
        createOperations(products);
    }

    private void createOperations(List<Product> products) {
        // Три выдачи и два возврата для каждой категории.
        for (int i = 0; i < 3; i++) {
            Product product = products.get(i);
            String recipient = i == 1 ? "Учебный класс" : "Отдел поддержки";

            IssueForm issue = new IssueForm();
            issue.setRequestId(UUID.randomUUID());
            issue.setQuantity(2);
            issue.setRecipient(recipient);
            issue.setComment("Демонстрационная выдача оборудования");
            operationService.issue(product.getId(), issue, i == 1 ? "emp2" : "emp1");

            if (i < 2) {
                ReturnForm returned = new ReturnForm();
                returned.setQuantity(1);
                returned.setRecipient(recipient);
                returned.setComment("Демонстрационный частичный возврат");
                operationService.returnProduct(product.getId(), returned, i == 1 ? "emp1" : "emp2");
            }
        }
    }
}
