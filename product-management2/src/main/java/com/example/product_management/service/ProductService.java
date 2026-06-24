package com.example.product_management.service;

import com.example.product_management.model.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Laptop", 15000000D));
        products.add(new Product(2L, "Mouse", 200000D));
        products.add(new Product(3L, "Keyboard", 500000D    ));
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
