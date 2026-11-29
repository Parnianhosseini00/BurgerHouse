
package com.burgerhouse;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();

        // Load saved menu
        MenuFileStorage.loadMenu(menu);

        // Add default products if menu is empty
        if (menu.getItems().isEmpty()) {
            try {
                menu.addItem(new Burger("Classic Burger", 2490));
                menu.addItem(new Burger("Cheese Burger", 2790));
                menu.addItem(new Burger("Chicken Burger", 2590));

                menu.addItem(new Drink("Coca-Cola", 790));
                menu.addItem(new Drink("Fanta", 790));
                menu.addItem(new Drink("Sprite", 790));

                MenuFileStorage.saveMenu(menu);

            } catch (InvalidMenuItemException e) {
                System.out.println(e.getMessage());
            }
        }

        boolean running = true;

        while (running) {

            System.out.println("\n====== BURGER HOUSE ======");
            System.out.println("1. Display all products");
            System.out.println("2. Add a product");
            System.out.println("3. Remove a product");
            System.out.println("4. Update product price");
            System.out.println("5. Sort products by price");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    menu.displayMenu();
                    break;

                case "2":
                    try {
                        System.out.print("Product type (1=Burger, 2=Drink): ");
                        String type = scanner.nextLine();

                        System.out.print("Product name: ");
                        String name = scanner.nextLine();

                        System.out.print("Product price: ");
                        int price = Integer.parseInt(scanner.nextLine());

                        MenuItem item = MenuItemFactory.createItem(type, name, price);
                        menu.addItem(item);
                        MenuFileStorage.saveMenu(menu);
                        System.out.println("Product added successfully!");

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    } catch (InvalidMenuItemException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "3":
                    System.out.print("Enter product name to remove: ");
                    String removeName = scanner.nextLine();

                    if (menu.removeItem(removeName)) {
                        MenuFileStorage.saveMenu(menu);
                        System.out.println("Product removed!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Enter product name: ");
                        String updateName = scanner.nextLine();

                        System.out.print("Enter new price: ");
                        int newPrice = Integer.parseInt(scanner.nextLine());

                        if (menu.updatePrice(updateName, newPrice)) {
                            MenuFileStorage.saveMenu(menu);
                            System.out.println("Price updated!");
                        } else {
                            System.out.println("Product not found!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    } catch (InvalidMenuItemException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "5":
                    menu.sortByPrice();
                    menu.displayMenu();
                    break;

                case "0":
                    MenuFileStorage.saveMenu(menu);
                    running = false;
                    System.out.println("Thank you for visiting Burger House!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }

        scanner.close();
    }
}
