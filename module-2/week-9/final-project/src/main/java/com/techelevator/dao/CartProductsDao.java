package com.techelevator.dao;

import com.techelevator.model.CartProducts;

import java.util.List;

public interface CartProductsDao {
    List<CartProducts> getCartProductsByUserId(int userId);
    CartProducts addProductToCart(int cartId, int productId, int quantity);
    Boolean removeProductFromCart(int cartId, int productId);
    Boolean clearCart(int cartId);
}
