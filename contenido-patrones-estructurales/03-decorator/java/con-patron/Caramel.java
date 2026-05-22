public class Caramel extends CondimentDecorator {

    public Caramel(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Caramel";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.25;
    }
}
