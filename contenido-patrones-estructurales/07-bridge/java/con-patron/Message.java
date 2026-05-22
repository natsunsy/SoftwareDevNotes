public abstract class Message {

    protected Platform platform;

    public Message(Platform platform) {
        this.platform = platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public abstract void send(String content);
}
