public interface City {

    String getName();

    double getTemperature();

    String getTemperatureScale();

    void setHasWeatherWarning(boolean hasWarning);

    void setPostWarning(boolean postWarning);
}
