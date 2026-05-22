const ImageProxy = require('./imageProxy');

class Gallery {
    constructor() {
        console.log('Abriendo galeria...\n');
        this.images = [];
        for (let i = 0; i < 10; i++) {
            this.images.push(new ImageProxy(`foto_${i + 1}.jpg`));
        }
        console.log('\nGaleria lista. Ninguna imagen cargada aun.');
    }

    showImage(index) {
        if (index >= 0 && index < this.images.length) {
            this.images[index].display();
        }
    }
}

module.exports = Gallery;
