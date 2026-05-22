const Gallery = require('./gallery');

console.log('=== GALERIA CON PROXY ===\n');

const start = Date.now();
const gallery = new Gallery(); // Crea solo proxies (instante)
const end = Date.now();

console.log(`\nTiempo de apertura: ${end - start} ms\n`);

gallery.showImage(0);
gallery.showImage(4);
