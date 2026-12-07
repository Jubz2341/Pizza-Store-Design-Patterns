public abstract class PizzaOrder {

public final void preparePizza() {
        takeOrder();
        Pizza pizza = createPizza();
        bake(pizza);
        cut(pizza);
        box(pizza);
        if (customerWantsDelivery()) { // hook
            deliver(pizza);
        }
        System.out.println();
    }

abstract Pizza createPizza();
abstract String getOrder();

void takeOrder() {
        System.out.println("Order for: " + getOrder());
    }

void bake(Pizza pizza) {
        System.out.println("Baking: " + pizza.getDescription());
    }

void cut(Pizza pizza) {
        System.out.println("Cutting the pizza into slices.");
    }

void box(Pizza pizza) {
        System.out.println("Pizza is ready.");
        System.out.printf("Total Cost: $%.2f%n", pizza.cost());
    }

void deliver(Pizza pizza) {
        System.out.println("This pizza is being delivered to the customer.");
    }

boolean customerWantsDelivery() {
    return true;
    }

}