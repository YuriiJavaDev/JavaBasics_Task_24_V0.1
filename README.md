# Cinema Access Control (JavaBasics_Task_24_V0.1)

## 📖 Description
This project simulates a cinema ticketing system. It introduces the fundamental concept of **Conditional Logic**, where the program executes different blocks of code based on a boolean condition (age verification).

The main goal of this version is to create a working prototype that handles basic logical branching before any architectural refactoring begins.

## 📋 Requirements Compliance
Task 24:
**Imagine you are writing a program for a cinema box office.**

**Requirements:**
- In the program, a variable of type `int` named `visitorAge` must be declared.
- The variable `visitorAge` must be assigned the value `17`.
- An `if-else` operator must be used to check the age.
- The condition must check if the value of `visitorAge` is less than `18`.
- If `visitorAge` is less than 18, the program should display: `"Access denied!"`.
- If `visitorAge` is not less than 18, the program should display: `"Welcome!"`.

## 🚀 Architectural Stack
- **Conditional Branching**: Implementation of the `if-else` control structure for decision making.
- **Relational Operators**: Using the `<` operator for precise numeric comparison.
- **Static Analysis Integrity**: Conscious use of static variables to meet educational task specifications.

## 🏗️ Implementation Details
- **Variable Initialization**: Explicit declaration and assignment of `visitorAge` within the main method.
- **Logic Branching**: Implementation of the access control fork based on age criteria.

## 🛠 Features
* **Decision Making**: The application demonstrates the fundamental logic of access restriction.
* **Clean Code Structure**: Clear logical blocks that are easy to read and maintain.

## 📋 Expected result
```text
Access denied!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_24_App.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_24_App: Cinema Access Control System.
 * Demonstrates basic conditional logic using if-else statements
 * to validate user age for restricted content.
 */
public class Task_24_App {
    public static void main(String[] args) {
        // Initialize the visitor's age as per task requirements
        int visitorAge = 17;

        // Conditional logic to verify age requirements
        // If the age is less than 18, access is restricted
        if (visitorAge < 18) {
            System.out.println("Access denied!");
        } else {
            System.out.println("Welcome!");
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
