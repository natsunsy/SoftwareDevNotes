const HighResolutionImage = require('./highResolutionImage');

class ImageProxy {
    constructor(filename) {
        this.filename = filename;
        this.realImage = null;
    }

    display() {
        if (this.realImage === null) {
            this.realImage = new HighResolutionImage(this.filename);
        }
        this.realImage.display();
    }
}

module.exports = ImageProxy;
