package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Product;
import com.techelevator.model.User;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcProductDao implements ProductDao{
    private final JdbcTemplate jdbcTemplate;
    public JdbcProductDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY product_id";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

            while (results.next()) {
                Product product = mapRowToProducts(results);
                products.add(product);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return products;
    }

    @Override
    public Product getProductByName(String productName) {
        Product product = null;
        String sql = "SELECT * FROM products pro WHERE pro.name = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productName);

            if (results.next()) {
                product = mapRowToProducts(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return product;
    }

    @Override
    public Product getProductBySku(String productSku) {
        Product product = null;
        String sql = "SELECT * FROM products WHERE product_sku = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productSku);

            if (results.next()) {
                product = mapRowToProducts(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return product;
    }

    @Override
    public Product getProductByProductId(int productId) {
        Product product = null;
        String sql = "SELECT * FROM products WHERE product_id = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);

            if (results.next()) {
                product = mapRowToProducts(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return product;
    }
    @Override
    public Product addProduct(Product product) {
        String sql = "INSERT INTO products(product_sku, name, description, price, image_name) VALUES(?, ?, ?, ?, ?) RETURNING product_id;";
        int newProductId = jdbcTemplate.queryForObject(sql, int.class, product.getProductSku(), product.getName(), product.getDescription(), product.getPrice(), product.getImageName());
        return getProductByProductId(newProductId);
    }



    @Override
    public Product updateProduct(Product productToUpdate){
        String sql = "UPDATE products SET product_sku = ?, name = ?, description = ?, price = ?, image_name = ? WHERE product_id = ?;";
        Product updatedProduct = null;

        jdbcTemplate.update(sql, productToUpdate.getProductSku(), productToUpdate.getName(), productToUpdate.getDescription(), productToUpdate.getPrice(), productToUpdate.getImageName(), productToUpdate.getProductId());

        return getProductByProductId(productToUpdate.getProductId());
    }

    @Override
    public List<Product> deleteProduct(int productId){
        String sql = "DELETE FROM products WHERE product_id = ?;";

        int rowsAffected = jdbcTemplate.update(sql, productId);

        //return rowsAffected > 0;
        return getProducts();
    }

    private Product mapRowToProducts(SqlRowSet rs) {
        Product product = new Product();
        product.setProductId(rs.getInt("product_id"));
        product.setProductSku(rs.getString("product_sku"));
        product.setName(rs.getString("name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getBigDecimal("price"));
        product.setImageName(rs.getString("image_name"));
        return product;
    }
}

