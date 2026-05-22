const City = require('./city');

class AsianCity extends City {

    constructor(name, temperature) {
        super();
        this.name = name;
        this.temperature = temperature;
        this.hasWeatherWarning = false;
        this.postWarning = false;
    }

    getName() {
        return this.name;
    }

    getTemperature() {
        return this.temperature;
    }

    getTemperatureScale() {
        return 'Celsius';
    }

    setHasWeatherWarning(hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    setPostWarning(postWarning) {
        this.postWarning = postWarning;
    }
}

module.exports = AsianCity;
