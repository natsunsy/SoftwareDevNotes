public class EspressoWithMilkAndMocha implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso + Milk + Mocha";
    }

    @Override
    public double getCost() {
        return 2.00 + 0.50 + 0.30;
    }
}
