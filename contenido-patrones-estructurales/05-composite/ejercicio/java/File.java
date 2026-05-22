public class File implements FileSystemComponent {

    private String name;
    private long size; // en bytes

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void print(int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "[FILE] " + name + " (" + size + " bytes)");
    }

    public String getName() {
        return name;
    }
}
