const CharacterFlyweight = require('./characterFlyweight');

class ConcreteCharacter extends CharacterFlyweight {
    constructor(character) {
        super();
        this.character = character;
    }

    display(fontSize, color, positionX, positionY) {
        console.log(`Caracter '${this.character}' | Tamaño: ${fontSize} | ` +
                    `Color: ${color} | Posición: (${positionX}, ${positionY})`);
    }

    getCharacter() {
        return this.character;
    }
}

module.exports = ConcreteCharacter;
