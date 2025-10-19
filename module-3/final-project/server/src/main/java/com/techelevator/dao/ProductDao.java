package com.techelevator.dao;

import com.techelevator.model.Product;

import java.util.List;

public interface ProductDao {
    List<Product> getProducts();
    Product getProductByName(String productName);
    Product getProductBySku(String productSku);
    Product getProductByProductId(int productId);
    Product addProduct(Product product);
    Product updateProduct(Product productToUpdate);
    List<Product> deleteProduct(int productId);
}
