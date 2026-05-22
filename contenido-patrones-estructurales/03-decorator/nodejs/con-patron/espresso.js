const Beverage = require('./beverage');

class Espresso extends Beverage {

    getDescription() {
        return 'Espresso';
    }

    getCost() {
        return 2.00;
    }
}

module.exports = Espresso;
