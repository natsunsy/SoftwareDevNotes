const Renderer = require('./renderer');

class RasterRenderer extends Renderer {
    renderShape(shapeName, dimensions) {
        console.log(`Dibujando ${shapeName} como imagen raster (píxeles). Dimensiones: [${dimensions}]`);
    }
}

module.exports = RasterRenderer;
