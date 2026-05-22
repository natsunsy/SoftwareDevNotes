public class Car implements Vehicle {

    private final String type;
    private final String color;

    public Car() {
        this.type = "Car";
        this.color = "Red";
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void display(double latitude, double longitude) {
        System.out.println("[" + type + " | " + color + "] ubicado en (" +
                           String.format("%.4f", latitude) + ", " +
                           String.format("%.4f", longitude) + ")");
    }

    public String getColor() {
        return color;
    }
}
