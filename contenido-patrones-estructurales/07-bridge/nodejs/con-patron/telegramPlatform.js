const Platform = require('./platform');

class TelegramPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[Telegram] Enviando ${messageType}: ${content}`);
    }
}

module.exports = TelegramPlatform;
