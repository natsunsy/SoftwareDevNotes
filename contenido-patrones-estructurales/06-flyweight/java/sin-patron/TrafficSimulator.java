import java.util.ArrayList;
import java.util.List;

public class TrafficSimulator {

    private List<Vehicle> vehicles = new ArrayList<>();

    public void generateVehicles(int count) {
        for (int i = 0; i < count; i++) {
            String type = (i % 2 == 0) ? "Car" : "Truck";
            String color = (i % 2 == 0) ? "Red" : "Blue";
            double lat = Math.random() * 180 - 90;
            double lon = Math.random() * 360 - 180;
            vehicles.add(new Vehicle(type, color, lat, lon));
        }
        System.out.println("Creados " + count + " vehiculos (cada uno es un objeto independiente)");
    }

    public long getEstimatedMemoryUsage() {
        return vehicles.size() * 64L;
    }
}
