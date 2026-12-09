package com.example.warehouse.config;

import com.example.warehouse.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(10)
@ConditionalOnProperty(prefix = "warehouse.bootstrap-admin", name = "enabled",
        havingValue = "true", matchIfMissing = true)
public class BootstrapAdminInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(BootstrapAdminInitializer.class);

    private final UserService userService;
    private final String username;
    private final String password;
    private final String displayName;

    public BootstrapAdminInitializer(UserService userService,
                                     @Value("${warehouse.bootstrap-admin.username:admin}") String username,
                                     @Value("${warehouse.bootstrap-admin.password:ADMIN}") String password,
                                     @Value("${warehouse.bootstrap-admin.display-name:Администратор}") String displayName) {
        this.userService = userService;
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    @Override
    public void run(ApplicationArguments args) {
        boolean created = userService.createAdminIfNoUsers(username, password, displayName);
        if (created) {
            log.warn("Создан стартовый администратор '{}'. Пароль по умолчанию необходимо сменить после первого входа.",
                    username);
        }
    }
}
