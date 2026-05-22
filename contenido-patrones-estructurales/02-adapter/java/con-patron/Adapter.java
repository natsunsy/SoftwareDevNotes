public class Adapter implements City {

    private final AsianCity asianCity;

    public Adapter(AsianCity asianCity) {
        this.asianCity = asianCity;
    }

    @Override
    public String getName() {
        return asianCity.getName();
    }

    @Override
    public double getTemperature() {
        return (asianCity.getTemperature() * 9.0 / 5.0) + 32.0;
    }

    @Override
    public String getTemperatureScale() {
        return "Fahrenheit";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        asianCity.setHasWeatherWarning(hasWarning);
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        asianCity.setPostWarning(postWarning);
    }
}
