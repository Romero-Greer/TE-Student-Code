package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.CartProducts;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcCartProductsDao implements CartProductsDao {
    private final JdbcTemplate jdbcTemplate;
    public JdbcCartProductsDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<CartProducts> getCartProductsByUserId(int userId) {
        List<CartProducts> cartList = new ArrayList<>();
        String sql = "SELECT cartp.cart_id, cartp.product_id, pro.name, pro.price, cartp.quantity, (cartp.quantity * pro.price) AS subtotal " +
                "FROM cart " +
                "JOIN cart_products cartp ON cartp.cart_id = cart.cart_id " +
                "JOIN products pro ON pro.product_id = cartp.product_id " +
                "WHERE user_id = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);

            while (results.next()) {
                cartList.add(mapRowToCart(results));
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartList;
    }

    @Override
    public CartProducts addProductToCart(int cartId, int productId, int quantity) {
        CartProducts cartProducts = null;
        String sql = "INSERT INTO cart_products (cart_id, product_id, quantity) " +
                "VALUES (?, ?, ?)";
        try {
            jdbcTemplate.update(sql, cartId, productId, quantity);
            cartProducts = new CartProducts();
            cartProducts.setCartId(cartId);
            cartProducts.setProductId(productId);
            cartProducts.setQuantity(quantity);
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartProducts;
    }

    @Override
    public Boolean removeProductFromCart(int cartId, int productId) {
        boolean removed = false;
        String sql = "DELETE FROM cart_products " +
                "WHERE cart_id = ? " +
                "AND product_id = ? ";
        try {
            int rowsAffected = jdbcTemplate.update(sql, cartId, productId);
            if (rowsAffected > 0) {
                removed = true;
            }
        }
        catch (CannotGetJdbcConnectionException e){
            throw new DaoException("Unable to connect to server or database", e);
        }
        return removed;
    }

    @Override
    public Boolean clearCart(int cartId) {
        boolean cleared = false;
        String sql = "DELETE FROM cart_products " +
                "WHERE cart_id = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql, cartId);
            if (rowsAffected > 0) {
                cleared = true;
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cleared;
    }
    private CartProducts mapRowToCart(SqlRowSet rs) {
        CartProducts cartProducts = new CartProducts();
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setProductId(rs.getInt("product_id"));
        cartProducts.setQuantity(rs.getInt("quantity"));
        cartProducts.setName(rs.getString("name"));
        cartProducts.setPrice(rs.getBigDecimal("price"));
        cartProducts.setSubtotal(rs.getBigDecimal("subtotal"));
        return cartProducts;
    }
}
