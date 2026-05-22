class TextMessageTelegram {
    send(content) {
        console.log(`[Telegram] Enviando mensaje de texto: ${content}`);
    }
}

module.exports = TextMessageTelegram;
