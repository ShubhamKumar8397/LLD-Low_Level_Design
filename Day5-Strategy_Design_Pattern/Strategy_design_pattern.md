# Why Strategy Design Pattern 
First Understand The Problem of inheritance ...

<img src="../Z-DocumentsFoder/straegy design pattern/vehicle_multiple_inheritance_uml.svg" alt="Vehicle inheritance">

We use compostion over inheritance .. because for every different condition we have to make different classes .. too many classes .. every object have copy paste code more

- We are building an automobile application in which different vehicles have different capabilities.

- Different vehicles implement these behaviors differently.

### Problem 1: Code duplication

Both Airplane and Helicopter cant drive ..but we have to duplicate code drive in each .. this increase code duplication

```java
class Airplane extends Vehicle {
    @Override
    public void drive() { System.out.println("Vehicle is not Driving"); }   // duplicated
    @Override
    public void fly()   { System.out.println("Vehicle capable Fly With wings"); }
}

class Helicopter extends Vehicle {
    @Override
    public void drive() { System.out.println("Vehicle is not Driving"); }   // duplicated
    @Override
    public void fly()   { System.out.println("vehicle capable Fly with fan at head"); }
}
```

### Problem 2: Class Explosion

Three Behavior - Each behavior have different implementations
| Behavior | Implementations |
| :--- | :--- |
| Driving | Driving, NonDriving |
| Flying | Wings, Fan, NonFlying |
| Fueling | Petrol, Charging |

The number of possible combinations is:
2 * 3 * 2 = 12

This leads to **Class Explosion**.

### Inheritance-based Design
* **Automobile** (Base Class)
  * `PetrolCar`
  * `ElectricCar`
  * `Airplane`
  * `Helicopter`
  * `ElectricDrone`
  * `FlyingElectricCar`

**Each new combination may require another subclass.**

```
Automobile (Base Class)
├── PetrolCar           (Driving + NonFlying + Petrol)
├── ElectricCar         (Driving + NonFlying + Charging)
├── Airplane            (NonDriving + Wings + Petrol)
├── Helicopter          (NonDriving + Fan + Petrol)
├── ElectricDrone       (NonDriving + Fan + Charging)
└── FlyingElectricCar   (Driving + Wings/Fan + Charging)
```

### Problem 3: Tight coupling and rigid hierarchy

```
# its not valid in java

class FlyingElectricCar extends ElectricCar, Airplane {
}
```

For example:
- Charging doesn't necessarily belong only to ElectricCar.
- Flying doesn't necessarily belong only to Airplane.
- Driving doesn't necessarily belong only to PetrolCar.

### Problem 4: Changes in parent classes affect child classes

# How does Composition solve these problems?
### Shifting from Inheritance to Composition

Instead of saying:
* `ElectricCar` **IS-A** `Automobile`
* `Airplane` **IS-A** `Automobile`
* `Helicopter` **IS-A** `Automobile`

And trying to inherit every behavior through rigid parent classes, we shift our mindset to:

> A `Vehicle` **HAS-A** driving behavior, **HAS-A** flying behavior, and **HAS-A** fueling behavior.

* **Independent Objects:** Each behavior is encapsulated into its own separate, reusable class.
* **Composition:** Building complex objects by combining these independent behavior objects rather than inheriting from a giant class hierarchy.

<img src="../Z-DocumentsFoder/straegy design pattern/vehicle_strategy_uml.svg" alt="Vehicle inheritance">

### 7. Inheritance vs Composition: Final Comparison for Notes

| Basis | Inheritance | Composition + Strategy |
| :--- | :--- | :--- |
| **Relationship** | IS-A | HAS-A |
| **Reusability** | Through parent classes | Through behavior objects |
| **Flexibility** | Relatively rigid | Flexible |
| **Code duplication** | Can occur when overriding similar behavior | Avoided through shared strategies |
| **Runtime changes** | Generally not possible by changing the object's class | Strategies can be replaced |
| **Class explosion** | Possible with many behavior combinations | Avoids combination-specific subclasses |
| **Coupling** | Child depends on parent hierarchy | Context depends on abstractions |
| **Best suited for** | Stable IS-A relationships | Interchangeable behaviors |
