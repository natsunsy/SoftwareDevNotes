public class WhatsAppPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[WhatsApp] Enviando " + messageType + ": " + content);
    }
}
