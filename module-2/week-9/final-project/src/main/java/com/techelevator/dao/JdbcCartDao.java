package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Cart;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

@Component
public class JdbcCartDao implements CartDao{
    private final JdbcTemplate jdbcTemplate;
    public JdbcCartDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public Cart getCartByCartId(int cartId) {
        Cart cart = null;
        String sql = "SELECT * FROM cart WHERE cart_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId);

        if (results.next()) {
            cart = new Cart();
            cart.setCartId(results.getInt("cart_id"));
            cart.setUserId(results.getInt("user_id"));
        }
        return cart;
    }

    @Override
    public Cart getCartByUserId(int userId) {
        Cart cart = null;
        String sql = "SELECT * FROM cart WHERE user_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);

        if (results.next()) {
            cart = new Cart();
            cart.setCartId(results.getInt("cart_id"));
            cart.setUserId(results.getInt("user_id"));
        }
        return cart;
    }

    @Override
    public Boolean doesCartExist(Cart cart) {
        boolean exists = false;
        String sql = "SELECT cart_id FROM cart " +
                "WHERE user_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cart.getUserId());
            if (results.next()) {
                exists = true;
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return exists;
    }
    @Override
    public Cart createCart(Cart cart) {
        Cart newCart = null;
        /*String selectSql = "SELECT cart_id FROM cart WHERE user_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(selectSql, cart.getUserId());

        if (results.next()) {
            return getCartById(results.getInt("cart_id"));
        }*/
        String sql = "INSERT INTO cart (user_id) " +
                "VALUES (?) " +
                "RETURNING cart_id";
        try {
            Integer newCartId = jdbcTemplate.queryForObject(sql, int.class, cart.getUserId());

            newCart = getCartByCartId(newCartId);
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return newCart;
    }
}
