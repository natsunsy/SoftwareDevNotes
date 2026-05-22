const TrafficSimulator = require('./trafficSimulator');

const count = 10000;

const simulator = new TrafficSimulator();
simulator.generateVehicles(count);

const memoryBytes = simulator.getEstimatedMemoryUsage();
const memoryMB = Math.floor(memoryBytes / (1024 * 1024));
console.log(`Memoria estimada: ~${memoryMB} MB`);
console.log(`Objetos creados: ${count}`);
