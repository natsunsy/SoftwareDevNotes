public class SMSPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[SMS] Enviando " + messageType + ": " + content);
    }
}
