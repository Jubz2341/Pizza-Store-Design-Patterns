public class ThinMushroomBarbequeJalapenoPizzaOrder extends PizzaOrder {

    @Override
    public Pizza createPizza() {
        return new Jalapeno(new Barbeque(new Mushroom(new ThinCrustPizza())));
    }

    @Override
    public String getOrder() {
        return "Thin crust pizza with mushroom, barbeque and jalapeno";
    }

    @Override
    boolean customerWantsDelivery() {
        return false;
    }
}
