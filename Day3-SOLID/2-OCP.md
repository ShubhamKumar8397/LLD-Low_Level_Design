# OCP - Open Close Principle

### Definiton or Purpose of Ocp
**A software entity should be open for extension but closed for modification.**

In practical terms, you should be able to add new behavior without repeatedly changing existing, stable code

## Understand The problem First

Imagine you're building a payment system for an e-commerce application.

Initially, you support credit cards. Later, your business asks you to support UPI. Then net banking, wallets, and perhaps international payment providers.

**A beginner might write code like this:**

```java

class PaymentService {
  pay(method, amount) {
    if (method === "card") {
      console.log(`Paying ${amount} by card`);
    } else if (method === "upi") {
      console.log(`Paying ${amount} by UPI`);
    } else if (method === "wallet") {
      console.log(`Paying ${amount} by wallet`);
    }
  }
}
```


This code works today. There is nothing inherently wrong with using a conditional for a small, stable set of cases.

But imagine adding a new payment method every month. Each new method requires modifying PaymentService.

### As payment logic grows, this can lead to:
- A large conditional statement.
- Increasing complexity in one class.
- Greater risk of breaking existing payment methods.
- More regression tests required for every change.
- Difficulty giving different payment providers their own implementation.


OCP asks us to consider whether we can add new payment behavior without continually modifying the existing payment-processing logic.

## What does “open for extension” mean? (open)
It means the system has a way to introduce new behavior.

For example, you might add a new payment implementation:
- CardPayment
- UpiPayment
- WalletPayment
Each implementation knows how to process its particular payment method.

## What does “closed for modification” mean? (close)
It does not mean existing code must never change.

Bug fixes, security patches, changing requirements, and genuine improvements will still require modifications.

Instead, the principle encourages us to design stable parts of the system so that foreseeable new variations can be introduced without repeatedly rewriting those parts.

**For our payment example, the goal is that adding a new payment method should not require adding another if/else branch to the central payment-processing service.**