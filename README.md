# ☕ JAVA OOP & Programming Concepts

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Paradigm-Object--Oriented-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Programs-19-success?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Learning%20Repository-brightgreen?style=for-the-badge" />
</p>

<p align="center">
  <b>A structured collection of Java programs covering OOP fundamentals, object-oriented design, collections, exception handling, multithreading, and problem-solving.</b>
</p>

---

## 📌 About This Repository

This repository contains Java programs developed to understand and practice core Java programming concepts, especially Object-Oriented Programming (OOP).

It starts with basic Java execution and gradually explores classes, objects, constructors, inheritance, method overriding, encapsulation, generics, collections, exception handling, and multithreading.

It also includes practical programs such as a banking application, search history using a stack, matrix operations, and string searching.

The repository is organized to make learning easier through topic-based navigation and practical code examples.

### 🎯 Learning Objectives

- Understand Java syntax and program structure.
- Learn how classes and objects work.
- Practice constructors, methods, and encapsulation.
- Understand inheritance and method overriding.
- Explore Java Generics and Collections.
- Handle exceptions using custom exception classes.
- Understand thread creation and concurrent execution.
- Apply Java concepts to small practical programs.

---

## 📂 Repository Overview

| Category | Programs / Files | Main Concepts |
|---|---|---|
| Java Basics | `Demo.java` | Main method, output |
| Classes & Objects | `TestBottle.java`, `TestPoint.java` | Objects, constructors, methods, encapsulation |
| Inheritance | `Inheritance.java` | Inheritance, `super` |
| Polymorphism | `Shape.java` | Method overriding, runtime polymorphism |
| Generics | `GenericStackDemo.java` | Generic classes, type parameters |
| Collections | `stringlist.java` | ArrayList |
| Stack | `SearchHistory.java` | Stack implementation, LIFO |
| Exception Handling | Banking package | Custom checked exceptions |
| Multithreading | `MultiThreadFactorial.java` | Thread class, `start()`, `run()` |
| Concurrency | `RaceConditionDemo.java` | Runnable, shared resources |
| Arrays & Matrices | `Matrix.java`, `matrixmultiplication.java` | 2D arrays, nested loops |
| Searching | `stringlinearsearch.java` | Linear search, String comparison |

---

## 🏗️ Repository Architecture

The repository follows a simple learning-oriented structure. Individual Java programs are kept at the root level, while the banking application is divided into packages based on responsibility.

```text
JAVA-OOPS-CODE/
│
├── 📄 Demo.java
├── 📄 TestBottle.java
├── 📄 TestPoint.java
│
├── 📄 Inheritance.java
├── 📄 Shape.java
│
├── 📄 GenericStackDemo.java
├── 📄 SearchHistory.java
├── 📄 stringlist.java
│
├── 📄 Matrix.java
├── 📄 matrixmultiplication.java
├── 📄 stringlinearsearch.java
│
├── 📄 MultiThreadFactorial.java
├── 📄 RaceConditionDemo.java
│
└── 📁 com/
    └── 📁 bank/
        │
        ├── 📁 accounts/
        │   ├── AuditLogger.java
        │   └── BankAccount.java
        │
        ├── 📁 exception/
        │   ├── InsufficientAmtException.java
        │   └── InsufficientBlnceException.java
        │
        └── 📁 main/
            ├── Main.java
            └── SavingsAcc.java
```

### 🧩 Package Architecture – Banking Application

The banking application demonstrates how a Java project can be divided into multiple packages.

```mermaid
flowchart TD
    A["com.bank"] --> B["accounts"]
    A --> C["exception"]
    A --> D["main"]

    B --> E["BankAccount.java"]
    B --> F["AuditLogger.java"]

    C --> G["InsufficientAmtException.java"]
    C --> H["InsufficientBlnceException.java"]

    D --> I["Main.java"]
    D --> J["SavingsAcc.java"]

    J --> E
    E --> G
    E --> H
    E --> F

    I --> J
    I --> G
    I --> H
```

