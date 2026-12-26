
package com.inventory;

import java.util.List;
import java.util.Scanner;

import com.inventory.category.Category;
import com.inventory.service.CategoryService;

public class CategoryMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CategoryService service = new CategoryService();

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("       CATEGORY MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Category");
            System.out.println("2. View Category");
            System.out.println("3. View All Categories");
            System.out.println("4. Update Category");
            System.out.println("5. Delete Category");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Category Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    service.addCategory(name, description);

                    break;

                case 2:

                    System.out.print("Enter Category ID: ");

                    try {
                        int viewId = Integer.parseInt(sc.nextLine().trim());

                        Category category = service.viewCategory(viewId);

                        if (category != null) {
                            System.out.println("\n----- Category Details -----");
                            System.out.println("Category ID: " + category.getId());
                            System.out.println("Category Name: " + category.getCategoryName());
                            System.out.println("Description: " + category.getDescription());
                        } else {
                            System.out.println("Category not found!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Category ID!");
                    }

                    break;

                case 3:

                    List<Category> categories = service.viewAllCategories();

                    System.out.println("\n----- All Categories -----");

                    if (categories.isEmpty()) {
                        System.out.println("No categories available!");
                    } else {
                        for (Category c : categories) {
                            System.out.println("ID: " + c.getId());
                            System.out.println("Name: " + c.getCategoryName());
                            System.out.println("Description: " + c.getDescription());
                            System.out.println("----------------------------");
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Category ID: ");

                    try {
                        int updateId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter New Category Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Description: ");
                        String newDescription = sc.nextLine();

                        service.updateCategory(updateId, newName, newDescription);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Category ID!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Category ID to Delete: ");

                    try {
                        int deleteId = Integer.parseInt(sc.nextLine().trim());
                        service.deleteCategory(deleteId);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Category ID!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using Category Management!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 6);

        sc.close();
        HibernateUtil.shutdown();
    }
}
