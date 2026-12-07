public class ThickMushroomPizzaOrder extends PizzaOrder {

    @Override
    public Pizza createPizza() {
        return new Mushroom(new ThickCrustPizza());
    }

    @Override
    public String getOrder() {
        return "Thick crust pizza with mushroom";
    }

    @Override
    boolean customerWantsDelivery() {
        return true;
    }
}
