class CPU {
    start() {
        console.log('CPU iniciada.');
    }

    executeBootLoader() {
        console.log('Boot loader ejecutado.');
    }

    shutdown() {
        console.log('CPU detenida.');
    }
}

module.exports = CPU;
