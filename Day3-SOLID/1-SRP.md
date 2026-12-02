# SRP - Single Responsiblity Principle


Imagine you are building an e-commerce backend.

Your application needs to:
- Calculate an order's total.
- Save the order to a database.
- Send an order confirmation email.
- Generate an invoice.
A beginner might put all four responsibilities into one class called Order.


**If one part of the business changes, how many unrelated parts of my code will I need to modify?**

### Definition
**A module should have one, and only one, reason to change.**

Here, a module could be a class, function, component, or other unit of code.


```java

class Order {
    private final double amount;

    public Order(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}

class OrderCalculator {
    public double calculateTotal(Order order) {
        return order.getAmount() * 1.18;
    }
}

class OrderRepository {
    public void save(Order order) {
        System.out.println("Saving order to database");
    }
}

class EmailService {
    public void sendConfirmation(Order order) {
        System.out.println("Sending confirmation email");
    }
}

class InvoiceGenerator {
    public void generate(Order order) {
        System.out.println("Generating invoice");
    }
}
```
**If we put all the methods in a class then change in one methods force to change in Whole class**


### Whats Improved by SRP
- Maintainability: Changes are easier to locate.
- Testability: You can test total calculations without connecting to a database or email provider.
- Reuse: Other application components can reuse the invoice generator.
- Reduced accidental coupling: Changes in email delivery need not modify order calculations.
- Clearer ownership: Engineers can understand where a particular behavior belongs.

### What did we pay for these improvements?

- More classes and files.
- More coordination between components.
- Potentially more interfaces and configuration as the system grows.
- A risk of overengineering if we split trivial code without a meaningful reason.
SRP is not a competition to create the maximum number of classes. The goal is to make change safer and more understandable.

> [!NOTE]
> SRP is not a competition to create the maximum number of classes. The goal is to make change safer and more understandable.   

## Learn the two concepts that make SRP practical
- Cohesion
- Coupling

### Cohesion
Cohesion measures how closely the responsibilities within a module belong together.

Cohesion mtlb ... jaise konse methods jo closely similar  se haii kam alag alag hi krte haii .. unko ek class mein do .. like calculate subtoal  and calculate total after discount .. we can take these in one class .. that cohesion

- **High cohesion:** A class's methods work together toward one well-defined purpose.
- **Low cohesion:** A class contains unrelated operations merely because they happen to be used by the same application feature.

### Coupling
Coupling describes how much one component depends on other components.
- **High coupling:** A change in one component frequently forces changes in others.
- **Lower coupling:** Components can evolve more independently through clear boundaries.


# Five common SRP violations


## Violation 1: The God class

One class handles user registration, authentication, reporting, billing, notifications, and database operations.

**Fix:** Extract components around coherent business capabilities and meaningful change boundaries.


## Violation 2: Business logic mixed with infrastructure

A discount-calculation method directly queries a database and sends an HTTP request.

Fix: Keep pricing rules separate from data access and network communication.

## Violation 3: Unrelated change requests

A single class changes whenever the finance, marketing, and infrastructure teams update their respective requirements.

Fix: Investigate whether these changes belong to distinct responsibilities.

## Violation 4: Excessive fragmentation

A simple operation is split into many classes that add no meaningful boundary or independent behavior.

Fix: Keep closely related behavior together until separation provides a concrete benefit.


## Violation 5: Infrastructure concerns scattered throughout business logic

Every business method independently handles logging formats, retries, HTTP status codes, and connection management.

Fix: Centralize cross-cutting infrastructure behavior where appropriate, using middleware, decorators, interceptors, or adapters.

**These are warning signs, not automatic proof of an SRP violation. Always examine the actual reasons for change.**


# SRP and production architecture
**SRP operates at multiple levels. It is not restricted to classes.**

## Function level
**A function should have a clear purpose. Avoid combining input parsing, business decisions, database writes, and unrelated formatting in one sprawling function.**

## Class level
**A class should own a coherent set of responsibilities. For example, a pricing policy should not need to know how an email provider authenticates.**

## Module level
**Group related code into modules such as billing, catalog, identity, or notifications. Avoid making every module depend on every other module.**

## Service level
**A service should have a coherent business purpose and operational boundary. Separate deployment is justified by needs such as independent scaling, ownership, or reliability—not by SRP alone.**