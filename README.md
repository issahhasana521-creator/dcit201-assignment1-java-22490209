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

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

**Explanation:** The `final` keyword prevents subclasses from overriding the method. This protects the original implementation in the parent class.

## AI Use

AI assistance was used for explanations, debugging guidance, and understanding Java concepts during the assignment.

## Question 3 – Polymorphism
Implemented in the `q3-polymorphism` folder.

### Classes and Responsibilities

- **Employee:** The parent class containing employee details, monthly salary, pay calculation and role.
- **HourlyEmployee:** Calculates normal pay for the first 160 hours and overtime pay at 1.5 times the hourly rate.
- **CommissionEmployee:** Calculates pay using base salary plus commission earned from sales.
- **Intern:** Receives a fixed stipend of GHS 1,200.
- **Payroll:** Calculates total payroll, bonuses and employee descriptions.
- **PayrollTest:** Tests all employee types using a single `Employee[]` array.

### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The two overloaded methods are:

- `calculateBonus(Employee e)` – calculates a default 10% bonus.
- `calculateBonus(Employee e, double percent)` – calculates a bonus using a specified percentage.

The compiler determines which method to call based on the arguments supplied.

### Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses.

`HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`. `Intern` overrides `getRole()`.

The `Employee[]` array can hold different employee objects. When `toString()` calls `getRole()` and `calculatePay()`, Java uses the actual object's overridden methods.

This is why each employee displays the correct role and pay even though the array type is `Employee[]`.

### Testing Results

The program successfully calculated:

- Total payroll: GHS 14,950.00
- Default bonus (10%): GHS 500.00
- Custom bonus (15%): GHS 750.00

The program also correctly described hourly employees by hours worked and commission employees by sales total.
## Question 4 – Abstraction (Student Notification Service)

### Classes and Responsibilities

- **Notification:** An abstract parent class containing private final recipient and message fields, getters, abstract methods and a final `send()` method.
- **Schedulable:** An interface defining the `schedule(String dateTime)` method.
- **SmsNotification:** Extends Notification, implements Schedulable, validates 10-digit phone numbers beginning with 0 and charges GHS 0.05 per 160 characters or part thereof.
- **EmailNotification:** Extends Notification, implements Schedulable, validates email addresses and has no sending cost.
- **PushNotification:** Extends Notification, validates device tokens beginning with `tok_` and has no sending cost.
- **NotificationService:** Stores notifications in a `List<Notification>`, sends all notifications, calculates total cost and schedules valid notifications that implement Schedulable.
- **NotificationTest:** Tests all notification types, invalid recipients, long SMS messages, sending and scheduling.

### Abstract Class Experiment

I attempted to instantiate the abstract Notification class directly using:

```java
Notification notification =
        new Notification("0241234567", "Test message");
```

The compiler produced this error:

```text
AbstractExperiment.java:6: error: Notification is abstract; cannot be instantiated
                new Notification("0241234567", "Test message");
                ^
1 error
```

This demonstrates that an abstract class cannot be instantiated directly. It is designed to provide a common structure for subclasses such as SmsNotification, EmailNotification and PushNotification.

### Why Notification is an Abstract Class and Schedulable is an Interface

Notification is an abstract class because all notification types share common properties and behaviour, including the recipient, message and send method. It also declares abstract methods that each subclass must implement differently.

Schedulable is an interface because it defines a capability that certain notification classes can provide. SMS and email notifications can be scheduled, while push notifications cannot. An interface allows classes to implement this capability without forcing every notification type to support scheduling.

### Testing Results

All seven Java files compiled and ran successfully.

| Test | Result |
|---|---|
| Valid SMS | Passed |
| SMS longer than 160 characters | Passed |
| Valid email | Passed |
| Valid push notification | Passed |
| Invalid recipient | Correctly rejected |
| Total notification cost | GHS 0.10 |
| SMS scheduling | Passed |
| Email scheduling | Passed |
| Push scheduling | Correctly excluded |

**Total notification cost:** GHS 0.10.