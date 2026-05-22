const Platform = require('./platform');

class SMSPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[SMS] Enviando ${messageType}: ${content}`);
    }
}

module.exports = SMSPlatform;