**Package responsibilities:**

| Package | Responsibility |
|---|---|
| `com.bank.accounts` | Account-related functionality and audit logging |
| `com.bank.exception` | Custom exception definitions |
| `com.bank.main` | Application entry point and savings account implementation |

---

# 📚 Complete Program Guide

## 01. Java Fundamentals

### `Demo.java`

**Purpose:** Demonstrates the basic structure of a Java program.

**Concepts Covered:**
- Class declaration
- `main()` method
- `System.out.println()`
- Program execution

**What You Learn:** How a Java program starts execution through the main method and displays output.

---

## 02. Classes, Objects & Encapsulation

### `TestBottle.java`

**Purpose:** Simulates a bottle with a fixed capacity and changing water volume.

**Concepts Covered:**
- Class and object
- Private data members
- Constructor
- Instance methods
- Encapsulation
- Conditional statements

**Important Methods:**

| Method | Function |
|---|---|
| `fill()` | Adds water to the bottle |
| `drink()` | Reduces the current water volume |
| `display()` | Displays capacity and current volume |

**What You Learn:** How an object stores its own state and controls access to its data through methods.

### `TestPoint.java`

**Purpose:** Represents two-dimensional points and calculates the distance between them.

**Concepts Covered:**
- Class and objects
- Private variables
- Constructors
- `this` keyword
- Object as a method parameter
- Mathematical calculations

**Important Method:**

`distanceTo(Point other)` calculates the Euclidean distance between two points.

**What You Learn:** How objects can interact with other objects through methods.

---

## 03. Inheritance

### `Inheritance.java`

**Purpose:** Demonstrates inheritance using an Animal and Dog example.

**Class Structure:**

```mermaid
classDiagram
    class Animal {
        +String name
        +Animal(String name)
        +eat()
    }

    class Dog {
        +Dog(String name)
        +bark()
    }

    Animal <|-- Dog
```

**Concepts Covered:**
- Parent class
- Child class
- `extends` keyword
- Constructor chaining
- `super` keyword
- Code reusability

**What You Learn:** A child class can inherit accessible properties and methods from its parent class.

---

## 04. Polymorphism & Method Overriding

### `Shape.java`

**Purpose:** Calculates the areas of different geometric shapes.

**Classes Included:**
- `Shape`
- `Circle`
- `Triangle`
- `Triangle.Rectangle`

**Concepts Covered:**
- Inheritance
- Method overriding
- `@Override` annotation
- Runtime polymorphism
- Constructors
- Inner classes

**Class Relationship:**

```mermaid
classDiagram
    class Shape {
        +area() double
    }

    class Circle {
        -radius double
        +area() double
    }

    class Triangle {
        -base double
        -height double
        +area() double
    }

    class Rectangle {
        -length double
        -width double
        +area() double
    }

    Shape <|-- Circle
    Shape <|-- Triangle
    Triangle *-- Rectangle : inner class
```

**What You Learn:** Different classes can provide their own implementation of the same method. The Rectangle class is implemented as an inner class inside Triangle.

---

## 05. Generics & Stack Implementation

### `GenericStackDemo.java`

**Purpose:** Implements a generic stack using Java ArrayList.

**Concepts Covered:**
- Generics
- Generic class
- Type parameter `<T>`
- ArrayList
- LIFO principle
- Exception handling

**Important Methods:**

| Method | Description |
|---|---|
| `push()` | Inserts an element |
| `pop()` | Removes the top element |
| `peek()` | Returns the top element |
| `isEmpty()` | Checks whether the stack is empty |
| `size()` | Returns the number of elements |
| `toString()` | Displays stack contents |

**What You Learn:** How to create reusable classes that work with different data types using Java Generics.

---

## 06. Stack Data Structure

### `SearchHistory.java`

**Purpose:** Implements a simple browser-style search history using a stack.

