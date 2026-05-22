public class ConcreteCharacter implements CharacterFlyweight {

    private final char character;

    public ConcreteCharacter(char character) {
        this.character = character;
    }

    @Override
    public void display(int fontSize, String color, int positionX, int positionY) {
        System.out.println("Caracter '" + character + "' | Tamaño: " + fontSize +
                           " | Color: " + color + " | Posición: (" + positionX +
                           ", " + positionY + ")");
    }

    public char getCharacter() {
        return character;
    }
}
