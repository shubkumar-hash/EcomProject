package com.example.EcomProject.service;

import com.example.EcomProject.model.Product;
import com.example.EcomProject.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productrepo;
    public List<Product> getAllProducts() {
        return productrepo.findAll();
    }

    public Product getProductById(Integer id) {
        return productrepo.findById(id).orElse(null);
    }

    public Product addProduct(Product product) {
        return productrepo.save(product);
    }

    public Product updateProduct(Product product) {
        return productrepo.save(product);
    }

    public void deleteProduct(Integer id) {
        productrepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return productrepo.searchProducts(keyword);
    }
}
