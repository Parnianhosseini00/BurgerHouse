package com.burgerhouse;

public class Drink extends MenuItem {

    public Drink(String name, int price) throws InvalidMenuItemException {
        super(name, price);
    }
@Override

    public void displayDetails() {
        System.out.println("Drink: " + getName());
        System.out.println("Price: " + getPrice() + " HUF");
    }
}