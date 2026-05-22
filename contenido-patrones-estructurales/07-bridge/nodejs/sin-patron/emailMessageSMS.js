// INCORRECTO: enviar un email por SMS no tiene sentido
class EmailMessageSMS {
    send(content) {
        console.log(`[SMS] Enviando email (??): ${content}`);
    }
}

module.exports = EmailMessageSMS;
