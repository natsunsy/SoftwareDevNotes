const Espresso = require('./espresso');
const EspressoWithMilk = require('./espressoWithMilk');
const HouseBlendWithMilk = require('./houseBlendWithMilk');
const EspressoWithMilkAndMocha = require('./espressoWithMilkAndMocha');

const espresso = new Espresso();
console.log(`${espresso.getDescription()} : $${espresso.getCost().toFixed(2)}`);

const espressoWithMilk = new EspressoWithMilk();
console.log(`${espressoWithMilk.getDescription()} : $${espressoWithMilk.getCost().toFixed(2)}`);

const houseBlendWithMilk = new HouseBlendWithMilk();
console.log(`${houseBlendWithMilk.getDescription()} : $${houseBlendWithMilk.getCost().toFixed(2)}`);

const espressoWithMilkAndMocha = new EspressoWithMilkAndMocha();
console.log(`${espressoWithMilkAndMocha.getDescription()} : $${espressoWithMilkAndMocha.getCost().toFixed(2)}`);
