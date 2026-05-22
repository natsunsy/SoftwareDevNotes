class Salesperson {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`Pagando $${amount} en gastos al vendedor ${this.name}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Salesperson;
