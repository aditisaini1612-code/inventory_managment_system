package com.inventory.inventory_managment_system.service;

import com.inventory.inventory_managment_system.model.Product;
import com.inventory.inventory_managment_system.model.Sales;
import com.inventory.inventory_managment_system.repository.ProductRepository;
import com.inventory.inventory_managment_system.repository.SalesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    @Autowired
    private SalesRepository salesRepository;

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public Product saleProduct(Long id) {

        Product product = repository.findById(id).orElse(null);

        if (product != null && product.getQuantity() > 0) {

            product.setQuantity(product.getQuantity() - 1);

            repository.save(product);

            Sales sales = new Sales();

            sales.setProductName(product.getName());

            sales.setPurchasePrice(product.getPurchasePrice());

            sales.setSellingPrice(product.getSellingPrice());

            double profit =
                    product.getSellingPrice()
                            - product.getPurchasePrice();

            if (profit >= 0) {
                sales.setProfit(profit);
                sales.setLoss(0);
            } else {
                sales.setProfit(0);
                sales.setLoss(Math.abs(profit));
            }

            double gstAmount =
                    product.getSellingPrice()
                            * product.getGst() / 100;

            sales.setGstAmount(gstAmount);

            sales.setSaleDate(LocalDate.now());

            salesRepository.save(sales);
        }

        return product;
    }

    public Map<String, Double> getReceipt() {

        List<Sales> sales = salesRepository.findAll();

        double totalSales = 0;
        double totalProfit = 0;
        double totalLoss = 0;
        double totalGST = 0;

        LocalDate today = LocalDate.now();

        for (Sales s : sales) {

            if (s.getSaleDate().equals(today)) {

                totalSales += s.getSellingPrice();

                totalProfit += s.getProfit();

                totalLoss += s.getLoss();

                totalGST += s.getGstAmount();
            }
        }

        Map<String, Double> receipt = new HashMap<>();

        receipt.put("totalSales", totalSales);

        receipt.put("totalProfit", totalProfit);

        receipt.put("totalLoss", totalLoss);

        receipt.put("totalGST", totalGST);

        return receipt;
    }
}