package com.techelevator.model;

import java.math.BigDecimal;

public class CartProducts {
    //private int cartProductId;
    //private int userId;
    private int cartId;
    private int userId;
    private int productId;
    private int quantity;
    private String name;
    private BigDecimal price;
    private String imageName;
    private String username;
    //private BigDecimal subtotal;
    public CartProducts() {}
    public CartProducts(int cartId, int userId, int productId, int quantity, String name, BigDecimal price, String imageName, String username) {
        this.cartId = cartId;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.imageName = imageName;
        this.username = username;
    }
    /*public CartProducts(int cartProductId, int userId, int cartId, int productId, int quantity, String name, BigDecimal price, BigDecimal subtotal){
        this.cartProductId = cartProductId;
        this.userId = userId;
        this.cartId = cartId;
        //this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.subtotal = subtotal;
    }*/

   /* public int getCartProductId() {
        return cartProductId;
    }

    public void setCartProductId(int cartProductId) {
        this.cartProductId = cartProductId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }*/

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    /*
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "Cart:" +
                " cartId = " + cartId +
                " productId = " + productId +
                " quantity = " + quantity +
                " name = " + name +
                " price = " + price +
                " subtotal = " + subtotal;
    }*/
}
