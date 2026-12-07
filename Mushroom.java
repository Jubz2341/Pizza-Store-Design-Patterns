public class Mushroom extends ToppingDecorator {
    private Pizza pizza;

    public Mushroom(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
         String base = pizza.getDescription();
        if (base.contains("with")) {
            return base + ", Mushroom";
        }
        return base + " with Mushroom";
    }

    @Override
    public double cost() {
        return pizza.cost() + 0.50;
    }
}