# 🛒 Shopping Cart TDD

A **Test-Driven Development (TDD)** implementation of a shopping cart system in Java, demonstrating clean code principles and comprehensive testing practices.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Running Tests](#running-tests)
- [Usage Examples](#usage-examples)
- [TDD Approach](#tdd-approach)
- [API Reference](#api-reference)
- [Contributing](#contributing)
- [Author](#author)
- [License](#license)

## 🎯 Overview

This project demonstrates **Test-Driven Development (TDD)** principles by building a fruit shopping cart application. It showcases how to write clean, testable code with proper validation and business logic, following the Red-Green-Refactor cycle.

## ✨ Features

- **Fruit Management**: Create fruits with name, quantity, and price attributes
- **Fruit Basket**: Add multiple fruits and calculate totals
- **Input Validation**: 
  - Quantity must be positive (≥ 1)
  - Price must be positive (> 0)
- **Total Calculations**: 
  - Get total fruit count in basket
  - Calculate total basket value
- **Test Isolation**: Each test case is independent and isolated
- **Fluent Assertions**: Using AssertJ for readable test assertions

## 🏗️ Architecture

The project follows a simple domain model:

```
┌─────────────────┐       ┌─────────────────┐
│     Fruit       │──────▶│   FruitBasket   │
├─────────────────┤       ├─────────────────┤
│ - fruitName     │       │ - fruitList     │
│ - quantity      │       ├─────────────────┤
│ - totalPrice    │       │ + addFruits()   │
├─────────────────┤       │ + getBasket...  │
│ + getQuantity() │       │ + getTotal...   │
│ + getTotalPrice │       └─────────────────┘
└─────────────────┘
```

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 8+ | Programming language |
| **Maven** | 3.6+ | Build & dependency management |
| **JUnit 5** | 5.5.2 | Testing framework |
| **AssertJ** | 3.17.2 | Fluent assertions library |

## 📁 Project Structure

```
Shopping-Cart-TDD/
├── pom.xml                                    # Maven configuration
├── README.md                                  # This file
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tdd/test/shoppingcart/
│   │   │       ├── Fruit.java                # Fruit entity
│   │   │       └── FruitBasket.java          # Shopping basket
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/tdd/test/shoppingcarttest/
│               ├── FruitTest.java            # Fruit unit tests
│               └── FruitBasketTest.java      # Basket unit tests
└── target/                                    # Build output
```

## 🚀 Getting Started

### Prerequisites

- **Java 8** or higher installed
- **Maven 3.6+** installed
- **Git** (for cloning)

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/munwarvh/shopping-cart-tdd.git
   cd shopping-cart-tdd
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Verify installation:**
   ```bash
   mvn test
   ```

## 🧪 Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=FruitTest
mvn test -Dtest=FruitBasketTest
```

### Run with verbose output
```bash
mvn test -X
```

### Generate test reports
```bash
mvn surefire-report:report
```

## 💡 Usage Examples

### Creating a Fruit

```java
// Create a fruit with valid parameters
Fruit apple = new Fruit("apple", 5, 2.50);

// Get fruit properties
int quantity = apple.getQuantity();       // Returns: 5
double price = apple.getTotalPrice();     // Returns: 2.50
```

### Input Validation

```java
// Invalid quantity throws IllegalArgumentException
try {
    new Fruit("apple", -1, 5.0);
} catch (IllegalArgumentException e) {
    // Message: "Fruit quantity cannot be negative or zero,must be one at least"
}

// Invalid price throws IllegalArgumentException
try {
    new Fruit("apple", 1, -5.0);
} catch (IllegalArgumentException e) {
    // Message: "Fruit price cannot be negative or zero,must be one at least"
}
```

### Using FruitBasket

```java
// Create a new basket
FruitBasket basket = new FruitBasket();

// Add fruits to basket
Fruit apple = new Fruit("apple", 2, 5.0);
Fruit orange = new Fruit("orange", 3, 7.0);
basket.addFruits(apple, orange);

// Get basket totals
int totalFruits = basket.getBasketFruitCount();  // Returns: 5 (2 + 3)
double totalValue = basket.getTotalBasketValue(); // Returns: 31.0 (2*5 + 3*7)
```

## 🔄 TDD Approach

This project follows the **Red-Green-Refactor** cycle:

### 1. 🔴 Red - Write a Failing Test
```java
@Test
public void testAddNegativeQuantityAtConstruction() {
    assertThat(catchThrowable(() -> new Fruit("apple", -1, 5.0)))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("Fruit quantity cannot be negative or zero,must be one at least");
}
```

### 2. 🟢 Green - Write Minimal Code to Pass
```java
public Fruit(String fruitName, int quantity, double totalPrice) {
    if (quantity <= 0)
        throw new IllegalArgumentException("Fruit quantity cannot be negative or zero,must be one at least");
    // ... rest of constructor
}
```

### 3. 🔵 Refactor - Improve Code Quality
- Extract helper methods
- Remove duplication
- Improve naming

## 📚 API Reference

### Fruit Class

| Method | Parameters | Returns | Description |
|--------|------------|---------|-------------|
| `Fruit()` | `String name, int quantity, double price` | `Fruit` | Constructor with validation |
| `getQuantity()` | none | `int` | Returns fruit quantity |
| `getTotalPrice()` | none | `double` | Returns price per unit |

### FruitBasket Class

| Method | Parameters | Returns | Description |
|--------|------------|---------|-------------|
| `addFruits()` | `Fruit... fruits` | `void` | Adds fruits to basket |
| `getBasketFruitCount()` | none | `int` | Total count of all fruits |
| `getTotalBasketValue()` | none | `double` | Total value (quantity × price) |

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Write tests for your changes (TDD!)
4. Commit your changes (`git commit -m 'Add amazing feature'`)
5. Push to the branch (`git push origin feature/amazing-feature`)
6. Open a Pull Request

## 👤 Author

**Munwar VH**
- GitHub: [@munwarvh](https://github.com/munwarvh)

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

⭐ If you found this project helpful, please give it a star!

