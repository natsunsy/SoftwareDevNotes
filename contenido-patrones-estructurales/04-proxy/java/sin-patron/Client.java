public class Client {

    public static void main(String[] args) {
        System.out.println("=== GALERIA SIN PROXY ===\n");

        long start = System.currentTimeMillis();
        Gallery gallery = new Gallery(); // Carga TODAS las imagenes
        long end = System.currentTimeMillis();

        System.out.println("\nTiempo de apertura: " + (end - start) + " ms\n");

        // El usuario solo ve 2 de las 10 imagenes
        gallery.showImage(0);
        gallery.showImage(4);
    }
}
