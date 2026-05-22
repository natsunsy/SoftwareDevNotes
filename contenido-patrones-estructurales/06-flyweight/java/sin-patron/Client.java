public class Client {

    public static void main(String[] args) {
        int count = 10000;

        TrafficSimulator simulator = new TrafficSimulator();
        simulator.generateVehicles(count);

        long memoryBytes = simulator.getEstimatedMemoryUsage();
        long memoryMB = memoryBytes / (1024 * 1024);
        System.out.println("Memoria estimada: ~" + memoryMB + " MB");
        System.out.println("Objetos creados: " + count);
    }
}
