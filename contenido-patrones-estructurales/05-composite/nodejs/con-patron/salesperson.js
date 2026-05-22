class Salesperson {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`  [Salesperson] ${this.name} recibe $${amount}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Salesperson;
