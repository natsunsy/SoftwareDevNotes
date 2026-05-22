class File {
    constructor(name, size) {
        this.name = name;
        this.size = size;
    }

    getSize() {
        return this.size;
    }

    print(depth = 0) {
        const indent = '  '.repeat(depth);
        console.log(`${indent}[FILE] ${this.name} (${this.size} bytes)`);
    }

    getName() {
        return this.name;
    }
}

module.exports = File;
