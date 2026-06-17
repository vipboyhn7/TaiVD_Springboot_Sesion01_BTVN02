package com.example.demo.vidu;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product("P001", "Trái đất", 2000000D));
        products.add(new Product("P002", "Mựat trăng", 1500000D));
        products.add(new Product("P003", "Mặt trời", 2500000D));
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
