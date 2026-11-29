
package com.burgerhouse;

import java.io.*;
import java.util.ArrayList;

public class MenuFileStorage {

    private static final String FILE_NAME = "menu.txt";

    // Save menu to file
    public static void saveMenu(Menu menu) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (MenuItem item : menu.getItems()) {

                String type = "";

                if (item instanceof Burger) {
                    type = "Burger";
                } else if (item instanceof Drink) {
                    type = "Drink";
                }

                writer.write(type + "," + item.getName()
                        + "," + item.getPrice());

                writer.newLine();
            }

            System.out.println("Menu saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving menu: " + e.getMessage());
        }
    }

    // Load menu from file
    public static void loadMenu(Menu menu) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        ArrayList<MenuItem> loadedItems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String type = parts[0];
                String name = parts[1];
                int price = Integer.parseInt(parts[2]);

                if (type.equals("Burger")) {
                    loadedItems.add(new Burger(name, price));
                } else if (type.equals("Drink")) {
                    loadedItems.add(new Drink(name, price));
                }
            }

            menu.getItems().clear();
            menu.getItems().addAll(loadedItems);

            System.out.println("Menu loaded successfully!");

        } catch (IOException | InvalidMenuItemException
                | NumberFormatException e) {
            System.out.println("Error loading menu: " + e.getMessage());
        }
    }
}
