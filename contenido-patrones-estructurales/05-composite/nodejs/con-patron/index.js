const Manager = require('./manager');
const Salesperson = require('./salesperson');
const SalesTeam = require('./salesTeam');

const m1 = new Manager('Carlos');
const s1 = new Salesperson('Luis');
const s2 = new Salesperson('Maria');

const subTeam = new SalesTeam('Subequipo Norte');
subTeam.add(new Manager('Ana'));
subTeam.add(new Salesperson('Pedro'));

const rootTeam = new SalesTeam('Equipo Global');
rootTeam.add(m1);
rootTeam.add(s1);
rootTeam.add(s2);
rootTeam.add(subTeam);

console.log('=== Pago de gastos a todo el equipo ===');
rootTeam.payExpenses(1500);

console.log('\n=== Reporte de gastos ===');
printReport(rootTeam, 0);

function printReport(employee, indent) {
    const prefix = '  '.repeat(indent);
    console.log(`${prefix}${employee.getName()} ($${employee.getTotalExpenses()})`);
}
