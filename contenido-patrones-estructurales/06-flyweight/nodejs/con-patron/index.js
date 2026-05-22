const TrafficSimulator = require('./trafficSimulator');

const count = 10000;

const simulator = new TrafficSimulator();
simulator.generateVehicles(count);
simulator.displaySample(5);
simulator.printStats();
