public class Client {

    public static void main(String[] args) {
        WeatherWarnings weatherWarnings = new WeatherWarnings();

        NorthAmericanCity chicago = new NorthAmericanCity("Chicago", 105.0);
        AsianCity tokyo = new AsianCity("Tokyo", 40.0);
        Adapter tokyoAdapter = new Adapter(tokyo);

        System.out.println("=== Weather Warning System (with Adapter) ===\n");

        System.out.println("[1] Processing North American city:");
        weatherWarnings.postWarning(chicago);

        System.out.println("\n[2] Processing Asian city via Adapter:");
        weatherWarnings.postWarning(tokyoAdapter);
        // 40 C is converted to 104 F. 104 > 100, so warning IS correctly posted.
    }
}
