import java.util.ArrayList;
import java.util.List;

public class TrafficSimulator {

    private final List<VehicleAssignment> assignments = new ArrayList<>();

    static class VehicleAssignment {
        Vehicle vehicle;
        double latitude;
        double longitude;

        VehicleAssignment(Vehicle vehicle, double latitude, double longitude) {
            this.vehicle = vehicle;
            this.latitude = latitude;
            this.longitude = longitude;
        }
    }

    public void generateVehicles(int count) {
        for (int i = 0; i < count; i++) {
            String type = (i % 2 == 0) ? "Car" : "Truck";
            double lat = Math.random() * 180 - 90;
            double lon = Math.random() * 360 - 180;

            Vehicle vehicle = VehicleFactory.getVehicle(type);
            assignments.add(new VehicleAssignment(vehicle, lat, lon));
        }
        System.out.println("\nAsignaciones creadas: " + count);
    }

    public void displaySample(int n) {
        System.out.println("\n--- Muestra de " + n + " vehiculos ---");
        int limit = Math.min(n, assignments.size());
        for (int i = 0; i < limit; i++) {
            VehicleAssignment a = assignments.get(i);
            a.vehicle.display(a.latitude, a.longitude);
        }
    }

    public void printStats() {
        System.out.println("\n--- Estadisticas ---");
        System.out.println("Asignaciones logicas: " + assignments.size());
        System.out.println("Objetos flyweight creados: " + VehicleFactory.getCacheSize());
        long logicalMemory = assignments.size() * 64L;
        long actualMemory = VehicleFactory.getCacheSize() * 64L;
        System.out.println("Memoria SIN Flyweight (estimada): ~" +
                           (logicalMemory / (1024 * 1024)) + " MB");
        System.out.println("Memoria CON Flyweight (estimada): ~" +
                           (actualMemory / 1024) + " KB");
        double savings = 100.0 - (actualMemory * 100.0 / logicalMemory);
        System.out.println("Ahorro de memoria: ~" + String.format("%.2f", savings) + "%");
    }
}
