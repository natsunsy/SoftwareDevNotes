public class VectorRenderer implements Renderer {

    @Override
    public void renderShape(String shapeName, double[] dimensions) {
        System.out.println("Dibujando " + shapeName + " como grafico vectorial. " +
                           "Dimensiones: " + java.util.Arrays.toString(dimensions));
    }
}
