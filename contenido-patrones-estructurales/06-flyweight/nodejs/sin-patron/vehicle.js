class Vehicle {
    constructor(type, color, latitude, longitude) {
        this.type = type;
        this.color = color;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    getType() { return this.type; }
    getColor() { return this.color; }
    getLatitude() { return this.latitude; }
    getLongitude() { return this.longitude; }

    setLocation(latitude, longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}

module.exports = Vehicle;
