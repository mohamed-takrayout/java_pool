package fr._42.repositories;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import fr._42.models.Product;

public class ProductsRepositoryJdbcImplTest {

    final List<Product> EXPECTED_FIND_ALL_PRODUCTS = List.of(
            new Product(0L, "product 0", 1234L),
            new Product(1L, "product 1", 1234L),
            new Product(2L, "product 2", 1234L),
            new Product(3L, "product 3", 1234L),
            new Product(4L, "product 4", 1234L),
            new Product(5L, "product 5", 1234L),
            new Product(6L, "product 6", 1234L)
    );
    final Product EXPECTED_FIND_BY_ID_PRODUCT = new Product(1L, "product 1", 1234L);
    final Product EXPECTED_UPDATED_PRODUCT = new Product(4L, "Product 444", 12345L);
    final Product EXPECTED_SAVE_PRODUCT = new Product(7L, "Product 7", 7L);

    EmbeddedDatabase dataSource;
    ProductsRepository productsRepo;

    @BeforeEach
    public void init() {
        dataSource = new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.HSQL)
                .setScriptEncoding("UTF-8")
                .addScript("schema.sql")
                .addScript("data.sql")
                .build();
        productsRepo = new ProductsRepositoryJdbcImpl(dataSource);
    }

    @AfterEach
    void shutdown() {
        dataSource.shutdown();
    }

    @Test
    public void getConnectionTest() {
        try {
            assertNotNull(dataSource.getConnection());
        } catch (SQLException e) {
        }
    }

    @Test
    @DisplayName("Test findAllProducts against EXPECTED_FIND_ALL_PRODUCTS successfully ")
    public void testFindAllProductsSuccessfully() {
        assertArrayEquals(productsRepo.findAll().toArray(), EXPECTED_FIND_ALL_PRODUCTS.toArray());
    }

    @ParameterizedTest
    @ValueSource(longs = {1L})
    @DisplayName("test findById 1 successfully")
    public void testFindProductByIdSuccessfully(Long id) {
        assertEquals(EXPECTED_FIND_BY_ID_PRODUCT, productsRepo.findById(id).orElse(null));
    }

    @Test
    @DisplayName("update  product with new one")
    public void testUpdateExistingProductSuccessfully() {
        try {
            productsRepo.update(EXPECTED_UPDATED_PRODUCT);
            assertEquals(EXPECTED_UPDATED_PRODUCT, productsRepo.findById(EXPECTED_UPDATED_PRODUCT.getId()).orElse(null));
        } catch (Exception e) {
            fail("Could not update an existing product");
        }
    }

    @Test
    @DisplayName("update non existing product")
    public void testUpdateNonExistingProductSuccessfully() {
        try {
            productsRepo.update(new Product(100L, "product 100", 100L));
        } catch (Exception e) {
            // success("Could not update an existing product");
        }
        assertEquals(null, productsRepo.findById(100L).orElse(null));
    }

    @Test
    void testSaveNewRecordToDB() {
        productsRepo.save(new Product(null, EXPECTED_SAVE_PRODUCT.getName(), EXPECTED_SAVE_PRODUCT.getPrice()));
        assertEquals(EXPECTED_SAVE_PRODUCT, productsRepo.findById(7L).orElse(null));
    }

    @Test
    void testDeleteRecordFromDb() {
        productsRepo.delete(2L);
        assertEquals(null, productsRepo.findById(2L).orElse(null));
    }
}
