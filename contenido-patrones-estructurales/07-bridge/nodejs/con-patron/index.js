const SMSPlatform = require('./smsPlatform');
const WhatsAppPlatform = require('./whatsAppPlatform');
const TelegramPlatform = require('./telegramPlatform');
const TextMessage = require('./textMessage');
const EmailMessage = require('./emailMessage');

const sms = new SMSPlatform();
const whatsApp = new WhatsAppPlatform();
const telegram = new TelegramPlatform();

// Cualquier tipo de mensaje con cualquier plataforma
const textBySMS = new TextMessage(sms);
textBySMS.send('Hola por SMS');

const textByWA = new TextMessage(whatsApp);
textByWA.send('Hola por WhatsApp');

const textByTG = new TextMessage(telegram);
textByTG.send('Hola por Telegram');

const emailByWA = new EmailMessage(whatsApp);
emailByWA.send('Reporte mensual');

// Cambiar plataforma en tiempo de ejecución
const dynamicMessage = new TextMessage(sms);
dynamicMessage.send('Usando SMS...');
dynamicMessage.setPlatform(telegram);
dynamicMessage.send('Ahora usando Telegram!');
