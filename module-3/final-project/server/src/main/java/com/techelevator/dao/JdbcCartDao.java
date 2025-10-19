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
        cart.setUserId(rs.getInt("user_id"));
        return cart;
    }
    private CartProducts mapCartProductsToRow(SqlRowSet rs) {
        CartProducts cartProducts = new CartProducts();
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setUserId(rs.getInt("user_id"));
        cartProducts.setProductId(rs.getInt("product_id"));
        //cartProducts.setName(rs.getString("name"));
        cartProducts.setQuantity(rs.getInt("quantity"));
        return cartProducts;
    }
    private CartProducts mapListOfCartsToRow(SqlRowSet rs) {
        CartProducts cartProducts = new CartProducts();
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setUserId(rs.getInt("user_id"));
        cartProducts.setUsername(rs.getString("username"));
        cartProducts.setProductId(rs.getInt("product_id"));
        cartProducts.setName(rs.getString("name"));
        cartProducts.setQuantity(rs.getInt("quantity"));
        return cartProducts;
    }
    private CartProducts mapCartDetailsToRow(SqlRowSet rs) {
        CartProducts cartProducts = new CartProducts();
        cartProducts.setCartId(rs.getInt("cart_id"));
        cartProducts.setProductId(rs.getInt("product_id"));
        cartProducts.setName(rs.getString("name"));
        cartProducts.setImageName(rs.getString("image_name"));
        cartProducts.setPrice(rs.getBigDecimal("price"));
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
        String sql = "SELECT cart_products.cart_id, cart.user_id, username, cart_products.product_id, products.name, quantity " +
                "FROM cart_products " +
                "JOIN cart ON cart.cart_id = cart_products.cart_id " +
                "JOIN products ON products.product_id = cart_products.product_id " +
                "JOIN users ON users.user_id = cart.user_id " +
                "ORDER BY cart_products.cart_id ASC, cart_products.product_id ASC;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()){
            CartProducts cartProduct = mapListOfCartsToRow(results);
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
        }
        return cartProducts;
    }

    @Override
    public List <CartProducts> getCartDetails(int cartId) {
        List <CartProducts> cartProducts = new ArrayList<>();
        String sql = "SELECT cart_products.cart_id, products.product_id, products.name, products.image_name, products.price, cart_products.quantity " +
                "FROM cart_products " +
                "JOIN products ON products.product_id = cart_products.product_id " +
                "WHERE cart_products.cart_id = ? " +
                "ORDER BY cart_products.product_id;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, cartId);

        while (results.next()) {
           CartProducts cartProduct = mapCartDetailsToRow(results);
           cartProducts.add(cartProduct);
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
        }
        return cart;
    }
    @Override
    public CartProducts updateCart(CartProducts cartToUpdate, int currentQuantity) {

        int updatedQuantity = currentQuantity + cartToUpdate.getQuantity();

        String updateQuantitySql = "UPDATE cart_products SET quantity = ? WHERE cart_id = ? AND product_id = ?;";
        jdbcTemplate.update(updateQuantitySql, updatedQuantity, cartToUpdate.getCartId(), cartToUpdate.getProductId());

        return getCartProductsByCartId(cartToUpdate.getCartId());

    }

    @Override
    public Cart createCart(CartProducts cartProducts) {

        String userIdSql = "SELECT user_id FROM cart " +
                "JOIN cart_products ON cart_products.cart_id = cart.cart_id " +
                "WHERE cart_products.cart_id = ?;";
        int userId = jdbcTemplate.queryForObject(userIdSql, int.class, cartProducts.getCartId());

        String sql = "INSERT INTO cart(user_id) VALUES(?) RETURNING cart_id;";

        int newCartId = jdbcTemplate.queryForObject(sql, int.class, userId);

        return getCartByCartId(newCartId);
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
        }
        return cartExists;
    }


    @Override
    public CartProducts addProductToCart(CartProducts cart) {
        Cart cartExists = getCartByUserId(cart.getUserId());

        if (cartExists == null) {
            String createCartSql = "INSERT INTO cart(user_id) VALUES(?) RETURNING cart_id;";
            int newCartId = jdbcTemplate.queryForObject(createCartSql, int.class, cart.getUserId());
            cart.setCartId(newCartId);
        } else {
            cart.setCartId(cartExists.getCartId());
        }
        String checkForProductSql = "SELECT * FROM cart_products WHERE cart_id = ? AND product_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(checkForProductSql, cart.getCartId(), cart.getProductId());

        if (results.next()) {
            String sql = "SELECT quantity FROM cart_products WHERE cart_id = ? AND product_id = ?;";
            int currentQuantity = jdbcTemplate.queryForObject(sql, int.class, cart.getCartId(), cart.getProductId());
            return updateCart(cart, currentQuantity);
        }

        String sql = "INSERT INTO cart_products(cart_id, product_id, quantity) VALUES(?, ?, ?)";
        jdbcTemplate.update(sql, cart.getCartId(), cart.getProductId(), cart.getQuantity());
        return getCartProductsByCartId(cart.getCartId());

    }

    @Override
    public List<CartProducts> removeProductFromCart(int cartId, int productId) {
        //boolean removed = false;
        if (cartId <= 0 || productId <= 0) {
            throw new IllegalArgumentException("Invalid cartId or productId");
        }
        String cartProductsSql = "DELETE FROM cart_products " +
                "WHERE cart_id = ? " +
                "AND product_id = ? ";
        int rowsAffected = jdbcTemplate.update(cartProductsSql, cartId, productId);
        if (rowsAffected > 0) {

        }
        //return rowsAffected > 0;
        return getCartDetails(cartId);
    }

    @Override
    public List<CartProducts> clearCart(int cartId) {
        String cartProductsSql = "DELETE FROM cart_products WHERE cart_id = ?;";
        //String cartSql = "DELETE FROM cart WHERE cart_id = ?;";

        int cartProductsRowsAffected = jdbcTemplate.update(cartProductsSql, cartId);
        //int cartRowsAffected = jdbcTemplate.update(cartSql, cartId);
        //return (cartProductsRowsAffected > 0 && cartRowsAffected > 0);
        return getCartDetails(cartId);
    }

}
