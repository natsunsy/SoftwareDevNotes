const Manager = require('./manager');
const Salesperson = require('./salesperson');
const SalesTeam = require('./salesTeam');

const m1 = new Manager('Carlos');
const s1 = new Salesperson('Luis');

const teamA = new SalesTeam('Equipo Alpha');
teamA.addManager(m1);
teamA.addSalesperson(s1);

// El cliente debe llamar métodos diferentes para cada tipo
m1.payExpenses(500);
s1.payExpenses(300);
teamA.payExpensesToManagers(1000);
teamA.payExpensesToSalespeople(1000);

// Reporte manual por tipo
console.log('\n--- Reporte de gastos (manual) ---');
console.log(`${m1.getName()}: $${m1.getTotalExpenses()}`);
console.log(`${s1.getName()}: $${s1.getTotalExpenses()}`);
console.log(`Equipo: $${teamA.getTotalExpenses()}`);
