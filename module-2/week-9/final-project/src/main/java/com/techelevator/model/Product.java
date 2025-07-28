package com.techelevator.model;

public class Product {
    private int productId;
    private String productSku;
    private String name;
    private String description;
    private String imageName;
    public Product() {}
    public Product(int productId, String productSku, String name, String description, String imageName){
        this.productId = productId;
        this.productSku = productSku;
        this.name = name;
        this.description = description;
        this.imageName = imageName;
    }
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductSku() {
        return productSku;
    }

    public void setProductSku(String productSku) {
        this.productSku = productSku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }
    @Override
    public String toString() {
        return "Product{" +
                "productId = " + productId +
                ", productSku = " + productSku +
                ", name = " + name +
                ", description = " + description +
                ", imageName = " + imageName +
                "}";
    }
}
