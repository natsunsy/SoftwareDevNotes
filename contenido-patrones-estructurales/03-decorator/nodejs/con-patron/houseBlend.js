const Beverage = require('./beverage');

class HouseBlend extends Beverage {

    getDescription() {
        return 'House Blend';
    }

    getCost() {
        return 1.50;
    }
}

module.exports = HouseBlend;
