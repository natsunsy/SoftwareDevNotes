const Vehicle = require('./vehicle');

class Truck extends Vehicle {
    constructor() {
        super();
        this.type = 'Truck';
        this.color = 'Blue';
        Object.freeze(this);
    }

    getType() {
        return this.type;
    }

    display(latitude, longitude) {
        console.log(`[${this.type} | ${this.color}] ubicado en (` +
                    `${latitude.toFixed(4)}, ${longitude.toFixed(4)})`);
    }
}

module.exports = Truck;
