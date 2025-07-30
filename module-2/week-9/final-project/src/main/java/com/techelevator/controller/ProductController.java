package com.techelevator.controller;

import com.techelevator.dao.JdbcProductDao;
import com.techelevator.dao.ProductDao;
import com.techelevator.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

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
    @RequestMapping(path = "/products/name/{productName}", method = RequestMethod.GET)
    public Product getByName(@PathVariable String productName) {
        Product product = productDao.getProductByName(productName);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }

    @PreAuthorize("permitAll")
    @RequestMapping(path = "/products/sku/{productSku}", method = RequestMethod.GET)
    public Product getBySku(@PathVariable String productSku) {
        Product product = productDao.getProductBySku(productSku);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }

    @PreAuthorize("permitAll")
    @RequestMapping(path = "/products/id/{productId}", method = RequestMethod.GET)
    public Product getByProductId(@PathVariable int productId) {
        Product product = productDao.getProductByProductId(productId);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return product;
        }
    }
}
