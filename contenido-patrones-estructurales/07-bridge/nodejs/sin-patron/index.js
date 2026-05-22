const TextMessageSMS = require('./textMessageSMS');
const TextMessageWhatsApp = require('./textMessageWhatsApp');
const TextMessageTelegram = require('./textMessageTelegram');
const EmailMessageWhatsApp = require('./emailMessageWhatsApp');

const textSMS = new TextMessageSMS();
textSMS.send('Hola por SMS');

const textWA = new TextMessageWhatsApp();
textWA.send('Hola por WhatsApp');

const textTG = new TextMessageTelegram();
textTG.send('Hola por Telegram');

const emailWA = new EmailMessageWhatsApp();
emailWA.send('Reporte mensual por WhatsApp');
