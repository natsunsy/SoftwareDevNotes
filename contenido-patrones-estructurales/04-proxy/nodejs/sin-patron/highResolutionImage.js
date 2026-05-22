class HighResolutionImage {
    constructor(filename) {
        this.filename = filename;
        this.loadFromDisk();
    }

    loadFromDisk() {
        console.log(`Cargando ${this.filename} desde disco...`);
        const start = Date.now();
        while (Date.now() - start < 500) { /* simula carga pesada */ }
    }

    display() {
        console.log(`Mostrando ${this.filename}`);
    }
}

module.exports = HighResolutionImage;
