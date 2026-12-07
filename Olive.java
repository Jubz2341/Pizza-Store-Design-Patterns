public class Olive extends ToppingDecorator {
    private Pizza pizza;

    public Olive(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", olive";
    }

    @Override
    public double cost() {
        return pizza.cost() + 0.70;
    }
}