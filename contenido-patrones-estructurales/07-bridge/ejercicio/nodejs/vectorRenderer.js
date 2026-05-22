const Renderer = require('./renderer');

class VectorRenderer extends Renderer {
    renderShape(shapeName, dimensions) {
        console.log(`Dibujando ${shapeName} como gráfico vectorial. Dimensiones: [${dimensions}]`);
    }
}

module.exports = VectorRenderer;
