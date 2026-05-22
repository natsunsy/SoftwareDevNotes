class WeatherWarnings {

    static MAX_TEMPERATURE = 100.0;

    postWarning(city) {
        const temperature = city.getTemperature();
        if (temperature > WeatherWarnings.MAX_TEMPERATURE) {
            console.log(`*** ALERT *** Heat warning for ${city.getName()}`);
            console.log(`    Temperature: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            console.log(`Temperature in ${city.getName()} is within normal range.`);
            console.log(`    Current: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}

module.exports = WeatherWarnings;
