package fr._42.repositories;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
    @DisplayName("Test connection from data source against null")
    public void getConnectionTest() {
        try {
            assertNotNull(dataSource.getConnection());
        } catch (SQLException e) {
        }
    }

    @Test
    @DisplayName("Test findAllProducts against EXPECTED_FIND_ALL_PRODUCTS successfully ")
    public void testFindAllProductsSuccessfully() {
        assertEquals(EXPECTED_FIND_ALL_PRODUCTS, productsRepo.findAll());
    }

    @ParameterizedTest
    @ValueSource(longs = {1L})
    @DisplayName("test findById to fetch an existing record successfully")
    public void testFindProductByIdSuccessfully(Long id) {
        assertEquals(Optional.of(EXPECTED_FIND_BY_ID_PRODUCT), productsRepo.findById(id));
    }

    @Test
    @DisplayName("update product data with new data successfully")
    public void testUpdateExistingProductSuccessfully() {
        productsRepo.update(EXPECTED_UPDATED_PRODUCT);
        assertEquals(Optional.of(EXPECTED_UPDATED_PRODUCT), productsRepo.findById(EXPECTED_UPDATED_PRODUCT.getIdentifier()));
    }

    @Test
    @DisplayName("update non existing product and it should be fail")
    public void testUpdateNonExistingProductSuccessfully() {
        productsRepo.update(new Product(100L, "product 100", 100L));
        assertEquals(Optional.empty(), productsRepo.findById(100L));
    }

    @Test
    @DisplayName("test adding new record to DB successfully")
    public void testSaveNewRecordToDB() {
        productsRepo.save(new Product(null, EXPECTED_SAVE_PRODUCT.getName(), EXPECTED_SAVE_PRODUCT.getPrice()));
        assertEquals(Optional.of(EXPECTED_SAVE_PRODUCT), productsRepo.findById(7L));
    }

    @Test
    @DisplayName("test delete of a record from db successfully")
    public void testDeleteRecordFromDb() {
        productsRepo.delete(2L);
        assertEquals(Optional.empty(), productsRepo.findById(2L));
    }
}
