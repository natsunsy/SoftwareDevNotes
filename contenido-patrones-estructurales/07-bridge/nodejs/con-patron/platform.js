class Platform {
    execute(content, messageType) {
        throw new Error('execute() debe ser implementado');
    }
}

module.exports = Platform;
