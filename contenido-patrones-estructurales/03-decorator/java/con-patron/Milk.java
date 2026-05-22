public class Milk extends CondimentDecorator {

    public Milk(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Milk";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.50;
    }
}
