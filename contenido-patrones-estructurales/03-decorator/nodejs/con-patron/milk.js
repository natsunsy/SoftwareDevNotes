const CondimentDecorator = require('./condimentDecorator');

class Milk extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Milk';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.50;
    }
}

module.exports = Milk;
