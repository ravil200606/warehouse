# Демо-данные при первом запуске

**Created:** 12/10/2026, 4:16:17 PM
**Updated:** 12/10/2026, 4:32:14 PM

---

## User

При развертывании проекта должны заноситься демо-данные: администратор (уже есть)) и 2 сотрудника emp1, с паролем employee1 и emp2 с паролем employee2 , 55 товаров (различная компьютерная техника, к примеру ноутбуки, графические карты, принтеры ), 25 операций. В README добавить информацию о демонстрационных сотрудниках, их логинах и паролях а также общую информацию о количестве и типе добавленых товаров и операций. Эти данные должны заноситься только при первом развертывании и запуске проекта.

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "git status --short; ls -a; find src -type f | sort; cat README.md; rg -n 'демо|demo|инициализац' ARCHITECTURE.md specs"
}
```

.
..
.agent
AGENTS.md
ai-history
ARCHITECTURE.md
compose.yaml
Dockerfile
.dockerignore
.git
.gitignore
.idea
img
.opencode
Persistent Development State.md
pom.xml
README.md
REPORT.md
specs
src
target
src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java
src/main/java/com/example/warehouse/config/DemoDataInitializer.java
src/main/java/com/example/warehouse/config/SecurityConfig.java
src/main/java/com/example/warehouse/controller/AdminCategoryController.java
src/main/java/com/example/warehouse/controller/AdminProductController.java
src/main/java/com/example/warehouse/controller/AdminUserController.java
src/main/java/com/example/warehouse/controller/AuthController.java
src/main/java/com/example/warehouse/controller/CatalogController.java
src/main/java/com/example/warehouse/controller/GlobalModelAttributes.java
src/main/java/com/example/warehouse/controller/OperationController.java
src/main/java/com/example/warehouse/controller/ProfileController.java
src/main/java/com/example/warehouse/dto/CategoryForm.java
src/main/java/com/example/warehouse/dto/ChangePasswordForm.java
src/main/java/com/example/warehouse/dto/IssueForm.java
src/main/java/com/example/warehouse/dto/ProductForm.java
src/main/java/com/example/warehouse/dto/ProductSearchCriteria.java
src/main/java/com/example/warehouse/dto/ReturnForm.java
src/main/java/com/example/warehouse/dto/UserForm.java
src/main/java/com/example/warehouse/entity/Category.java
src/main/java/com/example/warehouse/entity/Operation.java
src/main/java/com/example/warehouse/entity/OperationType.java
src/main/java/com/example/warehouse/entity/Product.java
src/main/java/com/example/warehouse/entity/Role.java
src/main/java/com/example/warehouse/entity/Unit.java
src/main/java/com/example/warehouse/entity/User.java
src/main/java/com/example/warehouse/exception/ArchivedProductException.java
src/main/java/com/example/warehouse/exception/BusinessException.java
src/main/java/com/example/warehouse/exception/DuplicateArticleException.java
src/main/java/com/example/warehouse/exception/DuplicateCategoryException.java
src/main/java/com/example/warehouse/exception/DuplicateUsernameException.java
src/main/java/com/example/warehouse/exception/GlobalExceptionHandler.java
src/main/java/com/example/warehouse/exception/InsufficientStockException.java
src/main/java/com/example/warehouse/exception/InvalidPasswordException.java
src/main/java/com/example/warehouse/exception/ResourceNotFoundException.java
src/main/java/com/example/warehouse/repository/CategoryRepository.java
src/main/java/com/example/warehouse/repository/OperationRepository.java
src/main/java/com/example/warehouse/repository/ProductRepository.java
src/main/java/com/example/warehouse/repository/UserRepository.java
src/main/java/com/example/warehouse/security/WarehouseUserDetails.java
src/main/java/com/example/warehouse/security/WarehouseUserDetailsService.java
src/main/java/com/example/warehouse/service/CategoryService.java
src/main/java/com/example/warehouse/service/OperationService.java
src/main/java/com/example/warehouse/service/ProductService.java
src/main/java/com/example/warehouse/service/UserService.java
src/main/java/com/example/warehouse/WarehouseApplication.java
src/main/resources/application-dev.yml
src/main/resources/application.yml
src/main/resources/static/css/app.css
src/main/resources/static/vendor/bootstrap/css/bootstrap.min.css
src/main/resources/static/vendor/bootstrap/js/bootstrap.bundle.min.js
src/main/resources/templates/categories/form.html
src/main/resources/templates/categories/list.html
src/main/resources/templates/error/400.html
src/main/resources/templates/error/403.html
src/main/resources/templates/error/404.html
src/main/resources/templates/error/500.html
src/main/resources/templates/error.html
src/main/resources/templates/fragments/layout.html
src/main/resources/templates/index.html
src/main/resources/templates/login.html
src/main/resources/templates/operations/issue.html
src/main/resources/templates/operations/list.html
src/main/resources/templates/operations/return.html
src/main/resources/templates/products/admin-list.html
src/main/resources/templates/products/detail.html
src/main/resources/templates/products/form.html
src/main/resources/templates/products/history.html
src/main/resources/templates/profile/password.html
src/main/resources/templates/users/form.html
src/main/resources/templates/users/list.html
src/test/java/com/example/warehouse/BootstrapAdminIntegrationTest.java
src/test/java/com/example/warehouse/CatalogServiceIntegrationTest.java
src/test/java/com/example/warehouse/ConcurrentIssueIntegrationTest.java
src/test/java/com/example/warehouse/OperationServiceIntegrationTest.java
src/test/java/com/example/warehouse/PageRenderingIntegrationTest.java
src/test/java/com/example/warehouse/ProductSearchIntegrationTest.java
src/test/java/com/example/warehouse/SecurityIntegrationTest.java
src/test/java/com/example/warehouse/UserServiceIntegrationTest.java
src/test/resources/application-test.yml
# Склад

Небольшая система учёта товаров на складе: каталог, категории, пользователи,
выдача и возврат товаров, неизменяемый журнал операций.

Проект выполнен как модульный монолит: Java 17, Spring Boot 3.3.5, Spring MVC,
Thymeleaf, Bootstrap 5 (локально, без CDN), Spring Data JPA / Hibernate,
Spring Security и H2.

## Возможности

- Каталог активных товаров с поиском по названию, артикулу и категории и
  фильтром по наличию.
- Карточка товара и история его операций.
- Выдача (`ISSUE`) и возврат (`RETURN`) товара с проверкой остатка.
- Неизменяемый журнал операций с остатками до и после и автором операции.
- Администрирование товаров, категорий и пользователей.
- Архивирование товаров и категорий без удаления истории.
- Роли `ADMIN` и `EMPLOYEE`, хеширование паролей BCrypt, CSRF-защита.
- При первом запуске на пустой базе создаётся администратор `admin` / `ADMIN`
  и показывается предупреждение о необходимости сменить пароль.

## Запуск в Docker

Нужен Docker Engine 28.0.0 или новее с поддержкой Linux-контейнеров
(в том числе в составе Docker Desktop). На более старых версиях даже порт,
привязанный к `127.0.0.1`, [может быть доступен соседним машинам](https://docs.docker.com/engine/network/port-publishing/#publishing-ports).
Java, Maven и отдельная БД на машине не нужны. Базовые образы доступны для
x86-64 и ARM64. Для первой сборки нужен доступ к Docker Hub и Maven Central.

### Docker Compose

Нужен Docker Compose v2 или новее с поддержкой `up --wait` (проверить можно
через `docker compose up --help`). Из корня проекта выполните:

```bash
docker compose up --build -d --wait
```

Все команды выполняйте с доступом к одному и тому же Docker daemon. Например,
если для системного Docker на Linux нужен `sudo`, используйте его и для
просмотра логов, и для остановки.

Откройте <http://127.0.0.1:8080>. Порт доступен только на этой машине.
Статус `healthy` означает, что страница входа отвечает, но создание первого
администратора может ещё завершаться. Если первый вход не удался сразу после
старта, проверьте логи и повторите попытку. Пара `admin` / `ADMIN` подходит
только для локальной проверки на пустой базе; для реального использования
задайте уникальный пароль до первого запуска.

Чтобы изменить порт, часовой пояс или начальные учётные данные, создайте
`.env` рядом с `compose.yaml` и укажите нужные значения, например:

```dotenv
WAREHOUSE_PORT=8081
WAREHOUSE_TZ=Europe/Moscow
WAREHOUSE_ADMIN_USERNAME=admin
WAREHOUSE_ADMIN_PASSWORD='замените-на-свой-уникальный-пароль'
```

По умолчанию контейнер использует UTC. Задайте часовой пояс до начала работы:
журнал хранит локальное время без часового пояса, а смена настройки не меняет
ранее записанные отметки времени.

Не добавляйте `.env` в Git и ограничьте доступ к файлу (на Linux/macOS —
`chmod 600 .env`). Пароль передаётся в окружение контейнера и виден тем, кто
имеет доступ к его конфигурации. Проверяйте Compose без вывода значений:
`docker compose config --quiet`. Настройки создают администратора только на
пустой базе. После смены пароля в интерфейсе удалите стартовый пароль из `.env`
и выполните `docker compose up -d --force-recreate --wait`, чтобы убрать
старое значение из окружения контейнера.

Логи и остановка:

```bash
docker compose logs -f warehouse
docker compose down
```

База H2 хранится в именованном томе `warehouse-data`; его фактическое имя
включает имя проекта, например `warehouse_warehouse-data`. Обычный `docker compose down`
и пересборка образа сохраняют данные. Не добавляйте `-v` к `docker compose down`,
если не хотите удалить базу.

### Без Docker Compose

Если установлен только Docker Engine, выполните из корня проекта:

```bash
docker build -t warehouse .
docker run -d --name warehouse --publish 127.0.0.1:8080:8080 --mount type=volume,source=warehouse-data,target=/app/data warehouse
```

Приложение доступно по тому же адресу после запуска: состояние видно в
`docker ps`, логи — в `docker logs -f warehouse`. Для остановки используйте
`docker stop warehouse`, для повторного запуска — `docker start warehouse`.
Этот способ использует отдельный том, не связанный с томом Compose.

Чтобы задать свой стартовый пароль, создайте защищённый файл с настройками
вне репозитория. Добавьте строку `WAREHOUSE_ADMIN_PASSWORD=ваш_уникальный_пароль`
без кавычек. Перед первым запуском добавьте `--env-file <путь-к-файлу>` перед
именем образа. Такой способ работает и с `sudo`; Docker CLI читает файл напрямую.
Значение останется доступно в конфигурации контейнера. Для выбора часового
пояса добавьте `--env TZ=Europe/Moscow`.

### Проверка сохранности данных

1. Выберите свободный порт (`WAREHOUSE_PORT`) и новое имя проекта для этого
   прогона, например `warehouse-smoke-01`, если его том ещё не существует.
   Выполните `docker compose -p warehouse-smoke-01 up --build -d --wait`,
   создайте категорию, товар и сотрудника. Войдите как сотрудник и оформите
   возврат товара на 3 единицы.
2. Выполните `docker compose -p warehouse-smoke-01 down` **без `-v`**, затем
   `docker compose -p warehouse-smoke-01 up -d --wait` с тем же портом и настройками.
3. Войдите ранее созданным сотрудником. Проверьте, что товар остался в каталоге,
   остаток равен 3, а в журнале сохранился возврат с остатками 0 → 3.

Без Compose используйте отдельные имена тестового контейнера и пустого тома,
например `warehouse-smoke-01` и `warehouse-smoke-01-data`, и свободный порт.
Затем остановите и удалите только тестовый контейнер (`docker stop`, затем
`docker rm`), создайте новый с тем же тестовым томом в `--mount` и повторите
проверку каталога и журнала.

## Локальный запуск без Docker

Для локального запуска и Maven-команд ниже нужны JDK 17 и Maven 3.8+
(Maven Wrapper в репозитории отсутствует).

```bash
mvn spring-boot:run
```

Приложение доступно по адресу <http://localhost:8080>.

Рабочая база — файловая H2 в каталоге `./data`. Логин и пароль первого
администратора можно переопределить переменными окружения
`WAREHOUSE_ADMIN_USERNAME` и `WAREHOUSE_ADMIN_PASSWORD`.

### Профиль разработки

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Профиль `dev` использует in-memory H2 и заполняет базу демонстрационными
данными. Он предназначен только для разработки и демонстрации.

## Сборка и тесты

```bash
mvn test      # тесты
mvn verify    # полная проверка сборки
mvn package   # исполняемый JAR в target/
```

Исполняемый JAR запускается так:

```bash
java -jar target/warehouse-1.0.0-SNAPSHOT.jar
```

Автотесты используют отдельную in-memory H2 и не обращаются к рабочей базе.

## Структура

```
src/main/java/com/example/warehouse/
  config/       конфигурация безопасности, bootstrap администратора, demo-данные
  controller/   Spring MVC контроллеры
  dto/          DTO форм и критериев поиска
  entity/       JPA-сущности и перечисления
  exception/    бизнес-исключения и централизованная обработка ошибок
  repository/   Spring Data JPA репозитории
  security/     UserDetails и сервис аутентификации
  service/      бизнес-логика и транзакционные границы
