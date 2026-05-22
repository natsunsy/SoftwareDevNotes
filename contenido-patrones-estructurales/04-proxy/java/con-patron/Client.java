public class Client {

    public static void main(String[] args) {
        System.out.println("=== GALERIA CON PROXY ===\n");

        long start = System.currentTimeMillis();
        Gallery gallery = new Gallery(); // Crea solo proxies (instante)
        long end = System.currentTimeMillis();

        System.out.println("\nTiempo de apertura: " + (end - start) + " ms\n");

        // Solo se cargan las imagenes que realmente se muestran
        gallery.showImage(0);
        gallery.showImage(4);
    }
}
