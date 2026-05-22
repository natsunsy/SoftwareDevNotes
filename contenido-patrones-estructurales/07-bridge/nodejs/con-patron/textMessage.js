const Message = require('./message');

class TextMessage extends Message {
    send(content) {
        process.stdout.write('[Texto] ');
        this.platform.execute(content, 'mensaje de texto');
    }
}

module.exports = TextMessage;
