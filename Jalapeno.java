public class Jalapeno extends ToppingDecorator {
    private Pizza pizza;

    public Jalapeno(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", jalapeno";
    }

    @Override
    public double cost() {
        return pizza.cost() + 1.00;
    }
}