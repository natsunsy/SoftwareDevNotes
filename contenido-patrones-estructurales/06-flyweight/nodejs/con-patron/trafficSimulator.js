const VehicleFactory = require('./vehicleFactory');

class TrafficSimulator {
    constructor() {
        this.factory = new VehicleFactory();
        this.assignments = [];
    }

    generateVehicles(count) {
        for (let i = 0; i < count; i++) {
            const type = (i % 2 === 0) ? 'Car' : 'Truck';
            const lat = Math.random() * 180 - 90;
            const lon = Math.random() * 360 - 180;

            const vehicle = this.factory.getVehicle(type);
            this.assignments.push({ vehicle, lat, lon });
        }
        console.log(`\nAsignaciones creadas: ${count}`);
    }

    displaySample(n) {
        console.log(`\n--- Muestra de ${n} vehiculos ---`);
        const limit = Math.min(n, this.assignments.length);
        for (let i = 0; i < limit; i++) {
            const a = this.assignments[i];
            a.vehicle.display(a.lat, a.lon);
        }
    }

    printStats() {
        console.log('\n--- Estadisticas ---');
        console.log(`Asignaciones logicas: ${this.assignments.length}`);
        console.log(`Objetos flyweight creados: ${this.factory.getCacheSize()}`);
        const logicalMemory = this.assignments.length * 64;
        const actualMemory = this.factory.getCacheSize() * 64;
        console.log(`Memoria SIN Flyweight (estimada): ~${Math.floor(logicalMemory / (1024 * 1024))} MB`);
        console.log(`Memoria CON Flyweight (estimada): ~${Math.floor(actualMemory / 1024)} KB`);
        const savings = 100 - (actualMemory * 100 / logicalMemory);
        console.log(`Ahorro de memoria: ~${savings.toFixed(2)}%`);
    }
}

module.exports = TrafficSimulator;
