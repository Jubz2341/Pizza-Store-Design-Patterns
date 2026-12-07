public class PizzaStore {
    public static void main(String[] args) {

    // Thick crust pizza with mushroom
        Pizza A = new Mushroom(new ThickCrustPizza());
        printPizza(A);

    // Thin crust pizza with mushroom and olive
       Pizza B = new Olive (new Mushroom(new ThinCrustPizza()));
       printPizza(B);
       
    //  Thin crust pizza with mushroom, barbeque and jalapeno
        Pizza C = new Jalapeno(new Barbeque(new Mushroom(new ThinCrustPizza())));
        printPizza(C);

    //  Thick crust with all 5 toppings
        Pizza D = new Cheese(new Jalapeno(new Barbeque(new Olive(new Mushroom(new ThickCrustPizza())))));
        printPizza(D);
     
System.out.println("------- Order Loading --------");
        PizzaOrder order1 = new ThickMushroomPizzaOrder();
        PizzaOrder order2 = new ThinMushroomOlivePizzaOrder();
        PizzaOrder order3 = new ThinMushroomBarbequeJalapenoPizzaOrder();
        PizzaOrder order4 = new Thickwith5ToppingPizzaOrder();

        order1.preparePizza();
        order2.preparePizza();
        order3.preparePizza();
        order4.preparePizza();
    }
       private static void printPizza(Pizza pizza) {
        System.out.printf("- %s; cost: $%.2f%n", pizza.getDescription(), pizza.cost());
        System.out.println();
    }
}
