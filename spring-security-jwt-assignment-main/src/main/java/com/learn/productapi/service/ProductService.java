package com.learn.productapi.service;
import java.util.List;

import com.learn.productapi.entity.Product;
public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Integer id);
    Product addProduct(Product product);
    Product updateProduct(Integer id, Product product);
    void deleteProduct(Integer id);
}
