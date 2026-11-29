
# Burger House - UML Class Diagram

```mermaid
classDiagram

    class MenuItem {
        -String name
        -int price
        +MenuItem(String name, int price)
        +getName() String
        +getPrice() int
        +setPrice(int price) void
        +compareTo(MenuItem other) int
        +displayDetails() void
    }

    class Burger {
        +Burger(String name, int price)
        +displayDetails() void
    }

    class Drink {
        +Drink(String name, int price)
        +displayDetails() void
    }

    class Menu {
        -ArrayList~MenuItem~ items
        +addItem(MenuItem item) void
        +displayMenu() void
        +sortByPrice() void
        +findItem(String name) MenuItem
        +removeItem(String name) boolean
        +updatePrice(String name, int price) boolean
    }

    class MenuItemFactory {
        +createItem(String type, String name, int price) MenuItem
    }

    class MenuFileStorage {
        +saveMenu(Menu menu) void
        +loadMenu(Menu menu) void
    }

    class InvalidMenuItemException {
        +InvalidMenuItemException(String message)
    }

    MenuItem <|-- Burger
    MenuItem <|-- Drink
    Menu "1" o-- "0..*" MenuItem
    MenuItemFactory ..> Burger : creates
    MenuItemFactory ..> Drink : creates
    MenuFileStorage ..> Menu : saves and loads
    MenuItem ..> InvalidMenuItemException : throws
```