src/main/resources/
  templates/    Thymeleaf-шаблоны
  static/       CSS и локальный Bootstrap
  application*.yml
```

## Инварианты

- `Product.quantity` изменяется только при выдаче и возврате в
  `OperationService`; изменение остатка и запись `Operation` выполняются в
  одной транзакции.
- Конкурентные операции защищены пессимистической блокировкой строки товара.
- `Operation` — неизменяемая история: записи не редактируются и не удаляются.
- Товары и категории архивируются через `active = false`; физического удаления
  нет.
/bin/bash: line 1: rg: command not found

Exit code: 127

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "cat src/main/java/com/example/warehouse/config/{DemoDataInitializer,BootstrapAdminInitializer}.java src/main/resources/application*.yml src/test/resources/application-test.yml compose.yaml; grep -inE 'демо|demo|FR-.*(операц|товар|пользоват)' ARCHITECTURE.md specs/warehouse_specification.md; cat src/main/java/com/example/warehouse/service/OperationService.java"
}
```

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
spring:
  datasource:
    url: jdbc:h2:mem:warehouse-dev;DB_CLOSE_DELAY=-1
    driver-class-name: org.h2.Driver
    username: sa
    password:
  jpa:
    hibernate:
      ddl-auto: create-drop
  thymeleaf:
    cache: false

logging:
  level:
    com.example.warehouse: DEBUG

warehouse:
  demo-data:
    enabled: true
spring:
  application:
    name: warehouse
  datasource:
    url: jdbc:h2:file:./data/warehouse;DB_CLOSE_ON_EXIT=FALSE;LOCK_TIMEOUT=10000
    driver-class-name: org.h2.Driver
    username: sa
    password:
  jpa:
    open-in-view: false
    hibernate:
      ddl-auto: update
    properties:
      hibernate:
        format_sql: false
  h2:
    console:
      enabled: false
  thymeleaf:
    cache: true

server:
  port: 8080
  error:
    include-message: never
    include-stacktrace: never

warehouse:
  bootstrap-admin:
    enabled: true
    username: ${WAREHOUSE_ADMIN_USERNAME:admin}
    password: ${WAREHOUSE_ADMIN_PASSWORD:ADMIN}
    display-name: Администратор
  demo-data:
    enabled: false
spring:
  datasource:
    url: jdbc:h2:mem:warehouse-test-${random.uuid};DB_CLOSE_DELAY=-1;LOCK_TIMEOUT=10000
    driver-class-name: org.h2.Driver
    username: sa
    password:
  jpa:
    hibernate:
      ddl-auto: create-drop
    open-in-view: false
  thymeleaf:
    cache: true

warehouse:
  bootstrap-admin:
    enabled: false
  demo-data:
    enabled: false
services:
  warehouse:
    build: .
    ports:
      - "127.0.0.1:${WAREHOUSE_PORT:-8080}:8080"
    environment:
      TZ: "${WAREHOUSE_TZ:-Etc/UTC}"
      WAREHOUSE_ADMIN_USERNAME: "${WAREHOUSE_ADMIN_USERNAME:-admin}"
      WAREHOUSE_ADMIN_PASSWORD: "${WAREHOUSE_ADMIN_PASSWORD:-ADMIN}"
    volumes:
      - warehouse-data:/app/data
    restart: unless-stopped

volumes:
  warehouse-data:
ARCHITECTURE.md:1115:Начальные данные должны использоваться только для development/demo/test сценариев и не должны мешать нормальному запуску приложения.
ARCHITECTURE.md:1117:Пароль demo-пользователя не должен считаться production-секретом и должен быть явно документирован как development credential, если такие данные добавляются.
ARCHITECTURE.md:1119:Открытый вопрос для согласования до реализации рабочего запуска: как создать первого администратора в чистой рабочей базе. Демо-учётные записи не должны использоваться для этого.
ARCHITECTURE.md:1168:Не следует вводить архитектурные решения только ради демонстрации технологий.
specs/warehouse_specification.md:905:## FR-03. Управление товарами
specs/warehouse_specification.md:909:## FR-04. Архивирование товаров
specs/warehouse_specification.md:929:## FR-09. Выдача товара
specs/warehouse_specification.md:937:## FR-11. Возврат товара
specs/warehouse_specification.md:941:## FR-12. Учёт операций
specs/warehouse_specification.md:945:## FR-13. История товара
package com.example.warehouse.service;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ReturnForm;
import com.example.warehouse.entity.Operation;
import com.example.warehouse.entity.OperationType;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.ArchivedProductException;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.InsufficientStockException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.OperationRepository;
import com.example.warehouse.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class OperationService {

    private static final Logger log = LoggerFactory.getLogger(OperationService.class);

    private final ProductRepository productRepository;
    private final OperationRepository operationRepository;
    private final UserService userService;

    public OperationService(ProductRepository productRepository,
                            OperationRepository operationRepository,
                            UserService userService) {
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
        this.userService = userService;
    }

    @Transactional
    public Operation issue(Long productId, IssueForm form, String performedByUsername) {
        int requested = requirePositive(form.getQuantity());
        if (form.getRequestId() == null) {
            throw new BusinessException("Не удалось определить номер заявки. Откройте форму выдачи заново.");
        }
        Product product = lockedProduct(productId);
        User performedBy = userService.findActiveByUsername(performedByUsername);
        String recipient = form.getRecipient().trim();
        String comment = trimToNull(form.getComment());

        // Check under the product lock, so concurrent submissions cannot both create an issue.
        Operation existing = operationRepository.findByProductIdAndPerformedByIdAndRequestId(
                productId, performedBy.getId(), form.getRequestId()).orElse(null);
        if (existing != null) {
            if (existing.getQuantity() != requested || !existing.getRecipient().equals(recipient)
                    || !Objects.equals(existing.getComment(), comment)) {
                throw new BusinessException("По этой заявке выдача уже оформлена. Для новой выдачи откройте форму заново.");
            }
            return existing;
        }
        requireActive(product);

        int balanceBefore = product.getQuantity();
        if (requested > balanceBefore) {
            throw new InsufficientStockException(balanceBefore, requested);
        }
        int balanceAfter = balanceBefore - requested;
        product.setQuantity(balanceAfter);

        Operation operation = new Operation(
                product,
                OperationType.ISSUE,
                requested,
                recipient,
                performedBy,
                LocalDateTime.now(),
                balanceBefore,
                balanceAfter,
                comment,
                form.getRequestId());
        Operation saved = operationRepository.save(operation);
        log.info("Выдача: productId={}, quantity={}, balance {} -> {}, performedBy={}",
                productId, requested, balanceBefore, balanceAfter, performedByUsername);
        return saved;
    }

    @Transactional
    public Operation returnProduct(Long productId, ReturnForm form, String performedByUsername) {
        int requested = requirePositive(form.getQuantity());
        Product product = lockedProduct(productId);
        requireActive(product);
        User performedBy = userService.findActiveByUsername(performedByUsername);

        int balanceBefore = product.getQuantity();
        int balanceAfter;
        try {
            balanceAfter = Math.addExact(balanceBefore, requested);
        } catch (ArithmeticException ex) {
            throw new BusinessException("Слишком большое количество для возврата.");
        }
        product.setQuantity(balanceAfter);

        Operation operation = new Operation(
                product,
                OperationType.RETURN,
                requested,
                form.getRecipient().trim(),
                performedBy,
                LocalDateTime.now(),
                balanceBefore,
                balanceAfter,
                trimToNull(form.getComment()),
                null);
        Operation saved = operationRepository.save(operation);
        log.info("Возврат: productId={}, quantity={}, balance {} -> {}, performedBy={}",
                productId, requested, balanceBefore, balanceAfter, performedByUsername);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Operation> history(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw ResourceNotFoundException.product(productId);
        }
        return operationRepository.findByProductIdOrderByTimestampDescIdDesc(productId);
    }

    @Transactional(readOnly = true)
    public List<Operation> findAll() {
        return operationRepository.findAllByOrderByTimestampDescIdDesc();
    }

    private Product lockedProduct(Long productId) {
        return productRepository.findByIdForUpdate(productId)
                .orElseThrow(() -> ResourceNotFoundException.product(productId));
    }

    private void requireActive(Product product) {
        if (!product.isActive()) {
            throw new ArchivedProductException(product.getName());
        }
    }

    private int requirePositive(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new BusinessException("Количество должно быть больше нуля.");
        }
        return quantity;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}


---

## Assistant

_Thinking:_

**Inspecting compose defaults****Coordinating bootstrap ordering**

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "sed -n '1100,1128p' ARCHITECTURE.md; grep -n -iE 'демонстрац|начальные данные|начальн.*остат' specs/warehouse_specification.md; cat src/main/java/com/example/warehouse/service/UserService.java src/main/java/com/example/warehouse/dto/{IssueForm,ReturnForm}.java src/test/java/com/example/warehouse/BootstrapAdminIntegrationTest.java; command -v mvn"
}
```


# 36. Начальные данные

Приложение должно иметь возможность автоматически создать минимальный набор данных для первого запуска.

Например:

```text
ADMIN
EMPLOYEE

