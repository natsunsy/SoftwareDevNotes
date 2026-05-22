public class Client {

    public static void main(String[] args) {
        // El cliente debe conocer e instanciar la clase exacta
        // para cada combinación de tipo + plataforma
        TextMessageSMS textSMS = new TextMessageSMS();
        textSMS.send("Hola por SMS");

        TextMessageWhatsApp textWA = new TextMessageWhatsApp();
        textWA.send("Hola por WhatsApp");

        TextMessageTelegram textTG = new TextMessageTelegram();
        textTG.send("Hola por Telegram");

        EmailMessageWhatsApp emailWA = new EmailMessageWhatsApp();
        emailWA.send("Reporte mensual por WhatsApp");

        // Si se añade VoiceMessage, hay que crear 3 clases más.
        // Si se añade Signal como plataforma, hay que crear 3 clases más.
        // Crecimiento: M tipos × N plataformas = explosión combinatoria
    }
}
