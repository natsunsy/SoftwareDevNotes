class SalesTeam {
    constructor(name) {
        this.name = name;
        this.managers = [];
        this.salespeople = [];
    }

    addManager(manager) {
        this.managers.push(manager);
    }

    addSalesperson(salesperson) {
        this.salespeople.push(salesperson);
    }

    payExpensesToManagers(amount) {
        const totalMembers = this.managers.length + this.salespeople.length;
        for (const m of this.managers) {
            m.payExpenses(amount / totalMembers);
        }
    }

    payExpensesToSalespeople(amount) {
        const totalMembers = this.managers.length + this.salespeople.length;
        for (const s of this.salespeople) {
            s.payExpenses(amount / totalMembers);
        }
    }

    getTotalExpenses() {
        let total = 0;
        for (const m of this.managers) total += m.getTotalExpenses();
        for (const s of this.salespeople) total += s.getTotalExpenses();
        return total;
    }
}

module.exports = SalesTeam;