Несколько категорий
Несколько товаров
```

Начальные данные должны использоваться только для development/demo/test сценариев и не должны мешать нормальному запуску приложения.

Пароль demo-пользователя не должен считаться production-секретом и должен быть явно документирован как development credential, если такие данные добавляются.

Открытый вопрос для согласования до реализации рабочего запуска: как создать первого администратора в чистой рабочей базе. Демо-учётные записи не должны использоваться для этого.

---

# 37. Логирование

Используется стандартный механизм логирования Spring Boot / SLF4J.

Логировать:

445:Начальный остаток не должен изменяться обычным редактированием товара.
package com.example.warehouse.service;

import com.example.warehouse.dto.ChangePasswordForm;
import com.example.warehouse.dto.UserForm;
import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.DuplicateUsernameException;
import com.example.warehouse.exception.InvalidPasswordException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAllByOrderByUsernameAsc();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.user(id));
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь «" + username + "» не найден."));
    }

    @Transactional(readOnly = true)
    public User findActiveByUsername(String username) {
        User user = findByUsername(username);
        if (!user.isActive()) {
            throw new BusinessException("Учётная запись «" + username + "» деактивирована.");
        }
        return user;
    }

    @Transactional
    public User create(UserForm form) {
        String username = form.getUsername().trim();
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new DuplicateUsernameException(username);
        }
        User user = new User(
                username,
                passwordEncoder.encode(form.getPassword()),
                form.getDisplayName().trim(),
                form.getRole());
        return userRepository.save(user);
    }

    @Transactional
    public User toggleActive(Long userId, String currentUsername) {
        User user = findById(userId);
        if (user.getUsername().equals(currentUsername)) {
            throw new BusinessException("Нельзя деактивировать собственную учётную запись.");
        }
        if (user.isActive() && user.getRole() == Role.ADMIN
                && userRepository.countByRoleAndActiveTrue(Role.ADMIN) <= 1) {
            throw new BusinessException("Нельзя деактивировать последнего активного администратора.");
        }
        user.setActive(!user.isActive());
        return user;
    }

    @Transactional
    public void changePassword(String username, ChangePasswordForm form) {
        User user = findByUsername(username);
        if (!passwordEncoder.matches(form.getCurrentPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Текущий пароль указан неверно.");
        }
        if (!form.getNewPassword().equals(form.getConfirmPassword())) {
            throw new InvalidPasswordException("Новый пароль и подтверждение не совпадают.");
        }
        if (passwordEncoder.matches(form.getNewPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Новый пароль должен отличаться от текущего.");
        }
        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
        user.setMustChangePassword(false);
    }

    @Transactional
    public boolean createAdminIfNoUsers(String username, String rawPassword, String displayName) {
        if (userRepository.count() > 0) {
            return false;
        }
        User admin = new User(
                username.trim(),
                passwordEncoder.encode(rawPassword),
                displayName.trim(),
                Role.ADMIN);
        admin.setMustChangePassword(true);
        userRepository.save(admin);
        return true;
    }
}
package com.example.warehouse.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class IssueForm {

    @NotNull(message = "Не удалось определить номер заявки. Откройте форму выдачи заново.")
    private UUID requestId;

    @NotNull(message = "Укажите количество.")
    @Positive(message = "Количество должно быть больше нуля.")
    @Max(value = 1_000_000, message = "Количество слишком велико.")
    private Integer quantity;

    @NotBlank(message = "Укажите получателя.")
    @Size(max = 120, message = "Получатель не должен быть длиннее 120 символов.")
    private String recipient;

    @Size(max = 500, message = "Комментарий не должен быть длиннее 500 символов.")
    private String comment;

    public UUID getRequestId() {
        return requestId;
    }

    public void setRequestId(UUID requestId) {
        this.requestId = requestId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
package com.example.warehouse.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ReturnForm {

    @NotNull(message = "Укажите количество.")
    @Positive(message = "Количество должно быть больше нуля.")
    @Max(value = 1_000_000, message = "Количество слишком велико.")
    private Integer quantity;

    @NotBlank(message = "Укажите, кто возвращает товар.")
    @Size(max = 120, message = "Поле не должно быть длиннее 120 символов.")
    private String recipient;

    @Size(max = 500, message = "Комментарий не должен быть длиннее 500 символов.")
    private String comment;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
package com.example.warehouse;

import com.example.warehouse.entity.Role;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "warehouse.bootstrap-admin.enabled=true",
        "warehouse.bootstrap-admin.username=bootstrap_admin",
        "warehouse.bootstrap-admin.password=ADMIN",
        "warehouse.bootstrap-admin.display-name=Стартовый администратор",
        "warehouse.demo-data.enabled=false"
})
@AutoConfigureMockMvc
@ActiveProfiles("test")
class BootstrapAdminIntegrationTest {

    private static final String USERNAME = "bootstrap_admin";
    private static final String START_PASSWORD = "ADMIN";
    private static final String NEW_PASSWORD = "newAdminPassword123";

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void bootstrapCreatesAdminWithForcedPasswordChangeAndPopup() throws Exception {
        User admin = userRepository.findByUsername(USERNAME).orElseThrow();
        assertThat(admin.getRole()).isEqualTo(Role.ADMIN);
        assertThat(admin.isActive()).isTrue();
        assertThat(admin.isMustChangePassword()).isTrue();
        assertThat(passwordEncoder.matches(START_PASSWORD, admin.getPassword())).isTrue();

        MvcResult loginResult = mockMvc.perform(formLogin().user(USERNAME).password(START_PASSWORD))
                .andExpect(authenticated().withUsername(USERNAME))
                .andReturn();
        MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);
        assertThat(session).isNotNull();

        mockMvc.perform(get("/").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Смените стартовый пароль")))
                .andExpect(content().string(containsString("Сменить пароль")));

        mockMvc.perform(post("/profile/password")
                        .session(session)
                        .with(csrf())
                        .param("currentPassword", START_PASSWORD)
                        .param("newPassword", NEW_PASSWORD)
                        .param("confirmPassword", NEW_PASSWORD))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        User updated = userRepository.findById(admin.getId()).orElseThrow();
        assertThat(updated.isMustChangePassword()).isFalse();
        assertThat(passwordEncoder.matches(NEW_PASSWORD, updated.getPassword())).isTrue();

        mockMvc.perform(get("/").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Смените стартовый пароль"))));
    }
}
/usr/bin/mvn


---

## Assistant

_Thinking:_

**Choosing Compose’s demo default****Structuring bootstrap runner**

Демо-данные сейчас есть только в профиле `dev`. Сделаю так, чтобы стандартный запуск через Docker Compose загружал полный набор на пустой базе, а повторный запуск с тем же томом ничего не добавлял. Для рабочей базы оставлю режим без демонстрационных учётных записей.

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "cat src/main/java/com/example/warehouse/entity/{Product,Category,Operation}.java; cat Dockerfile; sed -n '420,460p;900,949p' specs/warehouse_specification.md; git status --short; find src -name AGENTS.md"
}
```

package com.example.warehouse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate // A metadata-only edit must not write back a stale quantity (and vice versa).
@Check(constraints = "quantity >= 0")
@Table(name = "products",
        uniqueConstraints = @UniqueConstraint(name = "uk_products_article", columnNames = "article"),
        indexes = @Index(name = "idx_products_name", columnList = "name"))
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 50)
    private String article;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private int quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Unit unit;

    @Column(nullable = false)
    private boolean active = true;

    protected Product() {
    }

    public Product(String name, String article, Category category, String description, Unit unit) {
        this.name = name;
        this.article = article;
        this.category = category;
        this.description = description;
        this.unit = unit;
        this.quantity = 0;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArticle() {
        return article;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Меняет текущий остаток. Вызывать разрешено только из OperationService
     * (и из demo-инициализатора для начального заполнения склада).
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
package com.example.warehouse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "categories", uniqueConstraints = {
        @UniqueConstraint(name = "uk_categories_name", columnNames = "name")
})
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean active = true;

    protected Category() {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
package com.example.warehouse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "operations", uniqueConstraints = @UniqueConstraint(name = "uk_operations_issue_request",
        columnNames = {"product_id", "performed_by_id", "request_id"}), indexes = {
        @Index(name = "idx_operations_product_time", columnList = "product_id, timestamp"),
        @Index(name = "idx_operations_time", columnList = "timestamp")
})
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, updatable = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false, length = 20)
    private OperationType type;

    @Column(nullable = false, updatable = false)
    private int quantity;

    @Column(nullable = false, updatable = false, length = 120)
    private String recipient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "performed_by_id", nullable = false, updatable = false)
    private User performedBy;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false, updatable = false)
    private int balanceBefore;

    @Column(nullable = false, updatable = false)
    private int balanceAfter;

    @Column(updatable = false, length = 500)
    private String comment;

    // Null for returns and operations recorded before request IDs were introduced.
    @Column(name = "request_id", updatable = false)
    private UUID requestId;

    protected Operation() {
    }

    public Operation(Product product,
                     OperationType type,
                     int quantity,
                     String recipient,
                     User performedBy,
                     LocalDateTime timestamp,
                     int balanceBefore,
                     int balanceAfter,
                     String comment,
                     UUID requestId) {
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.recipient = recipient;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.comment = comment;
        this.requestId = requestId;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public OperationType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getRecipient() {
        return recipient;
    }

    public User getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getBalanceBefore() {
        return balanceBefore;
    }

    public int getBalanceAfter() {
        return balanceAfter;
    }

    public String getComment() {
        return comment;
    }
}
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml ./
COPY src ./src
RUN mvn -B -ntp -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
ENV TZ=Etc/UTC
RUN groupadd --gid 10001 warehouse \
    && useradd --uid 10001 --gid warehouse --no-create-home warehouse \
    && install -d -o warehouse -g warehouse /app/data
COPY --from=build /build/target/warehouse-*.jar /app/warehouse.jar

USER warehouse
EXPOSE 8080
HEALTHCHECK --interval=10s --timeout=5s --start-period=60s --retries=3 \
    CMD ["curl", "--fail", "--silent", "--max-time", "4", "--output", "/dev/null", "http://127.0.0.1:8080/login"]
ENTRYPOINT ["java", "-jar", "/app/warehouse.jar"]
Администратору доступны действия каталога:

```text
[Редактировать]
[Архивировать]
```

Доступ администратора к выдаче и возврату уточняется отдельно (см. § 2.1).

---

# 14. Создание товара

Форма создания товара:

```text
Название:       [________________]
Артикул:        [________________]
Категория:      [Компьютеры ▼]
Единица:        [шт. ▼]
Описание:       [________________]

                    [Сохранить]
```

Начальный остаток не должен изменяться обычным редактированием товара.

Рекомендуемый вариант: товар создаётся с остатком `0`, после чего начальное количество оформляется отдельной складской операцией поступления.

Поскольку `RECEIPT` не входит в минимальную первую версию, вопрос начального заполнения склада должен быть реализован отдельным решением при проектировании seed/test data.

---

# 15. Авторизация

Система должна иметь страницу входа:

```text
Логин:     [____________]
Пароль:    [____________]


## FR-02. Разграничение доступа

Система должна разграничивать доступ к функциям по ролям `ADMIN` и `EMPLOYEE`.

## FR-03. Управление товарами

Администратор должен иметь возможность создавать и редактировать товары.

## FR-04. Архивирование товаров

Администратор должен иметь возможность архивировать товар без физического удаления его из базы.

## FR-05. Управление категориями

Администратор должен иметь возможность создавать и редактировать категории.

## FR-06. Архивирование категорий

Администратор должен иметь возможность архивировать категории без нарушения существующей истории.

## FR-07. Просмотр каталога

Авторизованный пользователь должен иметь возможность просматривать каталог активных товаров.

## FR-08. Поиск

Пользователь должен иметь возможность искать товары по названию, артикулу, категории и наличию.

## FR-09. Выдача товара

Сотрудник должен иметь возможность оформить выдачу товара.

## FR-10. Контроль остатка

Система не должна позволять выдать больше товара, чем имеется на складе.

## FR-11. Возврат товара

Сотрудник должен иметь возможность оформить возврат товара.

## FR-12. Учёт операций

Каждая выдача и возврат должны создавать неизменяемую запись в журнале.

## FR-13. История товара

Пользователь должен иметь возможность просмотреть историю операций конкретного товара.

## FR-14. Транзакционность


---

## Assistant

_Thinking:_

**Configuring demo profile defaults****Integrating demo runner**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java\n@@\n import org.slf4j.LoggerFactory;\n+import org.springframework.beans.factory.ObjectProvider;\n@@\n import org.springframework.stereotype.Component;\n+import org.springframework.transaction.annotation.Transactional;\n@@\n     private final UserService userService;\n+    private final ObjectProvider<DemoDataInitializer> demoDataInitializer;\n@@\n     public BootstrapAdminInitializer(UserService userService,\n+                                     ObjectProvider<DemoDataInitializer> demoDataInitializer,\n@@\n         this.userService = userService;\n+        this.demoDataInitializer = demoDataInitializer;\n@@\n     @Override\n+    @Transactional\n     public void run(ApplicationArguments args) {\n@@\n         if (created) {\n+            demoDataInitializer.ifAvailable(DemoDataInitializer::seedEmptyCatalog);\n*** Delete File: src/main/java/com/example/warehouse/config/DemoDataInitializer.java\n*** End Patch"
}
```

