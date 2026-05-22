class SalesTeam {
    constructor(name) {
        this.name = name;
        this.members = [];
    }

    add(employee) {
        this.members.push(employee);
    }

    remove(employee) {
        this.members = this.members.filter(m => m !== employee);
    }

    payExpenses(amount) {
        const share = this.members.length === 0
            ? 0
            : amount / this.members.length;
        for (const member of this.members) {
            member.payExpenses(share);
        }
    }

    getTotalExpenses() {
        return this.members.reduce((total, member) => {
            return total + member.getTotalExpenses();
        }, 0);
    }

    getName() {
        return this.name;
    }
}

module.exports = SalesTeam;
