
package com.burgerhouse;

import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
    }

    // Add a product
    public void addItem(MenuItem item) {
        items.add(item);
    }

    // Display all products
    public void displayMenu() {
        for (MenuItem item : items) {
            item.displayDetails();
            System.out.println("----------------");
        }
    }

    // Sort products by price
    public void sortByPrice() {
        items.sort(null);
    }

    // Find a product by name
    public MenuItem findItem(String name) {
        for (MenuItem item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    // Remove a product
    public boolean removeItem(String name) {
        MenuItem item = findItem(name);

        if (item != null) {
            items.remove(item);
            return true;
        }

        return false;
    }

    // Update product price
    public boolean updatePrice(String name, int newPrice)
            throws InvalidMenuItemException {

        MenuItem item = findItem(name);

        if (item != null) {
            item.setPrice(newPrice);
            return true;
        }

        return false;
    }
    public ArrayList<MenuItem> getItems() {
    return items;
}
}
