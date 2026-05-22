public class Mocha extends CondimentDecorator {

    public Mocha(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Mocha";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.30;
    }
}
