package com.example.warehouse.config;

import com.example.warehouse.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

@Component
@ConditionalOnProperty(prefix = "warehouse.bootstrap-admin", name = "enabled",
        havingValue = "true", matchIfMissing = true)
public class BootstrapAdminInitializer implements SmartInitializingSingleton {

    private static final Logger log = LoggerFactory.getLogger(BootstrapAdminInitializer.class);

    private final UserService userService;
    private final ObjectProvider<DemoDataInitializer> demoDataInitializer;
    private final TransactionTemplate transactionTemplate;
    private final String username;
    private final String password;
    private final String displayName;

    public BootstrapAdminInitializer(UserService userService,
                                     ObjectProvider<DemoDataInitializer> demoDataInitializer,
                                     TransactionTemplate transactionTemplate,
                                     @Value("${warehouse.bootstrap-admin.username:admin}") String username,
                                     @Value("${warehouse.bootstrap-admin.password:ADMIN}") String password,
                                     @Value("${warehouse.bootstrap-admin.display-name:Администратор}") String displayName) {
        this.userService = userService;
        this.demoDataInitializer = demoDataInitializer;
        this.transactionTemplate = transactionTemplate;
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    @Override
    // Выполняется до запуска HTTP-коннектора, чтобы запросы не пересекались с заполнением базы.
    public void afterSingletonsInstantiated() {
        var result = transactionTemplate.execute(status -> {
            boolean adminCreated = userService.createAdminIfNoUsers(username, password, displayName);
            var demo = demoDataInitializer.getIfAvailable();
            return new InitializationResult(adminCreated, demo != null && demo.seedUnusedWarehouse());
        });
        if (result.adminCreated()) {
            log.warn("Создан стартовый администратор '{}'. Пароль по умолчанию необходимо сменить после первого входа.",
                    username);
        }
        if (result.demoSeeded()) {
            log.info("Загружены демонстрационные данные склада.");
        }
    }

    private record InitializationResult(boolean adminCreated, boolean demoSeeded) {}
}
