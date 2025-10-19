package com.techelevator.controller;

import com.techelevator.dao.JdbcProductDao;
import com.techelevator.dao.ProductDao;
import com.techelevator.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin
@RestController
@PreAuthorize("isAuthenticated()")
public class ProductController {
    private ProductDao productDao;

    public ProductController(ProductDao productDao) {
        this.productDao = productDao;
    }
    @PreAuthorize("permitAll")
    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> list() {
        return productDao.getProducts();
    }

    @PreAuthorize("permitAll")
    @RequestMapping(path = "/product/name/{productName}", method = RequestMethod.GET)
    public Product getByName(@PathVariable String productName) {
        Product product = productDao.getProductByName(productName);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }

    @PreAuthorize("permitAll")
    @RequestMapping(path = "/product/sku/{productSku}", method = RequestMethod.GET)
    public Product getBySku(@PathVariable String productSku) {
        Product product = productDao.getProductBySku(productSku);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }

    @PreAuthorize("permitAll")
    @RequestMapping(path = "/product/id/{productId}", method = RequestMethod.GET)
    public Product getByProductId(@PathVariable int productId) {
        Product product = productDao.getProductByProductId(productId);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @RequestMapping(path = "/add-product", method = RequestMethod.POST)
    public Product addProduct(@RequestBody Product product) {
        return productDao.addProduct(product);
    }
    @PreAuthorize("hasAnyRole('ADMIN')")
    @RequestMapping(path = "/update-product", method = RequestMethod.PUT)
    public Product updateProduct(@RequestBody Product product){
        return productDao.updateProduct(product);
    }
    @PreAuthorize("hasAnyRole('ADMIN')")
    @RequestMapping(path = "/delete-product/{productId}", method = RequestMethod.DELETE)
    public List<Product> deleteProduct(@PathVariable int productId){
        return productDao.deleteProduct(productId);
    }
}
