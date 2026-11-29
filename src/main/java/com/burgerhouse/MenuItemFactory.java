package com.burgerhouse;

public class MenuItemFactory {

    public static MenuItem createItem(String type, String name, int price)
            throws InvalidMenuItemException {

        if (type.equals("1")) {
            return new Burger(name, price);
        } else if (type.equals("2")) {
            return new Drink(name, price);
        } else {
            throw new IllegalArgumentException("Invalid product type!");
        }
    }
}
