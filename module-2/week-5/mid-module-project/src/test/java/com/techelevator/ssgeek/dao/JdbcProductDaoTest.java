package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class JdbcProductDaoTest extends BaseDaoTest {
    private JdbcProductDao dao;
    @BeforeEach
    public void setup() {
        dao = new JdbcProductDao(dataSource);
    }

    @Test
    public void getProductById_returns_correct_product() {}

    @Test
    public void getProducts_returns_correct_list_of_products(){}

    @Test
    public void getProductsWithNoSales_returns_list_of_products_with_no_sales(){}

    @Test
    public void createProduct_successfully_creates_new_product(){}

    @Test
    public void updateProduct_successfully_updates_product_details(){}

    @Test
    public void deleteProductById_successfully_deletes_correct_product(){}

    private void assertProductsMatch(Product expected, Product actual, String message) {
        assertEquals(expected.getProductId(), actual.getProductId(), message);
        assertEquals(expected.getName(), actual.getName(), message);
        assertEquals(expected.getDescription(), actual.getDescription(), message);
        assertEquals(expected.getPrice(), actual.getPrice(), message);
        assertEquals(expected.getImageName(), actual.getImageName(), message);
    }
}
