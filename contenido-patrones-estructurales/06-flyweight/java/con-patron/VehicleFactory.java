import java.util.HashMap;
import java.util.Map;

public class VehicleFactory {

    private static final Map<String, Vehicle> cache = new HashMap<>();

    public static Vehicle getVehicle(String type) {
        Vehicle vehicle = cache.get(type);

        if (vehicle == null) {
            switch (type) {
                case "Car":
                    vehicle = new Car();
                    break;
                case "Truck":
                    vehicle = new Truck();
                    break;
                default:
                    throw new IllegalArgumentException("Tipo de vehiculo desconocido: " + type);
            }
            cache.put(type, vehicle);
            System.out.println("[Factory] Nuevo flyweight creado: " + type);
        } else {
            System.out.println("[Factory] Flyweight reutilizado: " + type);
        }

        return vehicle;
    }

    public static int getCacheSize() {
        return cache.size();
    }
}