Success. Updated the following files:
M src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java
D src/main/java/com/example/warehouse/config/DemoDataInitializer.java

---

## Assistant

_Thinking:_

**Configuring demo profile opt-in**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Add File: src/main/java/com/example/warehouse/config/DemoDataInitializer.java\n+package com.example.warehouse.config;\n+\n+import com.example.warehouse.dto.IssueForm;\n+import com.example.warehouse.dto.ReturnForm;\n+import com.example.warehouse.dto.UserForm;\n+import com.example.warehouse.entity.Category;\n+import com.example.warehouse.entity.Product;\n+import com.example.warehouse.entity.Role;\n+import com.example.warehouse.entity.Unit;\n+import com.example.warehouse.repository.CategoryRepository;\n+import com.example.warehouse.repository.OperationRepository;\n+import com.example.warehouse.repository.ProductRepository;\n+import com.example.warehouse.service.OperationService;\n+import com.example.warehouse.service.UserService;\n+import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;\n+import org.springframework.context.annotation.Profile;\n+import org.springframework.stereotype.Component;\n+\n+import java.util.ArrayList;\n+import java.util.List;\n+import java.util.UUID;\n+\n+@Component\n+@Profile({\"demo\", \"dev\"})\n+@ConditionalOnProperty(prefix = \"warehouse.demo-data\", name = \"enabled\", havingValue = \"true\")\n+public class DemoDataInitializer {\n+\n+    private final UserService userService;\n+    private final CategoryRepository categoryRepository;\n+    private final ProductRepository productRepository;\n+    private final OperationRepository operationRepository;\n+    private final OperationService operationService;\n+\n+    public DemoDataInitializer(UserService userService,\n+                               CategoryRepository categoryRepository,\n+                               ProductRepository productRepository,\n+                               OperationRepository operationRepository,\n+                               OperationService operationService) {\n+        this.userService = userService;\n+        this.categoryRepository = categoryRepository;\n+        this.productRepository = productRepository;\n+        this.operationRepository = operationRepository;\n+        this.operationService = operationService;\n+    }\n+\n+    // Вызывается только при создании первого администратора, в той же транзакции.\n+    void seedEmptyCatalog() {\n+        if (categoryRepository.count() != 0 || productRepository.count() != 0 || operationRepository.count() != 0) {\n+            return;\n+        }\n+        createEmployee(\"emp1\", \"employee1\", \"Кладовщик Петров\");\n+        createEmployee(\"emp2\", \"employee2\", \"Кладовщик Смирнова\");\n+\n+        List<Product> products = new ArrayList<>();\n+        products.addAll(createProducts(\"Ноутбуки\", \"LAP\", \"Ноутбук\",\n+                \"Lenovo ThinkPad T14\", \"Lenovo IdeaPad Slim 5\", \"Dell Latitude 5450\",\n+                \"Dell XPS 13\", \"HP ProBook 440\", \"HP EliteBook 840\", \"ASUS Zenbook 14\",\n+                \"ASUS Vivobook 15\", \"Acer Swift Go 14\", \"Apple MacBook Air M3\", \"MSI Modern 15\"));\n+        products.addAll(createProducts(\"Видеокарты\", \"GPU\", \"Видеокарта\",\n+                \"GeForce RTX 3050\", \"GeForce RTX 3060\", \"GeForce RTX 4060\", \"GeForce RTX 4060 Ti\",\n+                \"GeForce RTX 4070\", \"GeForce RTX 4070 Super\", \"Radeon RX 6600\", \"Radeon RX 7600\",\n+                \"Radeon RX 7700 XT\", \"Radeon RX 7800 XT\", \"Intel Arc A770\"));\n+        products.addAll(createProducts(\"Принтеры и МФУ\", \"PRN\", \"Принтер\",\n+                \"HP LaserJet M209dw\", \"HP LaserJet MFP M234dw\", \"Canon i-SENSYS LBP243dw\",\n+                \"Canon PIXMA G3470\", \"Brother HL-L2445DW\", \"Brother DCP-L2620DW\", \"Epson EcoTank L3250\",\n+                \"Epson EcoTank L4260\", \"Xerox Phaser 3020\", \"Kyocera ECOSYS P2235dn\", \"Pantum P2500W\"));\n+        products.addAll(createProducts(\"Мониторы\", \"MON\", \"Монитор\",\n+                \"Dell UltraSharp U2723QE\", \"Dell P2422H\", \"LG 27UP850\", \"LG 24MP400\", \"Samsung S27A600\",\n+                \"Samsung Odyssey G5\", \"BenQ GW2480\", \"ASUS ProArt PA278QV\", \"AOC Q27G2S\",\n+                \"Philips 243V7QDSB\", \"ViewSonic VA2432-H\"));\n+        products.addAll(createProducts(\"Периферия\", \"PER\", \"\",\n+                \"Клавиатура Logitech K120\", \"Клавиатура Logitech MX Keys S\", \"Клавиатура Keychron K2\",\n+                \"Мышь Logitech M185\", \"Мышь Logitech MX Master 3S\", \"Мышь Razer DeathAdder Essential\",\n+                \"Веб-камера Logitech C920\", \"Веб-камера Microsoft LifeCam HD-3000\", \"Гарнитура Jabra Evolve2 40\",\n+                \"Гарнитура HyperX Cloud III\", \"USB-концентратор Anker 341\"));\n+\n+        createOperations(products);\n+    }\n+\n+    private void createEmployee(String username, String password, String displayName) {\n+        UserForm form = new UserForm();\n+        form.setUsername(username);\n+        form.setDisplayName(displayName);\n+        form.setRole(Role.EMPLOYEE);\n+        form.setPassword(password);\n+        userService.create(form);\n+    }\n+\n+    private List<Product> createProducts(String categoryName, String articlePrefix, String productType,\n+                                         String... models) {\n+        Category category = categoryRepository.save(new Category(categoryName, null));\n+        List<Product> products = new ArrayList<>();\n+        for (int i = 0; i < models.length; i++) {\n+            String article = articlePrefix + \"-\" + (101 + i);\n+            String name = productType.isEmpty() ? models[i] : productType + \" \" + models[i];\n+            Product product = new Product(name, article, category, null, Unit.PIECE);\n+            // Начальный остаток демо-склада задаётся без операции поступления (спецификация, § 14).\n+            product.setQuantity(i == models.length - 1 ? 0 : 3 + i);\n+            products.add(productRepository.save(product));\n+        }\n+        return products;\n+    }\n+\n+    private void createOperations(List<Product> products) {\n+        // По три выдачи и два возврата в каждой из пяти категорий.\n+        for (int offset = 0; offset < products.size(); offset += 11) {\n+            for (int i = 0; i < 3; i++) {\n+                Product product = products.get(offset + i);\n+                String recipient = i == 1 ? \"Учебный класс\" : \"Отдел поддержки\";\n+\n+                IssueForm issue = new IssueForm();\n+                issue.setRequestId(UUID.randomUUID());\n+                issue.setQuantity(2);\n+                issue.setRecipient(recipient);\n+                issue.setComment(\"Демонстрационная выдача оборудования\");\n+                operationService.issue(product.getId(), issue, i == 1 ? \"emp2\" : \"emp1\");\n+\n+                if (i < 2) {\n+                    ReturnForm returned = new ReturnForm();\n+                    returned.setQuantity(1);\n+                    returned.setRecipient(recipient);\n+                    returned.setComment(\"Демонстрационный частичный возврат\");\n+                    operationService.returnProduct(product.getId(), returned, i == 1 ? \"emp1\" : \"emp2\");\n+                }\n+            }\n+        }\n+    }\n+}\n*** Update File: src/main/resources/application.yml\n@@\n   demo-data:\n-    enabled: false\n+    enabled: ${WAREHOUSE_DEMO_DATA_ENABLED:true}\n*** Update File: src/main/resources/application-dev.yml\n@@\n-warehouse:\n-  demo-data:\n-    enabled: true\n*** Update File: compose.yaml\n@@\n       WAREHOUSE_ADMIN_PASSWORD: \"${WAREHOUSE_ADMIN_PASSWORD:-ADMIN}\"\n+      SPRING_PROFILES_ACTIVE: demo\n+      WAREHOUSE_DEMO_DATA_ENABLED: \"${WAREHOUSE_DEMO_DATA_ENABLED:-true}\"\n*** End Patch"
}
```

Success. Updated the following files:
A src/main/java/com/example/warehouse/config/DemoDataInitializer.java
M src/main/resources/application.yml
M src/main/resources/application-dev.yml
M compose.yaml

---

## Assistant

_Thinking:_

**Simplifying category operation calls**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/main/java/com/example/warehouse/config/DemoDataInitializer.java\n@@\n-        List<Product> products = new ArrayList<>();\n-        products.addAll(createProducts(\"Ноутбуки\", \"LAP\", \"Ноутбук\",\n+        seedCategory(\"Ноутбуки\", \"LAP\", \"Ноутбук\",\n@@\n-                \"ASUS Vivobook 15\", \"Acer Swift Go 14\", \"Apple MacBook Air M3\", \"MSI Modern 15\"));\n-        products.addAll(createProducts(\"Видеокарты\", \"GPU\", \"Видеокарта\",\n+                \"ASUS Vivobook 15\", \"Acer Swift Go 14\", \"Apple MacBook Air M3\", \"MSI Modern 15\");\n+        seedCategory(\"Видеокарты\", \"GPU\", \"Видеокарта\",\n@@\n-                \"Radeon RX 7700 XT\", \"Radeon RX 7800 XT\", \"Intel Arc A770\"));\n-        products.addAll(createProducts(\"Принтеры и МФУ\", \"PRN\", \"Принтер\",\n+                \"Radeon RX 7700 XT\", \"Radeon RX 7800 XT\", \"Intel Arc A770\");\n+        seedCategory(\"Принтеры и МФУ\", \"PRN\", \"\",\n-                \"HP LaserJet M209dw\", \"HP LaserJet MFP M234dw\", \"Canon i-SENSYS LBP243dw\",\n-                \"Canon PIXMA G3470\", \"Brother HL-L2445DW\", \"Brother DCP-L2620DW\", \"Epson EcoTank L3250\",\n-                \"Epson EcoTank L4260\", \"Xerox Phaser 3020\", \"Kyocera ECOSYS P2235dn\", \"Pantum P2500W\"));\n-        products.addAll(createProducts(\"Мониторы\", \"MON\", \"Монитор\",\n+                \"Принтер HP LaserJet M209dw\", \"МФУ HP LaserJet MFP M234dw\", \"Принтер Canon i-SENSYS LBP243dw\",\n+                \"МФУ Canon PIXMA G3470\", \"Принтер Brother HL-L2445DW\", \"МФУ Brother DCP-L2620DW\",\n+                \"МФУ Epson EcoTank L3250\", \"МФУ Epson EcoTank L4260\", \"Принтер Xerox Phaser 3020\",\n+                \"Принтер Kyocera ECOSYS P2235dn\", \"Принтер Pantum P2500W\");\n+        seedCategory(\"Мониторы\", \"MON\", \"Монитор\",\n@@\n-                \"Philips 243V7QDSB\", \"ViewSonic VA2432-H\"));\n-        products.addAll(createProducts(\"Периферия\", \"PER\", \"\",\n+                \"Philips 243V7QDSB\", \"ViewSonic VA2432-H\");\n+        seedCategory(\"Периферия\", \"PER\", \"\",\n@@\n-                \"Гарнитура HyperX Cloud III\", \"USB-концентратор Anker 341\"));\n-\n-        createOperations(products);\n+                \"Гарнитура HyperX Cloud III\", \"USB-концентратор Anker 341\");\n@@\n-    private List<Product> createProducts(String categoryName, String articlePrefix, String productType,\n-                                         String... models) {\n+    private void seedCategory(String categoryName, String articlePrefix, String productType, String... models) {\n@@\n-        return products;\n+        createOperations(products);\n@@\n-        // По три выдачи и два возврата в каждой из пяти категорий.\n-        for (int offset = 0; offset < products.size(); offset += 11) {\n-            for (int i = 0; i < 3; i++) {\n-                Product product = products.get(offset + i);\n-                String recipient = i == 1 ? \"Учебный класс\" : \"Отдел поддержки\";\n+        // Три выдачи и два возврата для каждой категории.\n+        for (int i = 0; i < 3; i++) {\n+            Product product = products.get(i);\n+            String recipient = i == 1 ? \"Учебный класс\" : \"Отдел поддержки\";\n@@\n-                IssueForm issue = new IssueForm();\n-                issue.setRequestId(UUID.randomUUID());\n-                issue.setQuantity(2);\n-                issue.setRecipient(recipient);\n-                issue.setComment(\"Демонстрационная выдача оборудования\");\n-                operationService.issue(product.getId(), issue, i == 1 ? \"emp2\" : \"emp1\");\n+            IssueForm issue = new IssueForm();\n+            issue.setRequestId(UUID.randomUUID());\n+            issue.setQuantity(2);\n+            issue.setRecipient(recipient);\n+            issue.setComment(\"Демонстрационная выдача оборудования\");\n+            operationService.issue(product.getId(), issue, i == 1 ? \"emp2\" : \"emp1\");\n@@\n-                if (i < 2) {\n-                    ReturnForm returned = new ReturnForm();\n-                    returned.setQuantity(1);\n-                    returned.setRecipient(recipient);\n-                    returned.setComment(\"Демонстрационный частичный возврат\");\n-                    operationService.returnProduct(product.getId(), returned, i == 1 ? \"emp1\" : \"emp2\");\n-                }\n+            if (i < 2) {\n+                ReturnForm returned = new ReturnForm();\n+                returned.setQuantity(1);\n+                returned.setRecipient(recipient);\n+                returned.setComment(\"Демонстрационный частичный возврат\");\n+                operationService.returnProduct(product.getId(), returned, i == 1 ? \"emp1\" : \"emp2\");\n*** Update File: src/main/resources/application-dev.yml\n@@\n-    com.example.warehouse: DEBUG\n-\n+    com.example.warehouse: DEBUG\n*** Update File: README.md\n@@\n ## Запуск в Docker\n@@\n-Статус `healthy` означает, что страница входа отвечает, но создание первого\n-администратора может ещё завершаться. Если первый вход не удался сразу после\n+Статус `healthy` означает, что страница входа отвечает, но заполнение базы\n+при первом запуске может ещё завершаться. Если первый вход не удался сразу после\n@@\n-задайте уникальный пароль до первого запуска.\n+задайте уникальный пароль и отключите [демо-данные](#демонстрационные-данные)\n+до первого запуска.\n@@\n docker run -d --name warehouse --publish 127.0.0.1:8080:8080 --mount type=volume,source=warehouse-data,target=/app/data warehouse\n ```\n+\n+Чтобы загрузить демо-данные при запуске на пустом томе без Compose, добавьте\n+`--env SPRING_PROFILES_ACTIVE=demo` перед именем образа.\n@@\n администратора можно переопределить переменными окружения\n `WAREHOUSE_ADMIN_USERNAME` и `WAREHOUSE_ADMIN_PASSWORD`.\n+\n+### Демонстрационные данные\n+\n+Docker Compose по умолчанию запускается с профилем `demo`. Для локального\n+запуска с той же файловой базой используйте:\n+\n+```bash\n+mvn spring-boot:run -Dspring-boot.run.profiles=demo\n+```\n+\n+При первом запуске на пустой базе, помимо стартового администратора,\n+создаются два сотрудника с ролью `EMPLOYEE`:\n+\n+| Логин | Пароль |\n+| --- | --- |\n+| `emp1` | `employee1` |\n+| `emp2` | `employee2` |\n+\n+В каталог добавляются **55 товаров**: по 11 ноутбуков, видеокарт, принтеров\n+и МФУ, мониторов и периферийных устройств. В журнале появляются **25 операций**,\n+оформленных этими сотрудниками: 15 выдач (`ISSUE`) и 10 частичных возвратов\n+(`RETURN`). Текущие остатки учитывают эти операции.\n+\n+При перезапуске с той же базой данные не добавляются повторно и не\n+перезаписываются. Демо-набор не добавляется и в уже используемую базу,\n+даже если включить профиль `demo` позже.\n+\n+Для рабочей установки через Compose добавьте `WAREHOUSE_DEMO_DATA_ENABLED=false`\n+в `.env` **до первого запуска**. Эта настройка не удаляет уже созданные\n+аккаунты. При запуске без профилей `demo` и `dev` демо-набор не загружается.\n@@\n-Профиль `dev` использует in-memory H2 и заполняет базу демонстрационными\n-данными. Он предназначен только для разработки и демонстрации.\n+Профиль `dev` использует in-memory H2: при каждом новом запуске создаётся\n+пустая база и загружается тот же демо-набор. Для сохранения данных между\n+запусками используйте профиль `demo`.\n@@\n-- `Product.quantity` изменяется только при выдаче и возврате в\n+- После создания товара `Product.quantity` изменяется только при выдаче и возврате в\n*** End Patch"
}
```

Success. Updated the following files:
M src/main/java/com/example/warehouse/config/DemoDataInitializer.java
M src/main/resources/application-dev.yml
M README.md

---

## Assistant

_Thinking:_

**Testing restart behavior**

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "cat src/main/java/com/example/warehouse/repository/{OperationRepository,ProductRepository}.java; grep -R -n 'new BootstrapAdminInitializer\\|@SpringBootTest\\|@ActiveProfiles' src/test/java; git diff --check; docker compose version"
}
```

