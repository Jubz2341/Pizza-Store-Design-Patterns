# Pizza Ordering System

A Java application demonstrating how reusable software design patterns can support customizable pizza orders, flexible toppings and automatic price calculation.

## Features

- Thick- and thin-crust pizza bases.
- Five toppings: mushroom, olive, cheese, jalapeño and barbeque.
- Dynamic total cost and description for each combination.
- Structured pizza preparation for predefined order configurations.

## Design patterns

| Pattern | Purpose |
| --- | --- |
| Decorator | Adds toppings to a pizza without changing the original crust class. |
| Template Method | Defines a shared preparation workflow while allowing steps to vary by order type. |

## Key classes

- [Pizza](Pizza.java), [ThickCrustPizza](ThickCrustPizza.java), [ThinCrustPizza](ThinCrustPizza.java): base pizza model.
- [ToppingDecorator](ToppingDecorator.java) and topping classes: reusable customization.
- [PizzaOrder](PizzaOrder.java) and order subclasses: pizza preparation workflow.
- [PizzaStore](PizzaStore.java): runnable demonstration.

## Build and run

Requires a Java Development Kit (JDK).

```bash
javac *.java
java PizzaStore
```

The program prints four pizza descriptions and costs, then demonstrates preparation for the corresponding order types.

## Why this design matters

Adding a topping does not require defining a separate pizza class for every possible combination. This is a practical example of composition, extensibility and separation of responsibilities.


## Demo screenshot

Example pizza orders, topping combinations, prices and preparation workflow.

![Pizza Store execution output](09-Pizza-Store-Design-Patterns.webp)
