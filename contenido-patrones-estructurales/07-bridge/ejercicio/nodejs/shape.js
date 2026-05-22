class Shape {
    constructor(renderer) {
        this.renderer = renderer;
    }

    setRenderer(renderer) {
        this.renderer = renderer;
    }

    draw() {
        throw new Error('draw() debe ser implementado');
    }
}

module.exports = Shape;
