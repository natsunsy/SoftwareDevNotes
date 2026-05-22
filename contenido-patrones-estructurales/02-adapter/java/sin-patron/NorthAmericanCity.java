public class NorthAmericanCity implements City {

    private final String name;
    private final double temperature;
    private boolean hasWeatherWarning;
    private boolean postWarning;

    public NorthAmericanCity(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getTemperatureScale() {
        return "Fahrenheit";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        this.postWarning = postWarning;
    }
}
