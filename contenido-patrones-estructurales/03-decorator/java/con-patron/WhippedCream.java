public class WhippedCream extends CondimentDecorator {

    public WhippedCream(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Whipped Cream";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.40;
    }
}
