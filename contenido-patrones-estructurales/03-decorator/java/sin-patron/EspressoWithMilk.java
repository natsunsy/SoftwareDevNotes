public class EspressoWithMilk implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso + Milk";
    }

    @Override
    public double getCost() {
        return 2.00 + 0.50;
    }
}
