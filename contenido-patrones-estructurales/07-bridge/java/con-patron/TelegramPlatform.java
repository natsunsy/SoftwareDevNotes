public class TelegramPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[Telegram] Enviando " + messageType + ": " + content);
    }
}
