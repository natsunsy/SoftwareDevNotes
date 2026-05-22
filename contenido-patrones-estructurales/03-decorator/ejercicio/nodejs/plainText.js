const Text = require('./text');

class PlainText extends Text {

    constructor(content) {
        super();
        this.content = content;
    }

    getContent() {
        return this.content;
    }
}

module.exports = PlainText;
