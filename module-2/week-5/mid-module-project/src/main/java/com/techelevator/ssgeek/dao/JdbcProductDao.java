package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Customer;
import com.techelevator.ssgeek.model.Product;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcProductDao implements ProductDao {
    private final String PRODUCT_SELECT = "SELECT product_id, name, description, price, image_name FROM product ";
    private final JdbcTemplate jdbcTemplate;

    public JdbcProductDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    @Override
    public Product getProductById(int productId) {
        Product product = null;
        String sql = PRODUCT_SELECT + "WHERE product_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);

        while (results.next()) {
           product = mapRowToProduct(results);
        }
        return product;
    }

    @Override
    public List<Product> getProducts() {
        List<Product> productList = new ArrayList<>();
        String sql = PRODUCT_SELECT;
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()) {
            productList.add(mapRowToProduct(results));
        }
        return productList;
    }

    @Override
    public List<Product> getProductsWithNoSales() {
        List<Product> productList = new ArrayList<>();
        String sql = "SELECT product.product_id, product.name, description, price, image_name " +
                "FROM product " +
                "LEFT JOIN line_item ON line_item.product_id = product.product_id " +
                "WHERE sale_id IS NULL";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()) {
            productList.add(mapRowToProduct(results));
        }
        return productList;
    }

    @Override
    public Product createProduct(Product newProduct) {
        Product newestProduct = null;
        String sql = "INSERT INTO product (name, description, price, image_name) VALUES (?, ?, ?, ?) " +
                "RETURNING product_id";

        try {
            Integer newProductId = jdbcTemplate.queryForObject(sql, int.class, newProduct.getName(), newProduct.getDescription(), newProduct.getPrice(), newProduct.getImageName());

            newestProduct = getProductById(newProductId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return newestProduct;
    }

    @Override
    public Product updateProduct(Product updatedProduct) {
        Product productUpdate = null;
        String sql = "UPDATE product SET name = ?, description = ?, price = ?, image_name = ? " +
                "WHERE product_id = ?";

        try {
            Integer rowsAffected = jdbcTemplate.update(sql, updatedProduct.getName(), updatedProduct.getDescription(), updatedProduct. getPrice(), updatedProduct.getImageName(), updatedProduct.getProductId());

            if (rowsAffected == 0) {
                throw new DaoException("Zero rows affected, expected at least one");
            } else {
                productUpdate = getProductById(updatedProduct.getProductId());
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return productUpdate;
    }

    @Override
    public int deleteProductById(int productId) {
        int rowsAffected = 0;
        String deleteFromProductSql = "DELETE FROM product " +
                "WHERE product_id = ?";
        String deleteFromLineItemSql = "DELETE FROM line_item " +
                "WHERE product_id = ?";

        try {
            jdbcTemplate.update(deleteFromLineItemSql, productId);

            rowsAffected = jdbcTemplate.update(deleteFromProductSql, productId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation");
        }
        return rowsAffected;
    }
    private Product mapRowToProduct(SqlRowSet results) {
        Product product = new Product();
        product.setProductId(results.getInt("product_id"));
        product.setName(results.getString("name"));
        product.setDescription(results.getString("description"));
        product.setPrice(results.getBigDecimal("price"));
        if (results.getString("image_name") != null) {
            product.setImageName(results.getString("image_name"));
        }
        return product;
    }
}
