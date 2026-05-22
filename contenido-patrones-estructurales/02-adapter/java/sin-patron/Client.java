public class Client {

    public static void main(String[] args) {
        WeatherWarnings weatherWarnings = new WeatherWarnings();

        NorthAmericanCity chicago = new NorthAmericanCity("Chicago", 105.0);
        AsianCity tokyo = new AsianCity("Tokyo", 40.0);

        System.out.println("=== Weather Warning System ===\n");

        System.out.println("[1] Processing North American city:");
        weatherWarnings.postWarning(chicago);

        System.out.println("\n[2] Processing Asian city:");
        weatherWarnings.postWarning(tokyo);
        // PROBLEM: Tokyo returns 40 (Celsius), but WeatherWarnings expects Fahrenheit.
        // 40 < 100, so NO warning is posted.
        // However, 40 C = 104 F, which SHOULD trigger a warning!
    }
}
