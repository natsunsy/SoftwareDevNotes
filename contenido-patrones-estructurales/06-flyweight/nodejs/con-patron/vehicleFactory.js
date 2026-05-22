const Car = require('./car');
const Truck = require('./truck');

class VehicleFactory {
    constructor() {
        this.cache = new Map();
    }

    getVehicle(type) {
        let vehicle = this.cache.get(type);

        if (!vehicle) {
            switch (type) {
                case 'Car':
                    vehicle = new Car();
                    break;
                case 'Truck':
                    vehicle = new Truck();
                    break;
                default:
                    throw new Error(`Tipo de vehiculo desconocido: ${type}`);
            }
            this.cache.set(type, vehicle);
            console.log(`[Factory] Nuevo flyweight creado: ${type}`);
        } else {
            console.log(`[Factory] Flyweight reutilizado: ${type}`);
        }

        return vehicle;
    }

    getCacheSize() {
        return this.cache.size;
    }
}

module.exports = VehicleFactory;
