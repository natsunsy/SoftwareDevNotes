class Vehicle {
    getType() {
        throw new Error('Method getType() must be implemented');
    }

    display(latitude, longitude) {
        throw new Error('Method display() must be implemented');
    }
}

module.exports = Vehicle;
