package com.burgerhouse;

public class Burger extends MenuItem {

public Burger(String name, int price) throws InvalidMenuItemException {
        super(name, price);
    }
@Override

public void displayDetails() {
    System.out.println("Burger: " + getName());
    System.out.println("Price: " + getPrice() + " HUF");
}
}