const NorthAmericanCity = require('./northAmericanCity');
const AsianCity = require('./asianCity');
const WeatherWarnings = require('./weatherWarnings');
const Adapter = require('./adapter');

const weatherWarnings = new WeatherWarnings();

const chicago = new NorthAmericanCity('Chicago', 105.0);
const tokyo = new AsianCity('Tokyo', 40.0);
const tokyoAdapter = new Adapter(tokyo);

console.log('=== Weather Warning System (with Adapter) ===\n');

console.log('[1] Processing North American city:');
weatherWarnings.postWarning(chicago);

console.log('\n[2] Processing Asian city via Adapter:');
weatherWarnings.postWarning(tokyoAdapter);
// 40 C is converted to 104 F. 104 > 100, so warning IS correctly posted.