**Concepts Covered:**
- Stack implementation using arrays
- LIFO (Last In, First Out)
- Push and pop operations
- Overflow and underflow checks
- Array traversal

**Stack Architecture:**

```mermaid
flowchart TD
    A["New Search Query"] --> B["push()"]
    B --> C["Stack Storage"]
    C --> D["display()"]
    C --> E["peek()"]
    C --> F["pop()"]
    F --> G["Last Search Removed"]
```

**What You Learn:** How stack operations can be used to manage recent search history.

---

## 07. Java Collections – ArrayList

### `stringlist.java`

**Purpose:** Stores strings in an ArrayList and allows an element to be removed.

**Concepts Covered:**
- ArrayList
- Dynamic collections
- Adding elements
- Removing elements
- `Scanner` input
- Collection traversal and display

**Important Operations:**

| Operation | Function |
|---|---|
| `add()` | Adds a string |
| `remove()` | Removes a matching string |
| `toString()` | Displays the list |

**What You Learn:** How ArrayList provides a dynamically resizable collection of elements.

---

## 08. Exception Handling – Banking Application

The banking application is the most complete package-based example in this repository.

It demonstrates how multiple Java classes can work together to implement account operations, custom exceptions, inheritance, and audit logging.

### `BankAccount.java`

**Purpose:** Represents a basic bank account.

**Concepts Covered:**
- Encapsulation
- Constructors
- Private and protected members
- Deposit and withdrawal methods
- Custom exception handling
- Audit logging

**Important Methods:**

| Method | Function |
|---|---|
| `deposit()` | Adds money to an account |
| `withdraw()` | Withdraws money after validation |
| `getBalance()` | Returns account balance |
| `displayDetails()` | Displays account information |

### `SavingsAcc.java`

**Purpose:** Extends BankAccount to implement a savings account with interest calculation.

**Concepts Covered:**
- Inheritance
- `extends`
- `super()`
- Protected member access
- Interest calculation
- Method-based account operations

### `AuditLogger.java`

**Purpose:** Records account-related events with the current date and time.

**Concepts Covered:**
- Static methods
- Utility classes
- `LocalDateTime`
- Logging

### Custom Exception Classes

**`InsufficientAmtException.java`**

Represents invalid deposit or withdrawal amounts.

**`InsufficientBlnceException.java`**

Represents an attempted withdrawal that exceeds the available account balance.

Both classes extend Java's `Exception` class, making them custom checked exceptions.

### `Main.java`

**Purpose:** Runs the banking application and tests account operations.

**Execution Flow:**

```mermaid
flowchart TD
    A["Main.java"] --> B["Create SavingsAcc"]
    B --> C["BankAccount Constructor"]
    C --> D["AuditLogger"]
    D --> E["Display Account Details"]
    E --> F["Deposit Amount"]
    F --> G["Withdraw Amount"]
    G --> H["Calculate Interest"]
    H --> I["Attempt Invalid Withdrawal"]
    I --> J{"Exception?"}
    J -->|Yes| K["Catch Custom Exception"]
    J -->|No| L["Display Final Balance"]
    K --> M["Display Error Message"]
```

**What You Learn:**
- How packages organize a Java application.
- How inheritance supports code reuse.
- How custom checked exceptions work.
- How a class can use another class from a different package.
- How logging can record application events.

---

## 09. Multithreading

### `MultiThreadFactorial.java`

**Purpose:** Calculates factorials using multiple threads.

**Concepts Covered:**
- Thread class
- Extending `Thread`
- Overriding `run()`
- Creating multiple thread objects
- `start()` method
- Concurrent execution

**Execution Structure:**

```mermaid
flowchart TD
    A["Main Thread"] --> B["FactorialThread(5)"]
    A --> C["FactorialThread(7)"]
    A --> D["FactorialThread(10)"]

    B --> E["Calculate 5!"]
    C --> F["Calculate 7!"]
    D --> G["Calculate 10!"]
```