package com.example.warehouse.repository;

import com.example.warehouse.entity.Operation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    Optional<Operation> findByProductIdAndPerformedByIdAndRequestId(Long productId, Long performedById, UUID requestId);

    @EntityGraph(attributePaths = {"performedBy"})
    List<Operation> findByProductIdOrderByTimestampDescIdDesc(Long productId);

    @EntityGraph(attributePaths = {"product", "performedBy"})
    List<Operation> findAllByOrderByTimestampDescIdDesc();
}
package com.example.warehouse.repository;

import com.example.warehouse.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByArticleIgnoreCase(String article);

    boolean existsByArticleIgnoreCaseAndIdNot(String article, Long id);

    Optional<Product> findByArticleIgnoreCase(String article);

    @EntityGraph(attributePaths = "category")
    List<Product> findAllByOrderByNameAsc();

    @EntityGraph(attributePaths = "category")
    List<Product> findByActiveTrueOrderByNameAsc();

    @EntityGraph(attributePaths = "category")
    @Query("select p from Product p where p.id = :id")
    Optional<Product> findWithCategoryById(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p join fetch p.category where p.id = :id")
    Optional<Product> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            select p from Product p
            join fetch p.category c
            where p.active = true
              and (:categoryId is null or c.id = :categoryId)
              and (:pattern is null
                   or lower(p.name) like :pattern
                   or lower(p.article) like :pattern
                   or lower(c.name) like :pattern)
              and (:availability = 'ALL'
                   or (:availability = 'IN_STOCK' and p.quantity > 0)
                   or (:availability = 'OUT_OF_STOCK' and p.quantity = 0))
            order by lower(p.name), p.id
            """)
    List<Product> search(@Param("pattern") String pattern,
                         @Param("categoryId") Long categoryId,
                         @Param("availability") String availability);
}
src/test/java/com/example/warehouse/ConcurrentIssueIntegrationTest.java:49:@SpringBootTest
src/test/java/com/example/warehouse/ConcurrentIssueIntegrationTest.java:51:@ActiveProfiles("test")
src/test/java/com/example/warehouse/SecurityIntegrationTest.java:31:@SpringBootTest
src/test/java/com/example/warehouse/SecurityIntegrationTest.java:33:@ActiveProfiles("test")
src/test/java/com/example/warehouse/BootstrapAdminIntegrationTest.java:28:@SpringBootTest(properties = {
src/test/java/com/example/warehouse/BootstrapAdminIntegrationTest.java:36:@ActiveProfiles("test")
src/test/java/com/example/warehouse/ProductSearchIntegrationTest.java:22:@SpringBootTest
src/test/java/com/example/warehouse/ProductSearchIntegrationTest.java:23:@ActiveProfiles("test")
src/test/java/com/example/warehouse/UserServiceIntegrationTest.java:25:@SpringBootTest
src/test/java/com/example/warehouse/UserServiceIntegrationTest.java:26:@ActiveProfiles("test")
src/test/java/com/example/warehouse/CatalogServiceIntegrationTest.java:27:@SpringBootTest
src/test/java/com/example/warehouse/CatalogServiceIntegrationTest.java:28:@ActiveProfiles("test")
src/test/java/com/example/warehouse/OperationServiceIntegrationTest.java:33:@SpringBootTest
src/test/java/com/example/warehouse/OperationServiceIntegrationTest.java:34:@ActiveProfiles("test")
src/test/java/com/example/warehouse/PageRenderingIntegrationTest.java:36:@SpringBootTest
src/test/java/com/example/warehouse/PageRenderingIntegrationTest.java:38:@ActiveProfiles("test")
Docker Compose version v5.7.2


---

## Assistant

_Thinking:_

**Testing in-memory restart behavior**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Add File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n+package com.example.warehouse;\n+\n+import com.example.warehouse.entity.Operation;\n+import com.example.warehouse.entity.OperationType;\n+import com.example.warehouse.entity.Product;\n+import com.example.warehouse.entity.Role;\n+import com.example.warehouse.entity.User;\n+import com.example.warehouse.repository.OperationRepository;\n+import com.example.warehouse.repository.ProductRepository;\n+import com.example.warehouse.repository.UserRepository;\n+import org.junit.jupiter.api.Test;\n+import org.springframework.boot.WebApplicationType;\n+import org.springframework.boot.builder.SpringApplicationBuilder;\n+import org.springframework.context.ConfigurableApplicationContext;\n+import org.springframework.security.crypto.password.PasswordEncoder;\n+\n+import java.sql.DriverManager;\n+import java.util.List;\n+import java.util.UUID;\n+\n+import static org.assertj.core.api.Assertions.assertThat;\n+\n+class DemoDataIntegrationTest {\n+\n+    @Test\n+    void seedsEmptyDatabaseAndPreservesChangesOnRestart() throws Exception {\n+        String url = \"jdbc:h2:mem:demo-restart-\" + UUID.randomUUID();\n+        // Keep the same in-memory database alive while the application restarts.\n+        try (var keepAlive = DriverManager.getConnection(url, \"sa\", \"\")) {\n+            String updatedPassword;\n+            try (var first = start(url)) {\n+                assertDemoData(first);\n+                var users = first.getBean(UserRepository.class);\n+                var encoder = first.getBean(PasswordEncoder.class);\n+                User firstEmployee = users.findByUsername(\"emp1\").orElseThrow();\n+                assertThat(encoder.matches(\"employee1\", firstEmployee.getPassword())).isTrue();\n+                assertThat(encoder.matches(\"employee2\", users.findByUsername(\"emp2\").orElseThrow().getPassword())).isTrue();\n+\n+                updatedPassword = encoder.encode(\"changedDemoPassword\");\n+                firstEmployee.setPassword(updatedPassword);\n+                users.save(firstEmployee);\n+\n+                var products = first.getBean(ProductRepository.class);\n+                Product laptop = products.findByArticleIgnoreCase(\"LAP-101\").orElseThrow();\n+                laptop.setName(\"Обновлённое название\");\n+                products.save(laptop);\n+            }\n+\n+            try (var restarted = start(url)) {\n+                assertDemoData(restarted);\n+                assertThat(restarted.getBean(UserRepository.class).findByUsername(\"emp1\").orElseThrow().getPassword())\n+                        .isEqualTo(updatedPassword);\n+                assertThat(restarted.getBean(ProductRepository.class)\n+                        .findByArticleIgnoreCase(\"LAP-101\").orElseThrow().getName())\n+                        .isEqualTo(\"Обновлённое название\");\n+            }\n+        }\n+    }\n+\n+    private ConfigurableApplicationContext start(String url) {\n+        return new SpringApplicationBuilder(WarehouseApplication.class)\n+                .web(WebApplicationType.SERVLET)\n+                .profiles(\"test\", \"demo\")\n+                .run(\"--server.port=0\", \"--spring.datasource.url=\" + url,\n+                        \"--spring.jpa.hibernate.ddl-auto=update\",\n+                        \"--warehouse.bootstrap-admin.enabled=true\", \"--warehouse.demo-data.enabled=true\");\n+    }\n+\n+    private void assertDemoData(ConfigurableApplicationContext context) {\n+        var users = context.getBean(UserRepository.class);\n+        assertThat(users.findAll()).hasSize(3);\n+        assertThat(users.findByUsername(\"admin\").orElseThrow().getRole()).isEqualTo(Role.ADMIN);\n+        for (String username : List.of(\"emp1\", \"emp2\")) {\n+            User employee = users.findByUsername(username).orElseThrow();\n+            assertThat(employee.getRole()).isEqualTo(Role.EMPLOYEE);\n+            assertThat(employee.isActive()).isTrue();\n+        }\n+\n+        var products = context.getBean(ProductRepository.class);\n+        assertThat(products.findByActiveTrueOrderByNameAsc()).hasSize(55);\n+        assertThat(products.findByArticleIgnoreCase(\"LAP-101\").orElseThrow().getQuantity()).isEqualTo(2);\n+\n+        List<Operation> operations = context.getBean(OperationRepository.class).findAllByOrderByTimestampDescIdDesc();\n+        assertThat(operations).hasSize(25);\n+        assertThat(operations).filteredOn(op -> op.getType() == OperationType.ISSUE).hasSize(15);\n+        assertThat(operations).filteredOn(op -> op.getType() == OperationType.RETURN).hasSize(10);\n+        assertThat(operations).extracting(op -> op.getPerformedBy().getUsername())\n+                .containsOnly(\"emp1\", \"emp2\");\n+        assertThat(operations).allSatisfy(op -> {\n+            int change = op.getType() == OperationType.ISSUE ? -op.getQuantity() : op.getQuantity();\n+            assertThat(op.getBalanceAfter()).isEqualTo(op.getBalanceBefore() + change).isNotNegative();\n+        });\n+    }\n+}\n*** End Patch"
}
```

Success. Updated the following files:
A src/test/java/com/example/warehouse/DemoDataIntegrationTest.java

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "mvn -B -ntp test > /tmp/opencode/warehouse-demo-test.log 2>&1; result=$?; tail -45 /tmp/opencode/warehouse-demo-test.log; exit \"$result\"",
  "timeout": 120000
}
```

( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::                (v3.3.5)

2026-12-10T16:19:48.080+03:00  INFO 9569 --- [warehouse] [           main] c.e.w.BootstrapAdminIntegrationTest      : Starting BootstrapAdminIntegrationTest using Java 17.0.5 with PID 9569 (started in <корень-репозитория>)
2026-12-10T16:19:48.080+03:00  INFO 9569 --- [warehouse] [           main] c.e.w.BootstrapAdminIntegrationTest      : The following 1 profile is active: "test"
2026-12-10T16:19:48.138+03:00  INFO 9569 --- [warehouse] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
2026-12-10T16:19:48.142+03:00  INFO 9569 --- [warehouse] [           main] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 3 ms. Found 4 JPA repository interfaces.
2026-12-10T16:19:48.177+03:00  INFO 9569 --- [warehouse] [           main] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [name: default]
2026-12-10T16:19:48.179+03:00  INFO 9569 --- [warehouse] [           main] o.h.c.internal.RegionFactoryInitiator    : HHH000026: Second-level cache disabled
2026-12-10T16:19:48.182+03:00  INFO 9569 --- [warehouse] [           main] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
2026-12-10T16:19:48.183+03:00  INFO 9569 --- [warehouse] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-5 - Starting...
2026-12-10T16:19:48.184+03:00  INFO 9569 --- [warehouse] [           main] com.zaxxer.hikari.pool.HikariPool        : HikariPool-5 - Added connection conn36: url=jdbc:h2:mem:warehouse-test-7914767c-e6ee-4989-b982-99f3f8d4dc86 user=SA
2026-12-10T16:19:48.185+03:00  INFO 9569 --- [warehouse] [           main] com.zaxxer.hikari.HikariDataSource       : HikariPool-5 - Start completed.
2026-12-10T16:19:48.229+03:00  INFO 9569 --- [warehouse] [           main] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-12-10T16:19:48.235+03:00  INFO 9569 --- [warehouse] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-12-10T16:19:48.284+03:00  INFO 9569 --- [warehouse] [           main] r$InitializeUserDetailsManagerConfigurer : Global AuthenticationManager configured with UserDetailsService bean with name warehouseUserDetailsService
2026-12-10T16:19:48.288+03:00  INFO 9569 --- [warehouse] [           main] o.s.b.a.w.s.WelcomePageHandlerMapping    : Adding welcome page template: index
2026-12-10T16:19:48.352+03:00  INFO 9569 --- [warehouse] [           main] o.s.b.t.m.w.SpringBootMockServletContext : Initializing Spring TestDispatcherServlet ''
2026-12-10T16:19:48.352+03:00  INFO 9569 --- [warehouse] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Initializing Servlet ''
2026-12-10T16:19:48.352+03:00  INFO 9569 --- [warehouse] [           main] o.s.t.web.servlet.TestDispatcherServlet  : Completed initialization in 0 ms
2026-12-10T16:19:48.356+03:00  INFO 9569 --- [warehouse] [           main] c.e.w.BootstrapAdminIntegrationTest      : Started BootstrapAdminIntegrationTest in 0.286 seconds (process running for 11.617)
2026-12-10T16:19:48.416+03:00  WARN 9569 --- [warehouse] [           main] c.e.w.config.BootstrapAdminInitializer   : Создан стартовый администратор 'bootstrap_admin'. Пароль по умолчанию необходимо сменить после первого входа.
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.783 s -- in com.example.warehouse.BootstrapAdminIntegrationTest
[INFO] Running com.example.warehouse.OperationServiceIntegrationTest
2026-12-10T16:19:48.853+03:00  INFO 9569 --- [warehouse] [           main] t.c.s.AnnotationConfigContextLoaderUtils : Could not detect default configuration classes for test class [com.example.warehouse.OperationServiceIntegrationTest]: OperationServiceIntegrationTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
2026-12-10T16:19:48.854+03:00  INFO 9569 --- [warehouse] [           main] .b.t.c.SpringBootTestContextBootstrapper : Found @SpringBootConfiguration com.example.warehouse.WarehouseApplication for test class com.example.warehouse.OperationServiceIntegrationTest
2026-12-10T16:19:48.982+03:00  INFO 9569 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Выдача: productId=34, quantity=2, balance 10 -> 8, performedBy=issue_user_b783986f
2026-12-10T16:19:49.174+03:00  INFO 9569 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Возврат: productId=37, quantity=4, balance 5 -> 9, performedBy=issue_user_393da021
2026-12-10T16:19:49.236+03:00  INFO 9569 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Выдача: productId=38, quantity=3, balance 10 -> 7, performedBy=issue_user_bc4d9695
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.387 s -- in com.example.warehouse.OperationServiceIntegrationTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 56, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  15.309 s
[INFO] Finished at: 2026-12-10T16:19:49+03:00
[INFO] ------------------------------------------------------------------------


---

## Assistant

_Thinking:_

**Adding rollback test**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n@@\n import static org.assertj.core.api.Assertions.assertThat;\n+import static org.assertj.core.api.Assertions.assertThatThrownBy;\n+\n+import com.example.warehouse.exception.DuplicateUsernameException;\n@@\n-            try (var first = start(url)) {\n+            try (var first = start(url, \"admin\")) {\n@@\n-            try (var restarted = start(url)) {\n+            try (var restarted = start(url, \"admin\")) {\n@@\n-    private ConfigurableApplicationContext start(String url) {\n+    @Test\n+    void failedSeedRollsBackAdministratorAndEmployees() throws Exception {\n+        String url = \"jdbc:h2:mem:demo-rollback-\" + UUID.randomUUID();\n+        try (var keepAlive = DriverManager.getConnection(url, \"sa\", \"\")) {\n+            assertThatThrownBy(() -> start(url, \"emp2\"))\n+                    .hasRootCauseInstanceOf(DuplicateUsernameException.class);\n+\n+            try (var restarted = start(url, \"admin\")) {\n+                assertDemoData(restarted);\n+            }\n+        }\n+    }\n+\n+    private ConfigurableApplicationContext start(String url, String adminUsername) {\n@@\n                         \"--spring.jpa.hibernate.ddl-auto=update\",\n-                        \"--warehouse.bootstrap-admin.enabled=true\", \"--warehouse.demo-data.enabled=true\");\n+                        \"--warehouse.bootstrap-admin.enabled=true\", \"--warehouse.demo-data.enabled=true\",\n+                        \"--warehouse.bootstrap-admin.username=\" + adminUsername);\n*** End Patch"
}
```

Success. Updated the following files:
M src/test/java/com/example/warehouse/DemoDataIntegrationTest.java

---

## Assistant

_Thinking:_

**Fixing the import**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n@@\n import com.example.warehouse.entity.User;\n+import com.example.warehouse.exception.DuplicateUsernameException;\n@@\n-import com.example.warehouse.exception.DuplicateUsernameException;\n-\n class DemoDataIntegrationTest {\n*** Update File: README.md\n@@\n | `emp2` | `employee2` |\n+\n+В демо-режиме `emp1` и `emp2` зарезервированы для сотрудников: не используйте\n+их в качестве логина стартового администратора.\n*** End Patch"
}
```

Success. Updated the following files:
M src/test/java/com/example/warehouse/DemoDataIntegrationTest.java
M README.md

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "mvn -B -ntp verify > /tmp/opencode/warehouse-demo-verify.log 2>&1; result=$?; tail -24 /tmp/opencode/warehouse-demo-verify.log; git diff --check && docker compose config --quiet; exit \"$result\"",
  "timeout": 120000
}
```

	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[INFO]
[ERROR] Tests run: 57, Failures: 1, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  14.308 s
[INFO] Finished at: 2026-12-10T16:20:30+03:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.2.5:test (default-test) on project warehouse: There are test failures.
[ERROR]
[ERROR] Please refer to <корень-репозитория>/target/surefire-reports for the individual test results.
[ERROR] Please refer to dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR]
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

Exit code: 1

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "grep -A18 'Failures: 1' target/surefire-reports/com.example.warehouse.DemoDataIntegrationTest.txt | head -25; cat src/main/java/com/example/warehouse/WarehouseApplication.java"
}
```

Tests run: 2, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 1.985 s <<< FAILURE! -- in com.example.warehouse.DemoDataIntegrationTest
com.example.warehouse.DemoDataIntegrationTest.failedSeedRollsBackAdministratorAndEmployees -- Time elapsed: 0.496 s <<< FAILURE!
java.lang.AssertionError:

Expecting a throwable with root cause being an instance of:
  com.example.warehouse.exception.DuplicateUsernameException
but current throwable has no cause.
Throwable that failed the check:
com.example.warehouse.exception.DuplicateUsernameException: Пользователь с логином «emp2» уже существует.
	at com.example.warehouse.service.UserService.create(UserService.java:59)
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)
	at java.base/java.lang.reflect.Method.invoke(Method.java:568)
	at org.springframework.aop.support.AopUtils.invokeJoinpointUsingReflection(AopUtils.java:355)
	at org.springframework.aop.framework.ReflectiveMethodInvocation.invokeJoinpoint(ReflectiveMethodInvocation.java:196)
	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:163)
	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:768)
	at org.springframework.transaction.interceptor.TransactionAspectSupport.invokeWithinTransaction(TransactionAspectSupport.java:379)
package com.example.warehouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WarehouseApplication {

    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
    }
}


---

## Assistant

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n@@\n             assertThatThrownBy(() -> start(url, \"emp2\"))\n-                    .hasRootCauseInstanceOf(DuplicateUsernameException.class);\n+                    .isInstanceOf(DuplicateUsernameException.class);\n*** End Patch"
}
```

Success. Updated the following files:
M src/test/java/com/example/warehouse/DemoDataIntegrationTest.java

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "set -e\nmvn -B -ntp test > /tmp/opencode/warehouse-demo-test.log 2>&1 || { tail -35 /tmp/opencode/warehouse-demo-test.log; exit 1; }\nmvn -B -ntp verify > /tmp/opencode/warehouse-demo-verify.log 2>&1 || { tail -35 /tmp/opencode/warehouse-demo-verify.log; exit 1; }\ntail -22 /tmp/opencode/warehouse-demo-verify.log\ngit diff --check\ndocker compose config --quiet\ngit status --short",
  "timeout": 120000
}
```

2026-12-10T16:21:16.629+03:00  INFO 10563 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Выдача: productId=34, quantity=2, balance 10 -> 8, performedBy=issue_user_60b30d88
2026-12-10T16:21:16.819+03:00  INFO 10563 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Возврат: productId=37, quantity=4, balance 5 -> 9, performedBy=issue_user_dbce4e95
2026-12-10T16:21:16.882+03:00  INFO 10563 --- [warehouse] [           main] c.e.warehouse.service.OperationService   : Выдача: productId=38, quantity=3, balance 10 -> 7, performedBy=issue_user_c7ebc36d
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.387 s -- in com.example.warehouse.OperationServiceIntegrationTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 57, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO]
[INFO] --- maven-jar-plugin:3.4.2:jar (default-jar) @ warehouse ---
[INFO] Building jar: <корень-репозитория>/target/warehouse-1.0.0-SNAPSHOT.jar
[INFO]
[INFO] --- spring-boot-maven-plugin:3.3.5:repackage (repackage) @ warehouse ---
[INFO] Replacing main artifact <корень-репозитория>/target/warehouse-1.0.0-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
[INFO] The original artifact has been renamed to <корень-репозитория>/target/warehouse-1.0.0-SNAPSHOT.jar.original
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  14.194 s
[INFO] Finished at: 2026-12-10T16:21:17+03:00
[INFO] ------------------------------------------------------------------------
 M README.md
 M compose.yaml
 M src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java
 M src/main/java/com/example/warehouse/config/DemoDataInitializer.java
 M src/main/resources/application-dev.yml
 M src/main/resources/application.yml
?? src/test/java/com/example/warehouse/DemoDataIntegrationTest.java


---

## Assistant

При первом запуске через Docker Compose на пустой базе теперь автоматически создаются стартовый администратор и два сотрудника: `emp1` / `employee1` и `emp2` / `employee2`.

В каталог добавляются **55 товаров**: ноутбуки, видеокарты, принтеры и МФУ, мониторы и периферия. В журнал добавляются **25 операций**: 15 выдач и 10 частичных возвратов. Остатки товаров учитывают эти операции.

При перезапуске с той же базой данные не дублируются и не перезаписываются. В [README.md](README.md#демонстрационные-данные) описаны учётные записи, состав набора и способ отключить его для рабочей установки.

`mvn verify` прошёл: **57 тестов**, включая проверку повторного запуска и отката при сбое заполнения. Конфигурация Docker Compose также проверена.

---

## User

После сборки командой sudo docker compose up --build -d --wait приложение поднялось, но демо данных нет, пользователей emp1 emp2 нет. Данные должны загружаться не в dev режиме а всегда.

---

## Assistant

_Thinking:_

**Checking existing records****Reusing categories**

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "git status --short; cat src/main/java/com/example/warehouse/config/{BootstrapAdminInitializer,DemoDataInitializer}.java; cat compose.yaml; grep -n -E 'demo|демо|пуст' README.md; cat src/main/java/com/example/warehouse/repository/CategoryRepository.java"
}
```

 M README.md
 M compose.yaml
 M src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java
 M src/main/java/com/example/warehouse/config/DemoDataInitializer.java
 M src/main/resources/application-dev.yml
 M src/main/resources/application.yml
?? src/test/java/com/example/warehouse/DemoDataIntegrationTest.java
package com.example.warehouse.config;

import com.example.warehouse.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Order(10)
@ConditionalOnProperty(prefix = "warehouse.bootstrap-admin", name = "enabled",
        havingValue = "true", matchIfMissing = true)
public class BootstrapAdminInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(BootstrapAdminInitializer.class);

    private final UserService userService;
    private final ObjectProvider<DemoDataInitializer> demoDataInitializer;
    private final String username;
    private final String password;
    private final String displayName;

    public BootstrapAdminInitializer(UserService userService,
                                     ObjectProvider<DemoDataInitializer> demoDataInitializer,
                                     @Value("${warehouse.bootstrap-admin.username:admin}") String username,
                                     @Value("${warehouse.bootstrap-admin.password:ADMIN}") String password,
                                     @Value("${warehouse.bootstrap-admin.display-name:Администратор}") String displayName) {
        this.userService = userService;
        this.demoDataInitializer = demoDataInitializer;
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        boolean created = userService.createAdminIfNoUsers(username, password, displayName);
        if (created) {
            demoDataInitializer.ifAvailable(DemoDataInitializer::seedEmptyCatalog);
            log.warn("Создан стартовый администратор '{}'. Пароль по умолчанию необходимо сменить после первого входа.",
                    username);
        }
    }
}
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
import com.example.warehouse.service.OperationService;
import com.example.warehouse.service.UserService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@Profile({"demo", "dev"})
@ConditionalOnProperty(prefix = "warehouse.demo-data", name = "enabled", havingValue = "true")
public class DemoDataInitializer {

    private final UserService userService;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final OperationRepository operationRepository;
    private final OperationService operationService;

    public DemoDataInitializer(UserService userService,
                               CategoryRepository categoryRepository,
                               ProductRepository productRepository,
                               OperationRepository operationRepository,
                               OperationService operationService) {
        this.userService = userService;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
        this.operationService = operationService;
    }

    // Вызывается только при создании первого администратора, в той же транзакции.
    void seedEmptyCatalog() {
        if (categoryRepository.count() != 0 || productRepository.count() != 0 || operationRepository.count() != 0) {
            return;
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
services:
  warehouse:
    build: .
    ports:
      - "127.0.0.1:${WAREHOUSE_PORT:-8080}:8080"
    environment:
      TZ: "${WAREHOUSE_TZ:-Etc/UTC}"
      WAREHOUSE_ADMIN_USERNAME: "${WAREHOUSE_ADMIN_USERNAME:-admin}"
      WAREHOUSE_ADMIN_PASSWORD: "${WAREHOUSE_ADMIN_PASSWORD:-ADMIN}"
      SPRING_PROFILES_ACTIVE: demo
      WAREHOUSE_DEMO_DATA_ENABLED: "${WAREHOUSE_DEMO_DATA_ENABLED:-true}"
    volumes:
      - warehouse-data:/app/data
    restart: unless-stopped

volumes:
  warehouse-data:
20:- При первом запуске на пустой базе создаётся администратор `admin` / `ADMIN`
48:только для локальной проверки на пустой базе; для реального использования
49:задайте уникальный пароль и отключите [демо-данные](#демонстрационные-данные)
70:пустой базе. После смены пароля в интерфейсе удалите стартовый пароль из `.env`
95:Чтобы загрузить демо-данные при запуске на пустом томе без Compose, добавьте
96:`--env SPRING_PROFILES_ACTIVE=demo` перед именем образа.
122:Без Compose используйте отдельные имена тестового контейнера и пустого тома,
145:Docker Compose по умолчанию запускается с профилем `demo`. Для локального
149:mvn spring-boot:run -Dspring-boot.run.profiles=demo
152:При первом запуске на пустой базе, помимо стартового администратора,
160:В демо-режиме `emp1` и `emp2` зарезервированы для сотрудников: не используйте
170:даже если включить профиль `demo` позже.
174:аккаунты. При запуске без профилей `demo` и `dev` демо-набор не загружается.
183:пустая база и загружается тот же демо-набор. Для сохранения данных между
184:запусками используйте профиль `demo`.
206:  config/       конфигурация безопасности, bootstrap администратора, demo-данные
package com.example.warehouse.repository;

import com.example.warehouse.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    List<Category> findAllByOrderByNameAsc();

    List<Category> findByActiveTrueOrderByNameAsc();
}


---

## Assistant

_Thinking:_

**Checking admin seed gate**

Нашёл причину: загрузка была привязана к созданию администратора, а Compose сохраняет его в томе при пересборке. Уберу зависимость от профиля и сделаю так, чтобы база, в которой есть только администратор, получила полный демо-набор без удаления тома. Уже заполненный склад останется без изменений.

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java\n@@\n         boolean created = userService.createAdminIfNoUsers(username, password, displayName);\n+        demoDataInitializer.ifAvailable(DemoDataInitializer::seedUnusedWarehouse);\n         if (created) {\n-            demoDataInitializer.ifAvailable(DemoDataInitializer::seedEmptyCatalog);\n*** Update File: src/main/java/com/example/warehouse/config/DemoDataInitializer.java\n@@\n import com.example.warehouse.repository.ProductRepository;\n+import com.example.warehouse.repository.UserRepository;\n import com.example.warehouse.service.OperationService;\n import com.example.warehouse.service.UserService;\n+import org.slf4j.Logger;\n+import org.slf4j.LoggerFactory;\n import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;\n-import org.springframework.context.annotation.Profile;\n import org.springframework.stereotype.Component;\n@@\n-@Profile({\"demo\", \"dev\"})\n @ConditionalOnProperty(prefix = \"warehouse.demo-data\", name = \"enabled\", havingValue = \"true\")\n public class DemoDataInitializer {\n \n+    private static final Logger log = LoggerFactory.getLogger(DemoDataInitializer.class);\n+\n+    private final UserRepository userRepository;\n@@\n-    public DemoDataInitializer(UserService userService,\n+    public DemoDataInitializer(UserRepository userRepository,\n+                               UserService userService,\n@@\n-        this.userService = userService;\n+        this.userRepository = userRepository;\n+        this.userService = userService;\n@@\n-    // Вызывается только при создании первого администратора, в той же транзакции.\n-    void seedEmptyCatalog() {\n-        if (categoryRepository.count() != 0 || productRepository.count() != 0 || operationRepository.count() != 0) {\n+    // После bootstrap администратора, включая обновление существующей базы с одним администратором.\n+    void seedUnusedWarehouse() {\n+        if (userRepository.count() != 1 || userRepository.countByRoleAndActiveTrue(Role.ADMIN) != 1\n+                || categoryRepository.count() != 0 || productRepository.count() != 0 || operationRepository.count() != 0) {\n             return;\n         }\n@@\n                 \"Гарнитура HyperX Cloud III\", \"USB-концентратор Anker 341\");\n+        log.info(\"Загружены демонстрационные данные склада.\");\n*** Update File: compose.yaml\n@@\n-      SPRING_PROFILES_ACTIVE: demo\n*** Update File: README.md\n@@\n-Чтобы загрузить демо-данные при запуске на пустом томе без Compose, добавьте\n-`--env SPRING_PROFILES_ACTIVE=demo` перед именем образа.\n-\n@@\n-Docker Compose по умолчанию запускается с профилем `demo`. Для локального\n-запуска с той же файловой базой используйте:\n-\n-```bash\n-mvn spring-boot:run -Dspring-boot.run.profiles=demo\n-```\n-\n-При первом запуске на пустой базе, помимо стартового администратора,\n-создаются два сотрудника с ролью `EMPLOYEE`:\n+Демо-данные включены по умолчанию при любом способе запуска; профиль `dev`\n+не нужен. При первом запуске на пустой базе, помимо стартового администратора,\n+создаются два сотрудника с ролью `EMPLOYEE`:\n@@\n-При перезапуске с той же базой данные не добавляются повторно и не\n-перезаписываются. Демо-набор не добавляется и в уже используемую базу,\n-даже если включить профиль `demo` позже.\n+Если после предыдущего запуска в базе остался только активный администратор,\n+а категорий, товаров и операций ещё нет, демо-набор загрузится при обновлении.\n+Например, запустите `sudo docker compose up --build -d --wait` с тем же томом:\n+удалять его не нужно. Если в базе уже есть другие пользователи или данные\n+склада, заполнение пропускается. Повторный запуск не дублирует и не\n+перезаписывает данные.\n@@\n-Для рабочей установки через Compose добавьте `WAREHOUSE_DEMO_DATA_ENABLED=false`\n-в `.env` **до первого запуска**. Эта настройка не удаляет уже созданные\n-аккаунты. При запуске без профилей `demo` и `dev` демо-набор не загружается.\n+Для рабочей установки задайте `WAREHOUSE_DEMO_DATA_ENABLED=false`\n+**до первого запуска** (через `.env` для Compose или переменную окружения\n+приложения для других способов запуска). Эта настройка не удаляет уже\n+созданные аккаунты.\n@@\n-пустая база и загружается тот же демо-набор. Для сохранения данных между\n-запусками используйте профиль `demo`.\n+пустая база и загружается тот же демо-набор. Для сохранения данных между\n+запусками запускайте приложение без профиля `dev`.\n*** Update File: AGENTS.md\n@@\n-- Храните пароли только в виде хешей, полученных через Spring Security `PasswordEncoder`. Не вносите рабочие секреты в исходники и не логируйте пароли. Демо-данные ограничивайте профилями разработки, демонстрации и тестирования.\n+- Храните пароли только в виде хешей, полученных через Spring Security `PasswordEncoder`. Не вносите рабочие секреты в исходники и не логируйте пароли. Демо-данные по умолчанию загружаются в неиспользованную базу независимо от профиля; для рабочей установки предусмотрите явное отключение.\n*** Update File: ARCHITECTURE.md\n@@\n-Начальные данные должны использоваться только для development/demo/test сценариев и не должны мешать нормальному запуску приложения.\n+Демонстрационный набор загружается по умолчанию независимо от профиля запуска, если есть только активный администратор и пусты категории, товары и журнал операций. Это позволяет заполнить и том от предыдущего запуска, в котором ещё не начали работу. Для рабочей установки набор отключается настройкой `WAREHOUSE_DEMO_DATA_ENABLED=false`.\n*** End Patch"
}
```

Success. Updated the following files:
M src/main/java/com/example/warehouse/config/BootstrapAdminInitializer.java
M src/main/java/com/example/warehouse/config/DemoDataInitializer.java
M compose.yaml
M README.md
M AGENTS.md
M ARCHITECTURE.md

---

## Assistant

_Thinking:_

**Preparing test scenarios**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n@@\n         // Keep the same in-memory database alive while the application restarts.\n         try (var keepAlive = DriverManager.getConnection(url, \"sa\", \"\")) {\n+            String adminPassword;\n+            try (var existing = start(url, \"admin\", \"--warehouse.demo-data.enabled=false\")) {\n+                var users = existing.getBean(UserRepository.class);\n+                assertThat(users.findAll()).hasSize(1);\n+                assertThat(existing.getBean(ProductRepository.class).count()).isZero();\n+                adminPassword = users.findByUsername(\"admin\").orElseThrow().getPassword();\n+            }\n+\n             String updatedPassword;\n             try (var first = start(url, \"admin\")) {\n                 assertDemoData(first);\n                 var users = first.getBean(UserRepository.class);\n+                assertThat(users.findByUsername(\"admin\").orElseThrow().getPassword()).isEqualTo(adminPassword);\n@@\n-    private ConfigurableApplicationContext start(String url, String adminUsername) {\n+    private ConfigurableApplicationContext start(String url, String adminUsername, String... overrides) {\n+        var args = new java.util.ArrayList<>(List.of(\"--server.port=0\", \"--spring.datasource.url=\" + url,\n+                \"--warehouse.bootstrap-admin.username=\" + adminUsername));\n+        args.addAll(List.of(overrides));\n         return new SpringApplicationBuilder(WarehouseApplication.class)\n                 .web(WebApplicationType.SERVLET)\n-                .profiles(\"test\", \"demo\")\n-                .run(\"--server.port=0\", \"--spring.datasource.url=\" + url,\n-                        \"--spring.jpa.hibernate.ddl-auto=update\",\n-                        \"--warehouse.bootstrap-admin.enabled=true\", \"--warehouse.demo-data.enabled=true\",\n-                        \"--warehouse.bootstrap-admin.username=\" + adminUsername);\n+                .run(args.toArray(String[]::new));\n*** End Patch"
}
```

Success. Updated the following files:
M src/test/java/com/example/warehouse/DemoDataIntegrationTest.java

---

## Assistant

_Thinking:_

**Checking Docker access**

**Tool: patch**

**Input:**
```json
{
  "patchText": "*** Begin Patch\n*** Update File: src/test/java/com/example/warehouse/DemoDataIntegrationTest.java\n@@\n-import com.example.warehouse.entity.Operation;\n+import com.example.warehouse.entity.Category;\n+import com.example.warehouse.entity.Operation;\n@@\n import com.example.warehouse.exception.DuplicateUsernameException;\n+import com.example.warehouse.repository.CategoryRepository;\n@@\n import java.sql.DriverManager;\n+import java.util.ArrayList;\n@@\n-    void seedsEmptyDatabaseAndPreservesChangesOnRestart() throws Exception {\n+    void seedsPreviouslyInitializedWarehouseAndPreservesChangesOnRestart() throws Exception {\n@@\n     @Test\n+    void skipsWarehouseWithExistingCatalog() throws Exception {\n+        String url = \"jdbc:h2:mem:demo-existing-\" + UUID.randomUUID();\n+        try (var keepAlive = DriverManager.getConnection(url, \"sa\", \"\")) {\n+            try (var existing = start(url, \"admin\", \"--warehouse.demo-data.enabled=false\")) {\n+                existing.getBean(CategoryRepository.class).save(new Category(\"Рабочая категория\", null));\n+            }\n+\n+            try (var restarted = start(url, \"admin\")) {\n+                assertThat(restarted.getBean(UserRepository.class).count()).isEqualTo(1);\n+                assertThat(restarted.getBean(CategoryRepository.class).count()).isEqualTo(1);\n+                assertThat(restarted.getBean(ProductRepository.class).count()).isZero();\n+                assertThat(restarted.getBean(OperationRepository.class).count()).isZero();\n+            }\n+        }\n+    }\n+\n+    @Test\n     void failedSeedRollsBackAdministratorAndEmployees() throws Exception {\n@@\n-        var args = new java.util.ArrayList<>(List.of(\"--server.port=0\", \"--spring.datasource.url=\" + url,\n+        var args = new ArrayList<>(List.of(\"--server.port=0\", \"--spring.datasource.url=\" + url,\n*** End Patch"
}
```

Success. Updated the following files:
M src/test/java/com/example/warehouse/DemoDataIntegrationTest.java

---

## Assistant

**Tool: shell**

**Input:**
```json
{
  "background": false,
  "command": "set -e\nmvn -B -ntp test > /tmp/opencode/warehouse-demo-test.log 2>&1 || { tail -45 /tmp/opencode/warehouse-demo-test.log; exit 1; }\nmvn -B -ntp verify > /tmp/opencode/warehouse-demo-verify.log 2>&1 || { tail -45 /tmp/opencode/warehouse-demo-verify.log; exit 1; }\ngrep -E 'Tests run:|BUILD SUCCESS' /tmp/opencode/warehouse-demo-verify.log | tail -3\ndocker compose config --quiet\ngit diff --check",
  "timeout": 120000
}
```

[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.381 s -- in com.example.warehouse.OperationServiceIntegrationTest
[INFO] Tests run: 58, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS


---

## Assistant

Исправил: демо-данные теперь загружаются по умолчанию без профиля `dev`. Раньше загрузка пропускалась, если администратор уже был создан и сохранился в томе Docker.

Пересоберите приложение с тем же томом — удалять его не нужно:

```bash
sudo docker compose up --build -d --wait
```

Если в базе есть только активный администратор, а каталог и журнал пусты, появятся `emp1` / `employee1`, `emp2` / `employee2`, **55 товаров** и **25 операций**. Уже используемая база не меняется, повторные запуски не создают дубликатов.

`mvn verify` прошёл: **58 тестов**, включая загрузку в базу с уже созданным администратором. Конфигурация Compose проверена; контейнер на вашем томе я не перезапускал.
