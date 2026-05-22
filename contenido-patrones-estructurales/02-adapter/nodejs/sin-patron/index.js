const NorthAmericanCity = require('./northAmericanCity');
const AsianCity = require('./asianCity');
const WeatherWarnings = require('./weatherWarnings');

const weatherWarnings = new WeatherWarnings();

const chicago = new NorthAmericanCity('Chicago', 105.0);
const tokyo = new AsianCity('Tokyo', 40.0);

console.log('=== Weather Warning System ===\n');

console.log('[1] Processing North American city:');
weatherWarnings.postWarning(chicago);

console.log('\n[2] Processing Asian city:');
weatherWarnings.postWarning(tokyo);
// PROBLEM: Tokyo returns 40 (Celsius), but WeatherWarnings expects Fahrenheit.
// 40 < 100, so NO warning is posted.
// However, 40 C = 104 F, which SHOULD trigger a warning!