**What You Learn:** How multiple threads can execute their tasks concurrently.

---

## 10. Runnable & Shared Resource

### `RaceConditionDemo.java`

**Purpose:** Demonstrates two threads accessing the same SharedPrinter object.

**Concepts Covered:**
- Runnable interface
- Implementing `run()`
- Thread creation
- Shared resources
- Concurrent execution
- `Thread.sleep()`
- InterruptedException handling

**Execution Structure:**

```mermaid
flowchart TD
    A["Main Thread"] --> B["SharedPrinter Object"]
    B --> C["Thread-1"]
    B --> D["Thread-2"]

    C --> E["Print Report.pdf"]
    D --> F["Print Invoice.pdf"]

    E --> G["Shared printDocument()"]
    F --> G
```

**What You Learn:** How multiple threads can access the same object and how their output may interleave.

**Note:** The current implementation demonstrates concurrent access to a shared printer. It does not use synchronization, so it is not a demonstration of a data race on shared mutable data.

---

## 11. Arrays & Matrix Operations

### `Matrix.java`

**Purpose:** Takes a matrix from the user and displays it.

**Concepts Covered:**
- Two-dimensional arrays
- Nested loops
- Scanner input
- Matrix traversal
- Row and column indexing

### `matrixmultiplication.java`

**Purpose:** Multiplies two matrices after checking dimension compatibility.

**Concepts Covered:**
- 2D arrays
- Matrix multiplication
- Triple nested loops
- Dimension validation
- Mathematical operations

**Matrix Multiplication Logic:**

```text
C[i][j] = C[i][j] + A[i][k] * B[k][j]
```

**What You Learn:** How nested loops are used to perform matrix operations in Java.

---

## 12. Searching Algorithms

### `stringlinearsearch.java`

**Purpose:** Searches for a string in an array of strings using Linear Search.

**Concepts Covered:**
- String arrays
- Linear search
- Iteration
- `equalsIgnoreCase()`
- Index tracking
- Scanner input

**Algorithm Flow:**

```mermaid
flowchart TD
    A["Start"] --> B["Read String Array"]
    B --> C["Read Target String"]
    C --> D["Check Each Element"]
    D --> E{"Match Found?"}
    E -->|Yes| F["Display Index"]
    E -->|No| G{"More Elements?"}
    G -->|Yes| D
    G -->|No| H["Display Not Found"]
    F --> I["End"]
    H --> I
```

**Time Complexity:** O(n), where n is the number of strings.

---

# 🧠 Core Java Concepts Covered

The following map connects the repository's programs with the concepts they demonstrate.

| Java Concept | Related File |
|---|---|
| Main method and output | `Demo.java` |
| Classes and Objects | `TestBottle.java`, `TestPoint.java` |
| Constructors | `TestBottle.java`, `TestPoint.java`, `Inheritance.java` |
| Encapsulation | `TestBottle.java`, `TestPoint.java`, `BankAccount.java` |
| Inheritance | `Inheritance.java`, `Shape.java`, `SavingsAcc.java` |
| `super` keyword | `Inheritance.java`, `SavingsAcc.java` |
| Method Overriding | `Shape.java` |
| Polymorphism | `Shape.java` |
| Inner Class | `Shape.java` |
| Generics | `GenericStackDemo.java` |
| ArrayList | `GenericStackDemo.java`, `stringlist.java` |
| Stack | `SearchHistory.java`, `GenericStackDemo.java` |
| Custom Exceptions | Banking package |
| Checked Exceptions | Banking package |
| Multithreading | `MultiThreadFactorial.java` |
| Runnable Interface | `RaceConditionDemo.java` |
| Shared Resources | `RaceConditionDemo.java` |
| 2D Arrays | `Matrix.java`, `matrixmultiplication.java` |
| Linear Search | `stringlinearsearch.java` |

---

# ⚙️ How to Run the Programs

## 1. Install Java

