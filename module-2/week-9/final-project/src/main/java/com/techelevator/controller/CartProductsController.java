package com.techelevator.controller;

import com.techelevator.dao.CartDao;
import com.techelevator.dao.CartProductsDao;
import com.techelevator.model.Cart;
import com.techelevator.model.CartProducts;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart-products")
@PreAuthorize("isAuthenticated()")
public class CartProductsController {
    private CartProductsDao cartProductsDao;
    private CartDao cartDao;
    public CartProductsController(CartProductsDao cartProductsDao, CartDao cartDao) {
        this.cartProductsDao = cartProductsDao;
        this.cartDao = cartDao;
    }
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/user/{userId}", method = RequestMethod.GET)
    public List<CartProducts> get(@PathVariable int userId) {
        return cartProductsDao.getCartProductsByUserId(userId);
    }
    /*@PreAuthorize("permitAll")
    @RequestMapping(path = "", method = RequestMethod.POST)
    public CartProducts add(@RequestBody CartProducts cartProduct) {
        Cart cart = cartDao.getCartById(cartProduct.getCartId());

        if (cart == null) {
            Cart newCart = new Cart();
            newCart.setUserId(cartProduct.getUserId());
            cart = cartDao.createCart(newCart);
            cartProduct.setCartId(cart.getCartId());
        }
        return cartProductsDao.addProductToCart(cartProduct);
    }*/
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "", method = RequestMethod.POST)
    public CartProducts add(@RequestBody CartProducts cartProduct){
        Cart cart = new Cart();
        cart.setUserId(cartProduct.getUserId());

        if (!cartDao.doesCartExist(cart)) {
            Cart createdCart = cartDao.createCart(cart);
            cartProduct.setCartId(createdCart.getCartId());
        } else {
            Cart existingCart = cartDao.getCartByUserId(cartProduct.getUserId());
            cartProduct.setCartId(existingCart.getCartId());
        }
        if (cartProductsDao.isProductInCart(cartProduct)) {
            return cartProductsDao.updateQuantity(cartProduct, cartProduct.getQuantity());
        } else {
            return cartProductsDao.addProductToCart(cartProduct);
        }
    }
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/{cartId}/delete-product/{productId}", method = RequestMethod.DELETE)
    public Boolean delete(@PathVariable int cartId, @PathVariable int productId) {
        return cartProductsDao.removeProductFromCart(cartId, productId);
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/clear/{cartId}", method = RequestMethod.DELETE)
    public Boolean clear(@PathVariable int cartId) {
        return cartProductsDao.clearCart(cartId);
    }
}
