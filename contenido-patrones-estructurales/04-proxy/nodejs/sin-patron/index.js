const Gallery = require('./gallery');

console.log('=== GALERIA SIN PROXY ===\n');

const start = Date.now();
const gallery = new Gallery(); // Carga TODAS las imagenes
const end = Date.now();

console.log(`\nTiempo de apertura: ${end - start} ms\n`);

gallery.showImage(0);
gallery.showImage(4);
