//package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Cart;
import com.techelevator.model.CartProducts;
import org.apache.commons.lang3.IntegerRange;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
/*@Component
public class JdbcCartProductsDao implements CartProductsDao {
    private final JdbcTemplate jdbcTemplate;
    public JdbcCartProductsDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<CartProducts> getCartProductsByUserId(int userId) {
        List<CartProducts> cartList = new ArrayList<>();
        String sql = "SELECT cartp.cart_products_id, cart.user_id, cartp.cart_id, cartp.product_id, pro.name, pro.price, cartp.quantity, (cartp.quantity * pro.price) AS subtotal " +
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
    public Boolean isProductInCart(CartProducts cp) {
        boolean exists = false;
        String sql = "SELECT * FROM cart_products " +
                "WHERE cart_id = ? " +
                "AND product_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cp.getCartId(), cp.getProductId());

            if (results.next()) {
                exists = true;
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return exists;
    }
    *//*@Override
    public CartProducts checkCartForProduct(int cartId, int productId) {
        String sql = "SELECT * FROM cart_products WHERE cart_id = ? AND product_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId, productId);
        if (results.next()) {
            CartProducts cp = new CartProducts();
            cp.setCartProductId(results.getInt("cart_products_id"));
            cp.setCartId(results.getInt("cart_id"));
            cp.setProductId(results.getInt("product_id"));
            cp.setQuantity(results.getInt("quantity"));

            String userSql = "SELECT user_id FROM cart WHERE cart_id = ?";
            Integer userId = jdbcTemplate.queryForObject(userSql, Integer.class, cp.getCartId());
            cp.setUserId(userId);
            return cp;
        }
        return null;
    }*//*
   *//* @Override
    public void updateCartProductQuantity(int newQuantity, int cartProductId) {
        String sql = "UPDATE cart_products SET quantity = ? WHERE cart_products_id = ?";
        jdbcTemplate.update(sql, newQuantity, cartProductId);
    }*//*
    @Override
    public CartProducts updateQuantity(CartProducts cp, int newQuantity) {
        CartProducts updateCartProduct = new CartProducts();
        //Quantity must be a positive number
        if (newQuantity < 1) {
            throw new DaoException("Quantity must be positive");
        }
        String secretSql = "SELECT quantity FROM cart_products " +
                "WHERE cart_id = ? " +
                "AND product_id = ?";
        try {
            Integer currentQuantity = jdbcTemplate.queryForObject(secretSql, Integer.class, cp.getCartId(), cp.getProductId());

            int updatedQuantity = currentQuantity + newQuantity;

            String updateSql = "UPDATE cart_products SET quantity = ? " +
                    "WHERE cart_id = ? " +
                    "AND product_id = ?";
            jdbcTemplate.update(updateSql, updatedQuantity, cp.getCartId(), cp.getProductId());

            String sql = "SELECT cp.cart_products_id, cart.user_id, cp.cart_id, cp.product_id, cp.quantity, p.name, p.price, (cp.quantity * p.price) AS subtotal " +
                    "FROM cart_products cp " +
                    "JOIN products p ON cp.product_id = p.product_id " +
                    "JOIN cart ON cart.cart_id = cp.cart_id " +
                    "WHERE cp.cart_id = ? AND cp.product_id = ?";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, cp.getCartId(), cp.getProductId());

            if (rs.next()){
                updateCartProduct = mapRowToCart(rs);
            }
            *//*updateCartProduct.setCartProductId(cp.getCartProductId());
            updateCartProduct.setUserId(cp.getUserId());
            updateCartProduct.setCartId(cp.getCartId());
            updateCartProduct.setProductId(cp.getProductId());
            updateCartProduct.setName(cp.getName());
            updateCartProduct.setPrice(cp.getPrice());
            updateCartProduct.setQuantity(updatedQuantity);
            updateCartProduct.setSubtotal(cp.getSubtotal());*//*
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return updateCartProduct;
    }
    *//*public CartProducts addProductToCart1(CartProducts cartProducts){
        CartProducts cartProduct = null;
        Cart cart = null;
        if
    }*//*
    *//*@Override
    public CartProducts addProductToCart(CartProducts cartProduct) {
        CartProducts cartProducts = checkCartForProduct(cartProduct.getCartId(), cartProduct.getProductId());

        if (cartProducts != null) {
            int updatedQuantity = cartProducts.getQuantity() + cartProduct.getQuantity();
            updateCartProductQuantity(cartProducts.getCartProductId(), updatedQuantity);

            cartProducts.setQuantity(updatedQuantity);
            return cartProducts;
        } else {
            String sql = "INSERT INTO cart_products (cart_id, product_id, quantity) " +
                    "VALUES (?, ?, ?)";
            try {
                jdbcTemplate.update(sql, cartProduct.getCartId(), cartProduct.getProductId(), cartProduct.getQuantity());
            cartProducts = new CartProducts();
            cartProducts.setCartId(cartProduct.getCartId());
            cartProducts.setProductId(cartProduct.getProductId());
            cartProducts.setQuantity(cartProduct.getQuantity());
            cartProducts.setUserId(cartProduct.getUserId());
            } catch (CannotGetJdbcConnectionException e) {
                throw new DaoException("Unable to connect to server or database", e);
            }
        }
        return cartProducts;
    }*//*
    @Override
    public CartProducts addProductToCart(CartProducts cartProduct) {
        CartProducts cartProducts = null;

        String sql = "INSERT INTO cart_products (cart_id, product_id, quantity) " +
                "VALUES (?, ?, ?)";
        try {
            jdbcTemplate.update(sql, cartProduct.getCartId(), cartProduct.getProductId(), cartProduct.getQuantity());
            String selectSql = "SELECT cp.cart_products_id, cart.user_id, cp.cart_id, cp.product_id, cp.quantity, p.name, p.price, (cp.quantity * p.price) AS subtotal " +
                    "FROM cart_products cp " +
                    "JOIN products p ON cp.product_id = p.product_id " +
                    "JOIN cart ON cart.cart_id = cp.cart_id " +
                    "WHERE cp.cart_id = ? AND cp.product_id = ?";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(selectSql, cartProduct.getCartId(), cartProduct.getProductId());
            if (rs.next()) {
                cartProducts = mapRowToCart(rs);
            }
            *//*cartProducts = new CartProducts();
            cartProducts.setCartProductId(cartProduct.getCartProductId());
            cartProducts.setCartId(cartProduct.getCartId());
            cartProducts.setProductId(cartProduct.getProductId());
            cartProducts.setQuantity(cartProduct.getQuantity());
            cartProducts.setUserId(cartProduct.getUserId());
            cartProducts.setName(cartProduct.getName());
            cartProducts.setPrice(cartProduct.getPrice());
            cartProducts.setSubtotal(cartProduct.getSubtotal());*//*
        } catch (CannotGetJdbcConnectionException e) {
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
        cartProducts.setCartProductId(rs.getInt("cart_products_id"));
        cartProducts.setUserId(rs.getInt("user_id"));
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setProductId(rs.getInt("product_id"));
        cartProducts.setQuantity(rs.getInt("quantity"));
        cartProducts.setName(rs.getString("name"));
        cartProducts.setPrice(rs.getBigDecimal("price"));
        cartProducts.setSubtotal(rs.getBigDecimal("subtotal"));
        return cartProducts;
    }
}*/
