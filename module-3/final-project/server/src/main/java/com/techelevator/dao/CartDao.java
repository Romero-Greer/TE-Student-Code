package com.techelevator.dao;

import com.techelevator.model.Cart;
import com.techelevator.model.CartProducts;

import java.util.List;

public interface CartDao {
    List<Cart> getCartsWithUsers();
    List<CartProducts> getCartsWithProducts();
    CartProducts getCartProductsByCartId(int cartId);
    Cart getCartByCartId(int cartId);
    List<CartProducts> getCartDetails(int cartId);
    Cart getCartByUserId(int userId);
    CartProducts updateCart(CartProducts cartToUpdate, int newQuantity);
    CartProducts addProductToCart(CartProducts cart);
    //Cart getCartByUserId(int userId);
    public Boolean doesCartExist(CartProducts cartProducts);
    Cart createCart(CartProducts cartProducts);
    public List<CartProducts> removeProductFromCart(int cartId, int productId);
    public List<CartProducts> clearCart(int cartId);
}