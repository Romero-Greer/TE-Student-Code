package com.techelevator.controller;

import com.techelevator.dao.CartProductsDao;
import com.techelevator.model.CartProducts;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@PreAuthorize("isAuthenticated()")
public class CartProductsController {
    private CartProductsDao cartProductsDao;
    public CartProductsController(CartProductsDao cartProductsDao) {
        this.cartProductsDao = cartProductsDao;
    }
    @PreAuthorize("permitAll")
    @RequestMapping(path = "/cartProducts/user/{userId}", method = RequestMethod.GET)
    public List<CartProducts> get(@PathVariable int userId) {
        return cartProductsDao.getCartProductsByUserId(userId);
    }
}
