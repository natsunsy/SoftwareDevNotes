class Manager {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`  [Manager] ${this.name} recibe $${amount}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Manager;
