const Espresso = require('./espresso');
const HouseBlend = require('./houseBlend');
const Milk = require('./milk');
const Mocha = require('./mocha');
const WhippedCream = require('./whippedCream');
const Caramel = require('./caramel');

function printOrder(beverage) {
    console.log(`${beverage.getDescription()} : $${beverage.getCost().toFixed(2)}`);
}

// Espresso simple
const espresso = new Espresso();
printOrder(espresso);

// Espresso con leche
const espressoWithMilk = new Milk(new Espresso());
printOrder(espressoWithMilk);

// House Blend con Mocha y crema batida
const houseBlendDeluxe = new WhippedCream(new Mocha(new HouseBlend()));
printOrder(houseBlendDeluxe);

// Espresso con todos los condimentos
const ultimateEspresso = new Caramel(
    new WhippedCream(
        new Mocha(
            new Milk(new Espresso())
        )
    )
);
printOrder(ultimateEspresso);
