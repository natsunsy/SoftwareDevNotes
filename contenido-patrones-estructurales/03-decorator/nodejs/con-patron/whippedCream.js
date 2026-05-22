const CondimentDecorator = require('./condimentDecorator');

class WhippedCream extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Whipped Cream';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.40;
    }
}

module.exports = WhippedCream;
