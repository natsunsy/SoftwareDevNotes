class Message {
    constructor(platform) {
        this.platform = platform;
    }

    setPlatform(platform) {
        this.platform = platform;
    }

    send(content) {
        throw new Error('send() debe ser implementado');
    }
}

module.exports = Message;
