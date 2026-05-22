const CondimentDecorator = require('./condimentDecorator');

class Caramel extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Caramel';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.25;
    }
}

module.exports = Caramel;
