public class Thickwith5ToppingPizzaOrder extends PizzaOrder {

    @Override
    public Pizza createPizza() {
        return new Cheese(new Jalapeno(new Barbeque(new Olive(new Mushroom(new ThickCrustPizza())))));
    }

    @Override
    public String getOrder() {
        return "Thick crust pizza with all five toppings";
    }
    
    @Override
    boolean customerWantsDelivery() {
        return false;
    }
}
