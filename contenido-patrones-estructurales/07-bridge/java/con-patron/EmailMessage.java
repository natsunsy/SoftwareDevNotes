public class EmailMessage extends Message {

    public EmailMessage(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String content) {
        System.out.print("[Email] ");
        platform.execute(content, "correo electronico");
    }
}
