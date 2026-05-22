const Message = require('./message');

class EmailMessage extends Message {
    send(content) {
        process.stdout.write('[Email] ');
        this.platform.execute(content, 'correo electrónico');
    }
}

module.exports = EmailMessage;
