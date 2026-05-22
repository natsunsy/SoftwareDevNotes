public class WeatherWarnings {

    private static final double MAX_TEMPERATURE = 100.0;

    public void postWarning(City city) {
        double temperature = city.getTemperature();
        if (temperature > MAX_TEMPERATURE) {
            System.out.println("*** ALERT *** Heat warning for " + city.getName());
            System.out.println("    Temperature: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            System.out.println("Temperature in " + city.getName() +
                               " is within normal range.");
            System.out.println("    Current: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}
