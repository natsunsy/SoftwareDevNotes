public class HouseBlendWithMilk implements Beverage {

    @Override
    public String getDescription() {
        return "House Blend + Milk";
    }

    @Override
    public double getCost() {
        return 1.50 + 0.50;
    }
}
