const Platform = require('./platform');

class WhatsAppPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[WhatsApp] Enviando ${messageType}: ${content}`);
    }
}

module.exports = WhatsAppPlatform;
