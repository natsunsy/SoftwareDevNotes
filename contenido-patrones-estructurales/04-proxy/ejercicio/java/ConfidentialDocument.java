public class ConfidentialDocument implements Document {
    private final String title;
    private final String content;

    public ConfidentialDocument(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String displayContent() {
        return "CONTENIDO CONFIDENCIAL: " + content;
    }
}
