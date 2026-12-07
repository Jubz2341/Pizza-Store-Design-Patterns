public class Barbeque extends ToppingDecorator {
    private Pizza pizza;

    public Barbeque(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Barbeque";
    }

    @Override
    public double cost() {
        return pizza.cost() + 1.50;
    }
}