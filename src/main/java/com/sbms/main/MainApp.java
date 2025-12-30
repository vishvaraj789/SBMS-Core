package com.sbms.main;

import com.sbms.model.User;
import com.sbms.model.Customer;
import com.sbms.model.Product;
import com.sbms.util.IdGenerator;

public class MainApp {
    public static void main(String[] args) {

        User admin = new User(
                IdGenerator.getNextUserId(),
                "admin",
                "admin123",
                "ADMIN"
        );

        Customer customer = new Customer(
                IdGenerator.getNextCustomerId(),
                "Rahul",
                "9876543210",
                "rahul@mail.com"
        );

        Product product = new Product(
                IdGenerator.getNextProductId(),
                "Laptop",
                55000.0,
                10
        );

        System.out.println("User: " + admin.getUsername());
        System.out.println("Customer: " + customer.getName());
        System.out.println("Product: " + product.getName());
    }
}
