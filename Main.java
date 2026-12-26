
package com.inventory;

import java.util.Scanner;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   INVENTORY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Product");
            System.out.println("2. View Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Product Quantity: ");
                    int quantity = sc.nextInt();

                    Product product = new Product(name, price, quantity);

                    dao.saveProduct(product);

                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int viewId = sc.nextInt();

                    Product viewProduct = dao.getProduct(viewId);

                    if (viewProduct != null) {

                        System.out.println("\n----- Product Details -----");
                        System.out.println("Product ID: " + viewProduct.getId());
                        System.out.println("Product Name: " + viewProduct.getName());
                        System.out.println("Product Price: " + viewProduct.getPrice());
                        System.out.println("Product Quantity: " + viewProduct.getQuantity());

                    } else {

                        System.out.println("Product not found!");

                    }

                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    Product existingProduct = dao.getProduct(updateId);

                    if (existingProduct != null) {

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Quantity: ");
                        int newQuantity = sc.nextInt();

                        dao.updateProduct(updateId, newPrice, newQuantity);

                    } else {

                        System.out.println("Product not found!");

                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID to Delete: ");
                    int deleteId = sc.nextInt();

                    Product deleteProduct = dao.getProduct(deleteId);

                    if (deleteProduct != null) {

                        dao.deleteProduct(deleteId);

                    } else {

                        System.out.println("Product not found!");

                    }

                    break;

                case 5:

                    System.out.println("Thank you for using Inventory Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 5);

        sc.close();
        HibernateUtil.shutdown();

    }
}
