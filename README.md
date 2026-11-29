
# Burger House

## Project Description
Burger House is a Java console-based application for managing a fast-food restaurant menu.

The application allows users to:
- Display all menu products
- Add new burgers and drinks
- Remove products
- Update product prices
- Sort products by price
- Save and load menu data from a file

## Technologies
- Java 17
- Maven
- JUnit 4.13.2

## Object-Oriented Programming
The project demonstrates:
- Encapsulation: private fields and public getters/setters.
- Abstraction: MenuItem is an abstract class.
- Inheritance: Burger and Drink extend MenuItem.
- Polymorphism: displayDetails() is overridden by both subclasses.

## Design Pattern
Factory Pattern:
MenuItemFactory creates Burger and Drink objects based on the selected product type. This separates object creation from the main application logic.

## Data Persistence
MenuFileStorage saves menu products in menu.txt and loads them when the application starts.

## How to Run
Compile:
```bash
mvn compile
```

Run:
```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.7.0:java "-Dexec.mainClass=com.burgerhouse.App"
```

Run tests:
```bash
mvn clean test
```

## Testing
The project includes six JUnit tests covering:
- Burger creation
- Drink creation
- Factory creation
- Negative price validation
- Menu sorting

## Author

Parnian Hosseini(M2JIJ2)
