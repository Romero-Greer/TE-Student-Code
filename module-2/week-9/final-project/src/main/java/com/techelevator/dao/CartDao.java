package com.techelevator.dao;

import com.techelevator.model.Cart;

public interface CartDao {
    Cart getCartByCartId(int cartId);
    Cart getCartByUserId(int userId);
    public Boolean doesCartExist(Cart cart);
    Cart createCart(Cart cart);
}
