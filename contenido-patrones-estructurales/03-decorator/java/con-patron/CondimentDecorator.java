public abstract class CondimentDecorator implements Beverage {

    protected final Beverage wrappedObj;

    public CondimentDecorator(Beverage wrappedObj) {
        this.wrappedObj = wrappedObj;
    }
}
