# DCIT 201 Assignment 1 – Java

**Course:** DCIT 201 – Programming I  
**Assignment:** Assignment 1 – OOP Principles in Java  
**Student Name:** Issah Hasana  
**Student ID:** 22490209

## Question 1 – Encapsulation

Implemented in the `q1-encapsulation` folder.

## Question 2 – Inheritance

Implemented in the `q2-inheritance` folder.

### Class Hierarchy

```text
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Description

- **Vehicle:** The parent class containing shared vehicle information and fare calculation.
- **Trotro:** Inherits from Vehicle and calculates fares using its own rate.
- **Taxi:** Inherits from Vehicle, has a fixed capacity of four, and applies an additional charge for air conditioning.
- **IntercityBus:** Inherits from Vehicle and stores the bus company.
- **VipBus:** Inherits from IntercityBus, adds Wi-Fi information, and applies a 1.5 multiplier to the inherited fare.

### Final Method Experiment

The `getRegistrationNumber()` method in `Vehicle` is declared `final`.

Attempting to override it in `Taxi` produces a compiler error because Java does not allow a subclass to override a final method.

**Compiler error:** [Paste the exact compiler error after performing the experiment.]

**Explanation:** The `final` keyword prevents subclasses from overriding the method. This protects the original implementation in the parent class.

## AI Use

AI assistance was used for explanations, debugging guidance, and understanding Java concepts during the assignment.