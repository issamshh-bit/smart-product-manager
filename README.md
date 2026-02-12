# Smart Product Manager

Smart Product Manager is a console-based Java application designed to manage different types of products using Object-Oriented Programming principles.

## Features

- Add physical products
- Add digital products
- Display all products
- Pay for a selected product
- Interactive console menu

## Technologies Used

- Java 17
- Object-Oriented Programming (OOP)
- Inheritance
- Interfaces
- Polymorphism
- Encapsulation
- Collections (ArrayList)

## Project Structure

src/
├─ model/
│   ├─ Product.java
│   ├─ PhysicalProduct.java
│   ├─ DigitalProduct.java
│   └─ Payable.java
│
├─ service/
│   └─ ProductService.java
│
└─ Main.java

## How It Works

- `Product` is an abstract class that defines common product properties.
- `PhysicalProduct` and `DigitalProduct` extend `Product`.
- `Payable` is an interface that enforces a payment behavior.
- `ProductService` manages the product list.
- `Main` handles the user interaction via console.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA (or any Java IDE).
3. Run `Main.java`.

---

## Author
Issam Sahli
