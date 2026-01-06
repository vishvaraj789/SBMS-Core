package com.sbms.main;

import com.sbms.model.Product;
import com.sbms.model.User;
import com.sbms.service.ProductService;
import com.sbms.service.UserService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService productService = new ProductService();
        UserService userService = new UserService();

        String loggedInRole = null;
        int choice;

        do {
            System.out.println("\n=== SBMS MENU ===");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    String username = sc.next();

                    System.out.print("Password: ");
                    String password = sc.next();

                    User user = userService.login(username, password);

                    if (user != null) {
                        loggedInRole = user.getRole();
                        System.out.println("Welcome " + loggedInRole);
                    } else {
                        System.out.println("Invalid credentials");
                    }
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            /* ================= ADMIN MENU ================= */
            if ("ADMIN".equals(loggedInRole)) {

                int adminChoice;
                do {
                    System.out.println("\n--- ADMIN MENU ---");
                    System.out.println("1. Add Product");
                    System.out.println("2. View Products");
                    System.out.println("3. Update Product");
                    System.out.println("4. Delete Product");
                    System.out.println("0. Logout");
                    System.out.print("Choice: ");

                    adminChoice = sc.nextInt();

                    switch (adminChoice) {

                        case 1:
                            System.out.print("Product name: ");
                            String name = sc.next();

                            System.out.print("Price: ");
                            double price = sc.nextDouble();

                            System.out.print("Stock: ");
                            int stock = sc.nextInt();

                            Product product = new Product(
                                    0,      // DB will generate ID
                                    name,
                                    price,
                                    stock
                            );

                            productService.addProduct(product);
                            break;

                        case 2:
                            if (productService.isEmpty()) {
                                System.out.println("No products available");
                            } else {
                                System.out.println("\n--- PRODUCT LIST ---");
                                for (Product p : productService.getAllProducts()) {
                                    System.out.println(
                                            "ID: " + p.getId() +
                                            ", Name: " + p.getName() +
                                            ", Price: " + p.getPrice() +
                                            ", Stock: " + p.getStock()
                                    );
                                }
                            }
                            break;

                        case 3:
                            System.out.print("Enter Product ID: ");
                            int updateId = sc.nextInt();

                            System.out.print("New Price: ");
                            double newPrice = sc.nextDouble();

                            System.out.print("New Stock: ");
                            int newStock = sc.nextInt();

                            boolean updated =
                                    productService.updateProduct(updateId, newPrice, newStock);

                            if (updated) {
                                System.out.println("Product updated successfully");
                            } else {
                                System.out.println("Product not found");
                            }
                            break;

                        case 4:
                            System.out.print("Enter Product ID to delete: ");
                            int deleteId = sc.nextInt();

                            boolean deleted =
                                    productService.deleteProduct(deleteId);

                            if (deleted) {
                                System.out.println("Product deleted successfully");
                            } else {
                                System.out.println("Product not found");
                            }
                            break;

                        case 0:
                            loggedInRole = null;
                            System.out.println("Logged out");
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                } while (adminChoice != 0);
            }

            /* ================= STAFF MENU ================= */
            if ("STAFF".equals(loggedInRole)) {
            	
                int staffChoice;
                do {
                	
                    System.out.println("\n--- STAFF MENU ---");
                    System.out.println("1. View Products");
                    System.out.println("0. Logout");
                    System.out.print("Choice: ");

                    staffChoice = sc.nextInt();

                    switch (staffChoice) {

                    case 1:
                        int pageSize = 5;

                        int totalRecords = productService.getProductCount();
                        int totalPages = (int) Math.ceil((double) totalRecords / pageSize);

                        if (totalRecords == 0) {
                            System.out.println("No products available");
                            break;
                        }

                        System.out.println("Total Products: " + totalRecords);
                        System.out.println("Total Pages: " + totalPages);

                        System.out.print("Enter page number: ");
                        int page = sc.nextInt();

                        if (page < 1 || page > totalPages) {
                            System.out.println("Invalid page number");
                            break;
                        }

                        System.out.println("\n--- PRODUCT PAGE " + page + " ---");

                        for (Product p : productService.getProductsPage(page, pageSize)) {
                            System.out.println(
                                "ID: " + p.getId() +
                                ", Name: " + p.getName() +
                                ", Price: " + p.getPrice() +
                                ", Stock: " + p.getStock()
                            );
                        }
                        break;


                        case 0:
                            loggedInRole = null;
                            System.out.println("Logged out");
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                } while (staffChoice != 0);
            }

        } while (choice != 0);

        sc.close();
    }
}
