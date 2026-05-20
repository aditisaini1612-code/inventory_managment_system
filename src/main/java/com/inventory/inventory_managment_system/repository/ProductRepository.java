package com.inventory.inventory_managment_system.repository;

import com.inventory.inventory_managment_system.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}

