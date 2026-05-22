public class Truck implements Vehicle {

    private final String type;
    private final String color;

    public Truck() {
        this.type = "Truck";
        this.color = "Blue";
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
