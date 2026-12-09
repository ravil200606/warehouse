package com.example.warehouse;

import com.example.warehouse.dto.ProductSearchCriteria;
import com.example.warehouse.entity.Category;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.Unit;
import com.example.warehouse.repository.CategoryRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProductSearchIntegrationTest {

    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    private String token;
    private Category computers;
    private Category office;
    private Product laptopLenovo;
    private Product laptopHp;
    private Product pen;
    private Product archivedLaptop;

    @BeforeEach
    void setUp() {
        token = UUID.randomUUID().toString().substring(0, 8);
        computers = categoryRepository.save(new Category("Компьютерная техника " + token, null));
        office = categoryRepository.save(new Category("Канцелярия " + token, null));

        laptopLenovo = product("Ноутбук Lenovo " + token, "LAP-" + token, computers, 5, true);
        laptopHp = product("Ноутбук HP " + token, "HP-" + token, computers, 0, true);
        pen = product("Ручка шариковая " + token, "PEN-" + token, office, 3, true);
        archivedLaptop = product("Ноутбук архивный " + token, "OLD-" + token, computers, 10, false);
    }

    @Test
    void searchByTokenReturnsOnlyActiveProducts() {
        List<Product> result = productService.search(criteria(token, null, null));

        assertThat(result).extracting(Product::getId)
                .containsExactlyInAnyOrder(laptopLenovo.getId(), laptopHp.getId(), pen.getId())
                .doesNotContain(archivedLaptop.getId());
    }

    @Test
    void searchByNameIsCaseInsensitiveAndPartial() {
        List<Product> result = productService.search(criteria("ноутбук", null, null));

        assertThat(result).extracting(Product::getId)
                .contains(laptopLenovo.getId(), laptopHp.getId())
                .doesNotContain(pen.getId(), archivedLaptop.getId());
    }

    @Test
    void searchByArticleFindsExactProduct() {
        List<Product> result = productService.search(criteria("LAP-" + token, null, null));

        assertThat(result).extracting(Product::getId).containsExactly(laptopLenovo.getId());
    }

    @Test
    void searchByCategoryNameFindsProducts() {
        List<Product> result = productService.search(criteria("Канцелярия", null, null));

        assertThat(result).extracting(Product::getId).containsExactly(pen.getId());
    }

    @Test
    void filterByCategoryId() {
        List<Product> result = productService.search(criteria(token, computers.getId(), null));

        assertThat(result).extracting(Product::getId)
                .containsExactlyInAnyOrder(laptopLenovo.getId(), laptopHp.getId())
                .doesNotContain(pen.getId(), archivedLaptop.getId());
    }

    @Test
    void filterByAvailability() {
        assertThat(productService.search(criteria(token, null, ProductSearchCriteria.AVAILABILITY_IN_STOCK)))
                .extracting(Product::getId)
                .containsExactlyInAnyOrder(laptopLenovo.getId(), pen.getId());

        assertThat(productService.search(criteria(token, null, ProductSearchCriteria.AVAILABILITY_OUT_OF_STOCK)))
                .extracting(Product::getId)
                .containsExactly(laptopHp.getId());
    }

    @Test
    void unknownAvailabilityFallsBackToAll() {
        assertThat(productService.search(criteria(token, null, "UNKNOWN")))
                .extracting(Product::getId)
                .containsExactlyInAnyOrder(laptopLenovo.getId(), laptopHp.getId(), pen.getId());
    }

    private ProductSearchCriteria criteria(String query, Long categoryId, String availability) {
        ProductSearchCriteria criteria = new ProductSearchCriteria();
        criteria.setQuery(query);
        criteria.setCategoryId(categoryId);
        if (availability != null) {
            criteria.setAvailability(availability);
        }
        return criteria;
    }

    private Product product(String name, String article, Category category, int quantity, boolean active) {
        Product product = new Product(name, article, category, null, Unit.PIECE);
        product.setQuantity(quantity);
        product.setActive(active);
        return productRepository.save(product);
    }
}
