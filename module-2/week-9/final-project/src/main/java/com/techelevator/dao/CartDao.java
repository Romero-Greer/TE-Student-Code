package com.techelevator.dao;

import com.techelevator.model.Cart;
import com.techelevator.model.Product;

import java.util.List;

public interface CartDao {
    List<Cart> getCartItems(int cartId);
    Cart addItemToCart(int productId);
    Cart removeItemFromCart(int productId);
    Cart clearCart(int cartId);
}
