package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Cart;
import com.techelevator.model.CartProducts;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCartDao implements CartDao{
    private final JdbcTemplate jdbcTemplate;
    public JdbcCartDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    private Cart mapCartToRow(SqlRowSet rs){
        Cart cart = new Cart();
        cart.setCartId(rs.getInt("cart_id"));
        //cart.setProductId(rs.getInt("product_id"));
        //cart.setQuantity(rs.getInt("quantity"));
        cart.setUserId(rs.getInt("user_id"));
        return cart;
    }
    private CartProducts mapCartProductsToRow(SqlRowSet rs) {
        CartProducts cartProducts = new CartProducts();
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setUserId(rs.getInt("user_id"));
        cartProducts.setProductId(rs.getInt("product_id"));
        cartProducts.setQuantity(rs.getInt("quantity"));
        return cartProducts;
    }

    @Override
    public List<Cart> getCartsWithUsers(){
        List<Cart> carts = new ArrayList<>();
        String sql = "SELECT * FROM cart ORDER BY cart_id;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()) {
            Cart cart = mapCartToRow(results);
            carts.add(cart);
        }
        return carts;
    }
    @Override
    public List<CartProducts> getCartsWithProducts(){
        List<CartProducts> cartProducts = new ArrayList<>();
        String sql = "SELECT cart_products.cart_id, user_id, product_id, quantity FROM cart_products " +
                "JOIN cart ON cart.cart_id = cart_products.cart_id " +
                "ORDER BY cart_products.cart_id;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()){
            CartProducts cartProduct = mapCartProductsToRow(results);
            cartProducts.add(cartProduct);
        }
        return cartProducts;
    }
    @Override
    public Cart getCartByCartId(int cartId){
        Cart cart = null;
        String sql = "SELECT * FROM cart WHERE cart_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId);

        if (results.next()) {
            cart = mapCartToRow(results);
        }
        return cart;
    }
    @Override
    public CartProducts getCartProductsByCartId(int cartId) {
        CartProducts cartProducts = null;
        String sql = "SELECT cart_products.cart_id, user_id, product_id, quantity " +
                "FROM cart_products " +
                "JOIN cart ON cart.cart_id = cart_products.cart_id " +
                "WHERE cart_products.cart_id = ? " +
                "ORDER BY cart_products.cart_id;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId);

        if (results.next()) {
            cartProducts = mapCartProductsToRow(results);
            /*cart = new Cart();
            cart.setCartId(results.getInt("cart_id"));
            cart.setUserId(results.getInt("user_id"));*/
        }
        return cartProducts;
    }

    @Override
    public Cart getCartByUserId(int userId) {
        Cart cart = null;
        String sql = "SELECT * FROM cart WHERE user_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);

        if (results.next()) {
            cart = mapCartToRow(results);
           /* cart = new Cart();
            cart.setCartId(results.getInt("cart_id"));
            cart.setUserId(results.getInt("user_id"));*/
        }
        return cart;
    }
    @Override
    public CartProducts updateCart(CartProducts cartToUpdate, int currentQuantity) {
        //CartProducts cartProducts = null;
        //if (cu > 0) {
            //String sqlForCurrentQuantity = "SELECT quantity FROM cart_products WHERE cart_id = ? AND product_id = ?;";
            //int currentQuantity = jdbcTemplate.queryForObject(sqlForCurrentQuantity, int.class, cartToUpdate.getCartId(), cartToUpdate.getProductId());

            int updatedQuantity = currentQuantity + cartToUpdate.getQuantity();

            String updateQuantitySql = "UPDATE cart_products SET quantity = ? WHERE cart_id = ? AND product_id = ?;";
            jdbcTemplate.update(updateQuantitySql, updatedQuantity, cartToUpdate.getCartId(), cartToUpdate.getProductId());

            return getCartProductsByCartId(cartToUpdate.getCartId());
        //}
        //return getCartProductsByCartId(cartToUpdate.getCartId());
    }

    /* This was NOT commented out before. REDO if Needed!!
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
    }*/
    @Override
    public Cart createCart(CartProducts cartProducts) {
        //Cart newCart = null;
        /* This was already commented OUT! Don't Redo!!
        String selectSql = "SELECT cart_id FROM cart WHERE user_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(selectSql, cart.getUserId());

        if (results.next()) {
            return getCartById(results.getInt("cart_id"));
        }*/
        String userIdSql = "SELECT user_id FROM cart " +
                "JOIN cart_products ON cart_products.cart_id = cart.cart_id " +
                "WHERE cart_products.cart_id = ?;";
        int userId = jdbcTemplate.queryForObject(userIdSql, int.class, cartProducts.getCartId());

        String sql = "INSERT INTO cart(user_id) VALUES(?) RETURNING cart_id;";
        /* This was NOT Commented out! REDO if wrong!!
        String sql = "INSERT INTO cart (user_id) " +
                "VALUES (?) " +
                "RETURNING cart_id";*/
        //try {
            int newCartId = jdbcTemplate.queryForObject(sql, int.class, userId);
            //Integer newCartId = jdbcTemplate.queryForObject(sql, int.class, cart.getUserId());

            //newCart = getCartByCartId(newCartId);
        //}
        //catch (CannotGetJdbcConnectionException e) {
        //    throw new DaoException("Unable to connect to server or database", e);
        //}
        return getCartByCartId(newCartId);
        //return newCart;
    }


    @Override
    public Boolean doesCartExist(CartProducts cartProducts){
        Boolean cartExists = false;
        String sql = "SELECT * FROM cart " +
                "JOIN cart_products ON cart_products.cart_id = cart.cart_id " +
                "WHERE cart_products.cart_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartProducts.getCartId());
        if(results.next()) {
            cartExists = true;
    //return cartExists;
        }
        return cartExists;
    }


    @Override
    public CartProducts addProductToCart(CartProducts cart) {
        Cart cartExists = getCartByUserId(cart.getUserId());
        /*String checkIfCartExistsSql = "SELECT * FROM cart " +
                "WHERE cart_id = ?;";
        SqlRowSet cartResults = jdbcTemplate.queryForRowSet(checkIfCartExistsSql, cart.getCartId());*/
        if (cartExists == null) {
            /*String userIdSql = "SELECT user_id From cart " +
                    "JOIN cart_products ON cart_products.cart_id = cart.cart_id " +
                    "WHERE cart_products.cart_id = ?;";
            int userId = jdbcTemplate.queryForObject(userIdSql, int.class, cart.getCartId());*//*
            createCart(userId);
            */
            String createCartSql = "INSERT INTO cart(user_id) VALUES(?) RETURNING cart_id;";
            int newCartId = jdbcTemplate.queryForObject(createCartSql, int.class, cart.getUserId());
            cart.setCartId(newCartId);
        } else {
            cart.setCartId(cartExists.getCartId());
        }
            /*
        }
        if (cartResults.next()){*/
            String checkForProductSql = "SELECT * FROM cart_products WHERE cart_id = ? AND product_id = ?;";
            SqlRowSet results = jdbcTemplate.queryForRowSet(checkForProductSql, cart.getCartId(), cart.getProductId());

            if (results.next()) {
                String sql = "SELECT quantity FROM cart_products WHERE cart_id = ? AND product_id = ?;";
                int currentQuantity = jdbcTemplate.queryForObject(sql, int.class, cart.getCartId(), cart.getProductId());
                return updateCart(cart, currentQuantity);
            }
        //}
        /*Cart cartForCreateCart = null;
        cartForCreateCart.setUserId(cart.ge);*/
        /*String userIdSql = "SELECT user_id From cart JOIN cart_product ON cart_product.cart_id = cart.cart_id WHERE cart_id = ?;";
        int userId = jdbcTemplate.queryForObject(userIdSql, int.class, cart.getCartId());
        createCart(userId);*/
        /** THIS IS WHERE I LEFT OFF!!!!!! createCart(/* HOW DO I GET A CART OBJECT TO PUT HERE???)*/

        /*String checkForProductSql = "SELECT * FROM cart_products WHERE cart_id = ? AND product_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(checkForProductSql, cart.getCartId(), cart.getProductId());

        if (results.next()) {
            String sql = "SELECT quantity FROM cart_products WHERE cart_id = ? AND product_id = ?;";
            int currentQuantity = jdbcTemplate.queryForObject(sql, int.class, cart.getCartId(), cart.getProductId());
            return updateCart(cart, currentQuantity);
        }*/

        String sql = "INSERT INTO cart_products(cart_id, product_id, quantity) VALUES(?, ?, ?)";
        jdbcTemplate.update(sql, cart.getCartId(), cart.getProductId(), cart.getQuantity());
        return getCartProductsByCartId(cart.getCartId());

    }

    @Override
    public Boolean removeProductFromCart(int cartId, int productId) {
        boolean removed = false;
        String cartProductsSql = "DELETE FROM cart_products " +
                "WHERE cart_id = ? " +
                "AND product_id = ? ";
        int rowsAffected = jdbcTemplate.update(cartProductsSql, cartId, productId);
        return rowsAffected > 0;
    }

    @Override
    public Boolean clearCart(int cartId) {
        String cartProductsSql = "DELETE FROM cart_products WHERE cart_id = ?;";
        String cartSql = "DELETE FROM cart WHERE cart_id = ?;";

        int cartProductsRowsAffected = jdbcTemplate.update(cartProductsSql, cartId);
        int cartRowsAffected = jdbcTemplate.update(cartSql, cartId);
        return (cartProductsRowsAffected > 0 && cartRowsAffected > 0);
    }

}
