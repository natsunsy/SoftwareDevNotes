public class Client {

    public static void main(String[] args) {
        int count = 10000;

        TrafficSimulator simulator = new TrafficSimulator();
        simulator.generateVehicles(count);
        simulator.displaySample(5);
        simulator.printStats();
    }
}
