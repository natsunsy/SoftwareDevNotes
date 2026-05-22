public class RasterRenderer implements Renderer {

    @Override
    public void renderShape(String shapeName, double[] dimensions) {
        System.out.println("Dibujando " + shapeName + " como imagen raster (pixeles). " +
                           "Dimensiones: " + java.util.Arrays.toString(dimensions));
    }
}