Install the Java Development Kit (JDK).

Verify your installation:

```bash
java -version
javac -version
```

## 2. Clone the Repository

```bash
git clone https://github.com/Sanhita2006/JAVA-OOPS-CODE.git
```

## 3. Open the Project

```bash
cd JAVA-OOPS-CODE
```

Open the folder in VS Code or any Java-supported IDE.

## 4. Compile and Run Individual Programs

For example, to run `Demo.java`:

```bash
javac Demo.java
java Demo
```

To run the inheritance example:

```bash
javac Inheritance.java
java Inheritance
```

To run the generic stack example:

```bash
javac GenericStackDemo.java
java GenericStackDemo
```

To run the matrix example:

```bash
javac Matrix.java
java Matrix
```

**Important:** Java is case-sensitive. The public class name and its filename must match.

## 5. Run the Banking Application

The banking application uses multiple packages, so compile it from the project root directory.

```bash
javac -d . com/bank/accounts/*.java com/bank/exception/*.java com/bank/main/*.java
```

Run the main class using its fully qualified package name:

```bash
java com.bank.main.Main
```

---

# 🗺️ Recommended Learning Roadmap

Follow this sequence to understand the concepts progressively.

```mermaid
flowchart TD
    A["Java Basics"] --> B["Classes and Objects"]
    B --> C["Constructors and Encapsulation"]
    C --> D["Inheritance"]
    D --> E["Method Overriding and Polymorphism"]
    E --> F["Generics and Collections"]
    F --> G["Stack Implementation"]
    G --> H["Exception Handling"]
    H --> I["Package-Based Banking Application"]
    I --> J["Multithreading"]
    J --> K["Runnable and Shared Resources"]
    K --> L["Arrays, Matrices and Searching"]
```

### Suggested Study Order

| Step | Topic | Programs |
|---|---|---|
| 01 | Java Fundamentals | `Demo.java` |
| 02 | Classes & Objects | `TestBottle.java`, `TestPoint.java` |
| 03 | Inheritance | `Inheritance.java` |
| 04 | Polymorphism | `Shape.java` |
| 05 | Generics | `GenericStackDemo.java` |
| 06 | Collections & Stack | `stringlist.java`, `SearchHistory.java` |
| 07 | Exception Handling | Banking package |
| 08 | Multithreading | `MultiThreadFactorial.java` |
| 09 | Runnable | `RaceConditionDemo.java` |
| 10 | Problem Solving | Matrix and String programs |

---

# 📖 How to Study Each Program

For better understanding, follow these steps while reading each Java file:

1. Read the class declaration and identify the purpose of the class.
2. Identify all instance variables and their access modifiers.
3. Understand the constructor and how objects are initialized.
4. Read each method and understand its responsibility.
5. Identify the Java concept used in the program.
6. Compile and execute the code.
7. Change input values and observe the output.
8. Try modifying the program to strengthen your understanding.

---

# 🚀 Future Learning Scope

After understanding the programs in this repository, the following concepts can be explored further:

- Abstract classes and interfaces
- Method overloading
- Static and final keywords
- Composition and aggregation
- Java packages and access modifiers
- Advanced Collections Framework
- Synchronization and thread safety
- ExecutorService and thread pools
- File handling and serialization
- JDBC and database connectivity
- Unit testing with JUnit

These are suggested future topics and are not claimed to be implemented in the current repository.

---

# 🎓 Purpose of This Repository

This repository serves as a practical Java learning collection focused on building a strong understanding of Object-Oriented Programming and core Java concepts.

Each program represents a small learning exercise, helping connect theoretical concepts with executable code.

**The goal is simple: Learn the concept → Understand the code → Execute the program → Practice independently.**

---

<p align="center">
  <b>☕ Learn Java | Understand OOP | Build Strong Programming Fundamentals</b>
</p>

<p align="center">
  Made for learning, practicing, and improving Java programming skills.
</p>
