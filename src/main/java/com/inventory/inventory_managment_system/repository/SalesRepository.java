package com.inventory.inventory_managment_system.repository;

import com.inventory.inventory_managment_system.model.Sales;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesRepository
        extends JpaRepository<Sales, Long> {
}

