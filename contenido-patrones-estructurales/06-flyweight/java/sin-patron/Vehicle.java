public class Vehicle {

    private String type;
    private String color;
    private double latitude;
    private double longitude;

    public Vehicle(String type, String color, double latitude, double longitude) {
        this.type = type;
        this.color = color;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getType() { return type; }
    public String getColor() { return color; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    public void setLocation(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
