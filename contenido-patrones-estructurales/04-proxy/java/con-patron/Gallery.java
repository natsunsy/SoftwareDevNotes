public class Gallery {

    private final Image[] images = new Image[10];

    public Gallery() {
        System.out.println("Abriendo galeria...\n");
        for (int i = 0; i < images.length; i++) {
            images[i] = new ImageProxy("foto_" + (i + 1) + ".jpg");
        }
        System.out.println("\nGaleria lista. Ninguna imagen cargada aun.");
    }

    public void showImage(int index) {
        if (index >= 0 && index < images.length) {
            images[index].display();
        }
    }
}
