const City = require('./city');
const AsianCity = require('./asianCity');

class Adapter extends City {

    constructor(asianCity) {
        super();
        this.asianCity = asianCity;
    }

    getName() {
        return this.asianCity.getName();
    }

    getTemperature() {
        return (this.asianCity.getTemperature() * 9.0 / 5.0) + 32.0;
    }

    getTemperatureScale() {
        return 'Fahrenheit';
    }

    setHasWeatherWarning(hasWarning) {
        this.asianCity.setHasWeatherWarning(hasWarning);
    }

    setPostWarning(postWarning) {
        this.asianCity.setPostWarning(postWarning);
    }
}

module.exports = Adapter;
