const CondimentDecorator = require('./condimentDecorator');

class Mocha extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Mocha';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.30;
    }
}

module.exports = Mocha;
