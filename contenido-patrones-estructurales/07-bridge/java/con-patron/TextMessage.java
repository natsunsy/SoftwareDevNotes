public class TextMessage extends Message {

    public TextMessage(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String content) {
        System.out.print("[Texto] ");
        platform.execute(content, "mensaje de texto");
    }
}
