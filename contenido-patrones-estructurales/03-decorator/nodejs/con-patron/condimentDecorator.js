const Beverage = require('./beverage');

class CondimentDecorator extends Beverage {

    constructor(wrappedObj) {
        super();
        this.wrappedObj = wrappedObj;
    }
}

module.exports = CondimentDecorator;
