class User {
    constructor(name, role) {
        this.name = name;
        this.role = role; // 'admin' | 'viewer'
    }

    getName() {
        return this.name;
    }

    getRole() {
        return this.role;
    }
}

module.exports = User;
