# Burger House

## About the Project

Burger House is a Java application I developed for my programming course at the University of Pécs.

The project is a simple menu management system for a fast-food restaurant. It runs in the console and allows the user to manage different products, including burgers and drinks.

## Features

The application allows the user to:

- Display all available menu items
- Add new burgers and drinks
- Remove products from the menu
- Update the price of an existing product
- Sort menu items by price
- Save menu data to a text file
- Load previously saved menu data when the application starts

## Technologies Used

- Java (JDK 17)
- Maven
- JUnit 4.13.2

## Object-Oriented Programming

The project uses the main concepts of object-oriented programming:

- **Encapsulation:** The fields in `MenuItem` are private and accessed through getters and setters.
- **Abstraction:** `MenuItem` is an abstract class that defines the common structure of menu products.
- **Inheritance:** `Burger` and `Drink` extend the `MenuItem` class.
- **Polymorphism:** Both product classes have their own implementation of `displayDetails()`.

## Design Pattern

The Factory Pattern is used in this project through the `MenuItemFactory` class.

It creates either a Burger or a Drink depending on the type selected by the user. This keeps object creation separate from the main application logic.

## Saving Menu Data

The menu is stored in a text file called `menu.txt`.

When the application starts, it tries to load the saved products. If the file does not exist, a default menu is created.

## How to Run

Make sure Java and Maven are installed.

To compile the project:

```bash
mvn clean compile
```

To run the application:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.7.0:java "-Dexec.mainClass=com.burgerhouse.App"
```

To run the tests:

```bash
mvn clean test
```

## Tests

I wrote six JUnit tests to check the main functionality of the application:

1. Creating a burger
2. Creating a drink
3. Creating a burger using the factory
4. Creating a drink using the factory
5. Rejecting an invalid product price
6. Sorting menu items by price

All six tests pass successfully.

## Project Documentation

The UML class diagram and related documentation are available in the `docs` folder.

## Author

Parnian Hosseini(M2JIJ2)
