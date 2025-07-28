package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Cart;
import com.techelevator.model.User;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import java.util.ArrayList;
import java.util.List;

public class JdbcCartDao implements CartDao{
    private final JdbcTemplate jdbcTemplate;
    public JdbcCartDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Cart> getCartItems(int cartId) {
        List<Cart> cartList = new ArrayList<>();
        String sql = "SELECT * FROM shopping_cart WHERE cart_id = ? ORDER BY quantity";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId);

            if (results.next()) {
                //cartList = mapRowToCart(results);
            }
            /*while (results.next()) {
                Cart cart = mapRowToCart(results);
                cartList.add(cart);
            }*/
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartList;
    }

    @Override
    public Cart addItemToCart(int productId) {
        Cart cart = null;
        String sql = "SELECT * FROM ";
        return null;
    }

    @Override
    public Cart removeItemFromCart(int productId) {
        return null;
    }

    @Override
    public Cart clearCart(int cartId) {
        return null;
    }
    private Cart mapRowToCart(SqlRowSet rs) {
        Cart cart = new Cart();
        cart.setCartId(rs.getInt("cart_id"));
        cart.setUserId(rs.getInt("user_id"));
        cart.setProductId(rs.getInt("product_id"));
        cart.setQuantity(rs.getInt("quantity"));
        return cart;
    }
}
