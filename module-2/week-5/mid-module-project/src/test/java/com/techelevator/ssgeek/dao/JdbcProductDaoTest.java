package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//import static org.junit.jupiter.api.Assertions.assertEquals;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class JdbcProductDaoTest extends BaseDaoTest {
    private final Product TEST_1 = new Product(1, "Product 1", "Description 1", new BigDecimal("9.99"), "product-1.png");
    private final Product TEST_2 = new Product(2, "Product 2", "Description 2", new BigDecimal("19.00"), "product-2.png");
    private final Product TEST_3 = new Product(3, "Product 3", "Description 3", new BigDecimal("123.45"), "product-3.png");
    private final Product TEST_4 = new Product(4, "Product 4", "Description 4", new BigDecimal("0.99"), "product-4.png");
    private JdbcProductDao dao;
    @BeforeEach
    public void setup() {
        dao = new JdbcProductDao(dataSource);
    }

    @Test
    public void getProductById_returns_correct_product() {
        Product product = dao.getProductById(1);
        assertNotNull(product, "Product should not be null");
        assertProductsMatch(TEST_1, product, "Returning incorrect Product.");
    }

    @Test
    public void getProducts_returns_correct_list_of_products(){
        List<Product> productList = dao.getProducts();
        assertNotNull(productList, "productList should not be null");

        assertEquals(4, productList.size());
        assertProductsMatch(TEST_1, productList.get(0), "List does not match");
        assertProductsMatch(TEST_2, productList.get(1), "List does not match");
        assertProductsMatch(TEST_3, productList.get(2), "List does not match");
        assertProductsMatch(TEST_4, productList.get(3), "List does not match");
    }

    @Test
    public void getProductsWithNoSales_returns_list_of_products_with_no_sales(){
        List<Product> productListWithNoSales = dao.getProductsWithNoSales();
        assertNotNull(productListWithNoSales, "productListWithNoSales should not be null");

        assertEquals(1, productListWithNoSales.size(), "List is not the correct size");
        assertProductsMatch(TEST_3, productListWithNoSales.get(0), "Products in list do not match");
    }

    @Test
    public void createProduct_successfully_creates_new_product(){
        Product createdProduct = new Product(5, "Product 5", "Description 5", new BigDecimal(10.00), "product-5.png");
        Product newProduct = dao.createProduct(createdProduct);
        assertNotNull(newProduct, "newProduct should not be null");

        int newId = newProduct.getProductId();
        assertTrue(newId > 0);

        Product retrievedProduct = dao.getProductById(newId);
        assertProductsMatch(retrievedProduct, newProduct, "Product was not created successfully");
    }

    @Test
    public void updateProduct_successfully_updates_product_details(){
       Product productUpdate = dao.getProductById(1);
       productUpdate.setName("1 Product");
       productUpdate.setDescription("Script 1");
       productUpdate.setPrice(new BigDecimal("10.00"));
       productUpdate.setImageName("Product1-1.png");

       Product updatedProduct = dao.updateProduct(productUpdate);
       assertNotNull(updatedProduct, "updatedProduct should not be null");
       Product retrievedProduct = dao.getProductById(1);
       assertProductsMatch(retrievedProduct, updatedProduct, "Product was not successfully updated");
    }

    @Test
    public void deleteProductById_successfully_deletes_correct_product(){
        int rowsAffected = dao.deleteProductById(4);
        assertEquals(1, rowsAffected, "Incorrect number of rows deleted");

        Product retrievedProduct = dao.getProductById(4);
        assertNull(retrievedProduct);
    }

    private void assertProductsMatch(Product expected, Product actual, String message) {
        assertEquals(expected.getProductId(), actual.getProductId(), message);
        assertEquals(expected.getName(), actual.getName(), message);
        assertEquals(expected.getDescription(), actual.getDescription(), message);
        assertEquals(expected.getPrice(), actual.getPrice(), message);
        assertEquals(expected.getImageName(), actual.getImageName(), message);
    }
}
