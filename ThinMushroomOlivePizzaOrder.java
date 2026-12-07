public class ThinMushroomOlivePizzaOrder extends PizzaOrder {

    @Override
    public Pizza createPizza() {
        return new Olive(new Mushroom(new ThinCrustPizza()));
    }

    @Override
    public String getOrder() {
        return "Thin crust pizza with mushroom and olive";
    }

    @Override
    boolean customerWantsDelivery() {
        return true;
    }
}
