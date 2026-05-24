# HW1 - Inventory Management System

The goal of this assignment was to build an inventory and order management system using Java, with a focus on Vectors, class design, and how different classes interact with each other. I also used generics, capacity management, and some basic testing in the main class.

## Project Structure 
### Product.java
Represents a single product with:

- productId
* name
+ category
- price
* quantityInStock
+ supplier

Includes a constructor, getters/setters, toString(), equals(), hashCode(), and it also implements Comparable so it can be used with generic methods.

### ProductInventory.java
Manages all Product objects using a Vector. It handles:

- adding and removing products
* searching by ID
+ filtering by category
- checking low stock
* updating stock
+ printing all products
- capacity management (ensureCapacity, trimToSize, capacity report)
* printing using Enumeration (legacy iteration)

### OrderItem.java
Represents one item inside an order. Stores:

- productId
* productName
+ quantity
- unitPrice
* subtotal (auto‑calculated)

### Order.java
Represents a full order with:

- orderId
- customerName
- orderDate
- orderStatus
- Vector of OrderItem objects

Supports adding/removing items, calculating totals, updating status, and printing the full order in a formatted layout.

### OrderManager.java
Manages all orders using a Vector. Includes:

- addOrder
- findOrder
- filter by status or customer
- cancelOrder
- calculate total revenue (from delivered orders)
- print all orders

### GenericContainer.java
A generic wrapper around a Vector. Works with any type. Supports:

- add
- remove
- get
- contains
- size
- clear
- addAll
- getAll

### VectorUtils.java
Contains all the generic utility methods:

- swap
- findMax (bounded generic)
- countMatches
- filter (with Predicate interface)
- filterProducts (non‑generic version)
- sumNumbers & averageNumbers (bounded generics for Number)

### InventorySystemMain.java
The main tester class. It:

- creates a ProductInventory and OrderManager
- loads sample products and sample orders
- updates order statuses
- prints confirmation messages

This class is mainly for demonstrating that everything runs without errors.

## How to Run
- Put all .java files in the same folder
- Compile everything:
  - Code:
    - javac *.java
- Run the main program:
  - Code:
    - java InventorySystemMain

## Reflection
This assignment helped me understand how classes work together and how to manage objects using Vectors. I also learned more about generics, especially bounded generics, and how to write utility methods that work with different types. Working with capacity management and Enumeration also gave me a better idea of how older Java collection features behave. Overall, this project made me more comfortable writing organized code and building a system with multiple interacting classes.
