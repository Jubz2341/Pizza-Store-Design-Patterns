public class ThickCrustPizza extends Pizza {

    public ThickCrustPizza() {
        description = "Thick crust pizza";
    }

    @Override
    public double cost() {
        return 8.00;
    }
}