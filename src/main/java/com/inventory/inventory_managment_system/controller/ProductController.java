package com.inventory.inventory_managment_system.controller;

import com.inventory.inventory_managment_system.model.Product;
import com.inventory.inventory_managment_system.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController

@CrossOrigin("*")

@RequestMapping("/products")

public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        service.deleteProduct(id);

        return "Product Deleted";
    }

    @PutMapping("/sale/{id}")
    public Product saleProduct(@PathVariable Long id) {
        return service.saleProduct(id);
    }

    @GetMapping("/receipt")
    public Map<String, Double> getReceipt() {
        return service.getReceipt();
    }
}