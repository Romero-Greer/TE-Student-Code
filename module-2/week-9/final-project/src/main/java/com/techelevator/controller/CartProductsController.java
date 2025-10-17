package com.techelevator.controller;

import com.techelevator.dao.CartDao;
//import com.techelevator.dao.CartProductsDao;
import com.techelevator.model.Cart;
import com.techelevator.model.CartProducts;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart-products")
@PreAuthorize("isAuthenticated()")
public class CartProductsController {
    //private CartProductsDao cartProductsDao;
    private CartDao cartDao;
    public CartProductsController(/*CartProductsDao cartProductsDao, */CartDao cartDao) {
        //this.cartProductsDao = cartProductsDao;
        this.cartDao = cartDao;
    }
    @PreAuthorize("permitAll")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/carts-users", method = RequestMethod.GET)
    public List<Cart> getCartsWithUsers() {
        //return cartProductsDao.getCartProductsByUserId(userId);
        return cartDao.getCartsWithUsers();
    }
    @PreAuthorize("permitAll")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/carts-products", method = RequestMethod.GET)
    public List<CartProducts> getCartsWithProducts() {
        //return cartProductsDao.getCartProductsByUserId(userId);
        return cartDao.getCartsWithProducts();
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
    @PreAuthorize("permitAll")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/cart-products/{cartId}", method = RequestMethod.GET)
    public CartProducts getCartProductsByCartId(@PathVariable int cartId) {
        return cartDao.getCartProductsByCartId(cartId);
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/cart-user/{userId}", method = RequestMethod.GET)
    public Cart getCartByUserId(@PathVariable int userId) {
        return cartDao.getCartByUserId(userId);
    }
    @PreAuthorize("permitAll")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/add-products", method = RequestMethod.POST)
    public CartProducts add(@RequestBody CartProducts cartProduct){
        /*Cart existingCart = cartDao.getCartByUserId(cartProduct.g)
        Boolean cartExists = cartDao.doesCartExist(cartProduct);
        if (!cartExists) {
            cartDao.createCart(cartProduct);
        }*/

        //cartDao.doesCartExist()
        return cartDao.addProductToCart(cartProduct);
        /*Cart cart = new Cart();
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
        }*/
    }
    @PreAuthorize("permitAll")
    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    //@RequestMapping(path = "/{cartId}/delete-product/{productId}", method = RequestMethod.DELETE)
    @RequestMapping(path = "/delete-cartProduct/{cartId}/{productId}", method = RequestMethod.DELETE)
    public Boolean deleteProductFromCart(@PathVariable int cartId, @PathVariable int productId) {
        return cartDao.removeProductFromCart(cartId, productId);
    }
    @PreAuthorize("permitAll")

    //@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @RequestMapping(path = "/clear-cart/{cartId}", method = RequestMethod.DELETE)
    public Boolean clearCart(@PathVariable int cartId) {
        return cartDao.clearCart(cartId);
    }
}
