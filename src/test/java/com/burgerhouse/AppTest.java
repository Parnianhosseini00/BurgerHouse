
package com.burgerhouse;

import junit.framework.TestCase;

public class AppTest extends TestCase {

    public void testBurgerCreation() throws Exception {
        Burger burger = new Burger("Classic Burger", 2490);

        assertEquals("Classic Burger", burger.getName());
        assertEquals(2490, burger.getPrice());
    }

    public void testDrinkCreation() throws Exception {
        Drink drink = new Drink("Coca-Cola", 790);

        assertEquals("Coca-Cola", drink.getName());
        assertEquals(790, drink.getPrice());
    }

    public void testFactoryCreatesBurger() throws Exception {
        MenuItem item = MenuItemFactory.createItem(
                "1", "Test Burger", 1500);

        assertTrue(item instanceof Burger);
        assertEquals("Test Burger", item.getName());
    }

    public void testFactoryCreatesDrink() throws Exception {
        MenuItem item = MenuItemFactory.createItem(
                "2", "Test Drink", 500);

        assertTrue(item instanceof Drink);
        assertEquals(500, item.getPrice());
    }

    public void testNegativePriceIsRejected() {
        try {
            new Burger("Invalid Burger", -100);
            fail("Negative price should not be accepted!");
        } catch (InvalidMenuItemException e) {
            assertEquals("Price must be greater than zero!", e.getMessage());
        
        }
    }

    public void testMenuSortsByPrice() throws Exception {
        Menu menu = new Menu();

        menu.addItem(new Burger("Expensive", 2000));
        menu.addItem(new Burger("Cheap", 500));

        menu.sortByPrice();

        assertEquals("Cheap", menu.getItems().get(0).getName());
        assertEquals("Expensive", menu.getItems().get(1).getName());
    }
}
