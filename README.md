
# FarmConnect - Farmer and Buyer Management System

FarmConnect is a console-based Java application designed to connect farmers and buyers. It allows farmers to manage agricultural products and orders, while buyers can view available products, search for products, sort products by price, and place orders.

The application uses Object-Oriented Programming (OOP) concepts in Java to manage users, products, and orders efficiently.

## Features

### Farmer Module
- Add new agricultural products.
- View all available products.
- Update existing product details.
- Delete products from the product list.
- View all customer orders.
- Update order status (Accepted, Shipped, Delivered, or Cancelled).

### Buyer Module
- View available products.
- Search products by name.
- Sort products by price in ascending order.
- Place orders for available products.
- View order history using Buyer ID.

### Order Management
- Generate unique order IDs.
- Calculate the total order amount automatically.
- Check product availability before placing an order.
- Reduce product stock after a successful order.
- Handle insufficient stock using custom exception handling.
- Track and update order status.

### Additional Features
- Menu-driven console interface.
- Input validation for integer and decimal values.
- Separate menus for farmers and buyers.
- Basic storage management using arrays.
- Method overloading for displaying product details.

## Technologies Used

- **Java** – Core programming language.
- **OOP Concepts** – Encapsulation, Inheritance, Abstraction, and Polymorphism.
- **Exception Handling** – Handles invalid inputs and insufficient stock.
- **Arrays** – Stores product and order information.
- **Scanner Class** – Accepts user input through the console.
- **Eclipse IDE** – Used for development and execution.

## OOP Concepts Implemented

- **Encapsulation:** Private variables with getters and setters in classes such as User, Product, and Order.
- **Inheritance:** Buyer and Farmer classes extend the abstract User class.
- **Abstraction:** User is an abstract class, and Manageable is an interface.
- **Polymorphism:** Method overriding is implemented in Buyer and Farmer classes. Method overloading is implemented in the Product class.

## Project Structure

```text
FarmConnect/
│
├── src/
│   ├── FarmConnect.java
│   ├── User.java
│   ├── Farmer.java
│   ├── Buyer.java
│   ├── Manageable.java
│   ├── Product.java
│   ├── Order.java
│   └── OutOfStockException.java
│
└── README.md
```

### Class Description

- `FarmConnect.java` – Main class containing the application menus and core functionalities.
- `User.java` – Abstract base class containing common user details.
- `Farmer.java` – Represents a farmer and provides farmer-related operations.
- `Buyer.java` – Represents a buyer and provides buyer-related operations.
- `Manageable.java` – Interface defining the displayDetails() method.
- `Product.java` – Manages product details such as ID, name, category, price, and quantity.
- `Order.java` – Manages order details, total amount, stock validation, and order status.
- `OutOfStockException.java` – Custom exception for handling insufficient product stock.

## How to Run

### Using Eclipse IDE

1. Download or clone this repository.
2. Open Eclipse IDE.
3. Select **File → Import → Existing Projects into Workspace**.
4. Browse and select the `FarmConnect` project folder.
5. Open the `src` folder.
6. Locate `FarmConnect.java`.
7. Right-click the file and select **Run As → Java Application**.
8. The application will start in the Eclipse Console.

### Using Command Line

1. Open the project directory.
2. Navigate to the `src` folder.
3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java FarmConnect
```

**Note:** Make sure Java JDK is installed and configured on your system.

## How to Use

1. Run the application.
2. Select the Farmer or Buyer option from the main menu.
3. Farmers can add, view, update, and delete products and manage orders.
4. Buyers can browse, search, and sort products.
5. Buyers can place orders by providing their details, product ID, and required quantity.
6. Farmers can update the status of placed orders.
7. Select Exit to return to the previous menu or close the application.

## Exception Handling

The project implements:

- `InputMismatchException` to handle invalid integer and decimal inputs.
- `OutOfStockException` as a custom checked exception to handle orders exceeding available product quantity.
- `try-catch-finally` blocks for handling order processing and displaying completion messages.

## Future Improvements

- Integrate a database such as MySQL for permanent data storage.
- Implement user authentication and registration.
- Add a graphical user interface (GUI).
- Add product categories and advanced search filters.
- Generate order invoices.
- Add payment integration.
- Maintain detailed sales and order reports.

## Author

Developed as a Java project to demonstrate Object-Oriented Programming, arrays, exception handling, interfaces, inheritance, and real-world application logic.
