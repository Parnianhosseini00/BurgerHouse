

package com.burgerhouse;

public abstract class MenuItem implements Comparable<MenuItem> {

    private String name;
    private int price;

    // Constructor
    public MenuItem(String name, int price)
            throws InvalidMenuItemException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidMenuItemException(
                    "Product name cannot be empty!");
        }

        if (price <= 0) {
            throw new InvalidMenuItemException(
                    "Price must be greater than zero!");
        }

        this.name = name.trim();
        this.price = price;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    // Comparable
    @Override
    public int compareTo(MenuItem other) {
        return Integer.compare(this.price, other.price);
    }

    // Abstract method
    public abstract void displayDetails();

    // Setter
    public void setPrice(int price)
            throws InvalidMenuItemException {

        if (price <= 0) {
            throw new InvalidMenuItemException(
                    "Price must be greater than zero!");
        }

        this.price = price;
    }
}
