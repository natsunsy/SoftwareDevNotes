public class Client {

    public static void main(String[] args) {
        Platform sms = new SMSPlatform();
        Platform whatsApp = new WhatsAppPlatform();
        Platform telegram = new TelegramPlatform();

        // Cualquier tipo de mensaje con cualquier plataforma
        Message textBySMS = new TextMessage(sms);
        textBySMS.send("Hola por SMS");

        Message textByWA = new TextMessage(whatsApp);
        textByWA.send("Hola por WhatsApp");

        Message textByTG = new TextMessage(telegram);
        textByTG.send("Hola por Telegram");

        Message emailByWA = new EmailMessage(whatsApp);
        emailByWA.send("Reporte mensual");

        // Cambiar plataforma en tiempo de ejecución
        Message dynamicMessage = new TextMessage(sms);
        dynamicMessage.send("Usando SMS...");
        dynamicMessage.setPlatform(telegram);
        dynamicMessage.send("Ahora usando Telegram!");

        // NUEVO: añadir VoiceMessage es 1 sola clase (no 3).
        // NUEVO: añadir Signal es 1 sola clase (no 2+).
    }
}
