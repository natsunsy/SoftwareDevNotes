const Vehicle = require('./vehicle');

class TrafficSimulator {
    constructor() {
        this.vehicles = [];
    }

    generateVehicles(count) {
        for (let i = 0; i < count; i++) {
            const type = (i % 2 === 0) ? 'Car' : 'Truck';
            const color = (i % 2 === 0) ? 'Red' : 'Blue';
            const lat = Math.random() * 180 - 90;
            const lon = Math.random() * 360 - 180;
            this.vehicles.push(new Vehicle(type, color, lat, lon));
        }
        console.log(`Creados ${count} vehiculos (cada uno es un objeto independiente)`);
    }

    getEstimatedMemoryUsage() {
        return this.vehicles.length * 64;
    }
}

module.exports = TrafficSimulator;
