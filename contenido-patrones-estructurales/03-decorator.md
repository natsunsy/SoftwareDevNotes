# Patrón Decorator

## 1. Descripción

El patrón **Decorator** es un patrón de diseño estructural que permite añadir responsabilidades adicionales a un objeto de forma dinámica, sin modificar su estructura original. En lugar de crear subclases para cada combinación posible de comportamientos, el patrón envuelve el objeto base dentro de uno o más objetos *decoradores* que añaden la funcionalidad extra.

> **Analogía**: Piense en una cafetería donde usted pide un café base (Espresso, House Blend) y luego le añade complementos al gusto: leche, chocolate, crema batida, caramelo. En lugar de tener un menú con cada combinación posible predefinida ("Espresso con leche y chocolate", "House Blend con crema y caramelo", etc.), el barista parte de la bebida base y la "decora" capa por capa con cada complemento. Cada capa envuelve a la anterior y contribuye con su propio costo y descripción. El precio final es la suma del base más todos los complementos añadidos.

## 2. Problema que resuelve

Cuando se necesita combinar múltiples responsabilidades opcionales sobre un objeto base, el enfoque tradicional de herencia lleva a una **explosión de clases**. Por ejemplo, con solo 2 bebidas base y 4 condimentos:

- `EspressoWithMilk`
- `EspressoWithMocha`
- `EspressoWithMilkAndMocha`
- `EspressoWithMilkAndMochaAndWhippedCream`
- `HouseBlendWithMilk`
- `HouseBlendWithMochaAndCaramel`
- ... y así sucesivamente.

El número de combinaciones crece exponencialmente (2^n), volviendo el sistema imposible de mantener. Además, si se añade un nuevo condimento, hay que crear todas las nuevas combinaciones con cada bebida existente.

## 3. Estructura

```
┌─────────────────────────────────────────────────────────────┐
│                      CLIENT                                 │
│  ┌──────────────────────────────────────────────────────┐   │
│  │ new Caramel(                                         │   │
│  │   new WhippedCream(                                  │   │
│  │     new Mocha(                                       │   │
│  │       new Espresso()                                 │   │
│  │     )                                                │   │
│  │   )                                                  │   │
│  │ ).getCost()  // $2.00 + $0.30 + $0.40 + $0.25        │   │
│  └──────────────────────────────────────────────────────┘   │
└───────────────────────────┬─────────────────────────────────┘
                            │ usa
                            ▼
           ┌─────────────────────────────────┐
           │     «interface» Component        │
           │  + getDescription(): String      │
           │  + getCost(): double             │
           └──────────────┬──────────────────┘
                          │ implements
          ┌───────────────┼───────────────┐
          ▼               │               ▼
┌──────────────────┐      │    ┌─────────────────────────┐
│ ConcreteComponent│      │    │ «abstract» Decorator    │
│   (Espresso,     │      │    │  # wrappedObj: Component │
│    HouseBlend)   │      │    │  + getDescription()      │
└──────────────────┘      │    │  + getCost()             │
                          │    └──────────┬──────────────┘
                          │               │ extends
                          │    ┌──────────┼──────────┐
                          │    ▼          ▼          ▼
                          │  ┌─────────┐┌─────────┐┌──────────────┐
                          │  │  Milk   ││  Mocha  ││ WhippedCream │
                          │  │ $0.50   ││  $0.30  ││    $0.40     │
                          │  └─────────┘└─────────┘└──────────────┘
                          │
           El Component (bebida base) y el Decorator
           comparten la misma interfaz, lo que permite
           encapsular objetos decorados recursivamente.
```

### Participantes

| Rol | Descripción |
|---|---|
| **Component** (`Beverage`) | Interfaz común para los objetos que pueden ser decorados. Define las operaciones que los decoradores modificarán. |
| **ConcreteComponent** (`Espresso`, `HouseBlend`) | Implementación base del componente. Representa el objeto original al que se le añadirán responsabilidades. |
| **Decorator** (`CondimentDecorator`) | Clase abstracta que implementa la interfaz Component y contiene una referencia a un objeto Component envuelto (`wrappedObj`). Delega las operaciones al objeto envuelto. |
| **ConcreteDecorator** (`Milk`, `Mocha`, `WhippedCream`, `Caramel`) | Añade responsabilidades específicas al componente. Extiende el comportamiento del método delegado con su propia lógica (ej. sumar su costo al del objeto envuelto). |

## 4. ¿Cuándo usarlo?

- Cuando necesite añadir responsabilidades a objetos individuales de forma dinámica y transparente.
- Cuando la extensión mediante herencia sea poco práctica debido a una explosión de subclases.
- Cuando desee combinar múltiples comportamientos opcionales en tiempo de ejecución.
- Cuando necesite que los objetos decorados sean intercambiables con los no decorados (misma interfaz).

## 5. ¿Cuándo NO usarlo?

- Si el número de combinaciones posibles es pequeño y fijo (la herencia simple puede ser suficiente).
- Si las responsabilidades son mutuamente excluyentes (no tiene sentido combinarlas).
- Si el sistema requiere inspeccionar el tipo concreto del objeto (los decoradores ocultan la identidad real mediante wrapping).
- Si hay muchas clases pequeñas similares y la complejidad añadida por los decoradores supera los beneficios.

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela un sistema de pedidos de bebidas para una cafetería. Sin el patrón, cada combinación bebida-condimento requiere su propia clase.

#### Sin el patrón

```java
// Archivo: Beverage.java
public interface Beverage {
    String getDescription();
    double getCost();
}

// Archivo: Espresso.java
public class Espresso implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 2.00;
    }
}

// Archivo: HouseBlend.java
public class HouseBlend implements Beverage {

    @Override
    public String getDescription() {
        return "House Blend";
    }

    @Override
    public double getCost() {
        return 1.50;
    }
}

// Archivo: EspressoWithMilk.java
public class EspressoWithMilk implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso + Milk";
    }

    @Override
    public double getCost() {
        return 2.00 + 0.50;
    }
}

// Archivo: HouseBlendWithMilk.java
public class HouseBlendWithMilk implements Beverage {

    @Override
    public String getDescription() {
        return "House Blend + Milk";
    }

    @Override
    public double getCost() {
        return 1.50 + 0.50;
    }
}

// Archivo: EspressoWithMilkAndMocha.java
public class EspressoWithMilkAndMocha implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso + Milk + Mocha";
    }

    @Override
    public double getCost() {
        return 2.00 + 0.50 + 0.30;
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        Beverage espresso = new Espresso();
        System.out.println(espresso.getDescription() + " : $" + espresso.getCost());

        Beverage espressoWithMilk = new EspressoWithMilk();
        System.out.println(espressoWithMilk.getDescription() + " : $" + espressoWithMilk.getCost());

        Beverage houseBlendWithMilk = new HouseBlendWithMilk();
        System.out.println(houseBlendWithMilk.getDescription() + " : $" + houseBlendWithMilk.getCost());

        Beverage espressoWithMilkAndMocha = new EspressoWithMilkAndMocha();
        System.out.println(espressoWithMilkAndMocha.getDescription() + " : $" + espressoWithMilkAndMocha.getCost());

        // ¿Qué pasa si el cliente quiere Espresso + Milk + Mocha + WhippedCream?
        // Necesitaríamos crear: EspressoWithMilkAndMochaAndWhippedCream.java
        // Y así para CADA combinación posible...
    }
}
```

**Problemas detectados**:
- Explosión de clases: para `n` bebidas base y `m` condimentos, hacen falta hasta 2^m clases por bebida.
- El código es rígido: añadir un nuevo condimento (`Soy`) obliga a crear todas las combinaciones con las bebidas existentes.
- Duplicación masiva de lógica: cada clase combinada recalcula manualmente la suma de costos.
- Difícil de mantener: un cambio en el costo base requiere modificar todas las clases combinadas.

#### Con el patrón

```java
// Archivo: Beverage.java
public interface Beverage {
    String getDescription();
    double getCost();
}

// Archivo: Espresso.java
public class Espresso implements Beverage {

    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 2.00;
    }
}

// Archivo: HouseBlend.java
public class HouseBlend implements Beverage {

    @Override
    public String getDescription() {
        return "House Blend";
    }

    @Override
    public double getCost() {
        return 1.50;
    }
}

// Archivo: CondimentDecorator.java
public abstract class CondimentDecorator implements Beverage {

    protected final Beverage wrappedObj;

    public CondimentDecorator(Beverage wrappedObj) {
        this.wrappedObj = wrappedObj;
    }
}

// Archivo: Milk.java
public class Milk extends CondimentDecorator {

    public Milk(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Milk";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.50;
    }
}

// Archivo: Mocha.java
public class Mocha extends CondimentDecorator {

    public Mocha(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Mocha";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.30;
    }
}

// Archivo: WhippedCream.java
public class WhippedCream extends CondimentDecorator {

    public WhippedCream(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Whipped Cream";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.40;
    }
}

// Archivo: Caramel.java
public class Caramel extends CondimentDecorator {

    public Caramel(Beverage wrappedObj) {
        super(wrappedObj);
    }

    @Override
    public String getDescription() {
        return wrappedObj.getDescription() + " + Caramel";
    }

    @Override
    public double getCost() {
        return wrappedObj.getCost() + 0.25;
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        // Espresso simple
        Beverage espresso = new Espresso();
        printOrder(espresso);

        // Espresso con leche
        Beverage espressoWithMilk = new Milk(new Espresso());
        printOrder(espressoWithMilk);

        // House Blend con Mocha y crema batida
        Beverage houseBlendDeluxe = new WhippedCream(new Mocha(new HouseBlend()));
        printOrder(houseBlendDeluxe);

        // Espresso con todos los condimentos
        Beverage ultimateEspresso = new Caramel(
            new WhippedCream(
                new Mocha(
                    new Milk(new Espresso())
                )
            )
        );
        printOrder(ultimateEspresso);
    }

    private static void printOrder(Beverage beverage) {
        System.out.printf("%s : $%.2f%n",
            beverage.getDescription(),
            beverage.getCost());
    }
}
```

**Beneficios obtenidos**:
- El cliente compone cualquier combinación en *runtime* sin que exista una clase por cada variante.
- Añadir un nuevo condimento solo requiere crear una nueva clase `ConcreteDecorator` sin modificar las existentes (**Open/Closed Principle**).
- No hay duplicación de lógica: cada decorador solo conoce su propio costo incremental.
- El número de clases crece linealmente (1 interfaz + N bebidas + 1 abstract decorator + M condimentos), no exponencialmente.

### 6.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: beverage.js
class Beverage {
    getDescription() {
        throw new Error('getDescription() must be implemented');
    }

    getCost() {
        throw new Error('getCost() must be implemented');
    }
}

module.exports = Beverage;

// Archivo: espresso.js
class Espresso {

    getDescription() {
        return 'Espresso';
    }

    getCost() {
        return 2.00;
    }
}

module.exports = Espresso;

// Archivo: houseBlend.js
class HouseBlend {

    getDescription() {
        return 'House Blend';
    }

    getCost() {
        return 1.50;
    }
}

module.exports = HouseBlend;

// Archivo: espressoWithMilk.js
class EspressoWithMilk {

    getDescription() {
        return 'Espresso + Milk';
    }

    getCost() {
        return 2.00 + 0.50;
    }
}

module.exports = EspressoWithMilk;

// Archivo: houseBlendWithMilk.js
class HouseBlendWithMilk {

    getDescription() {
        return 'House Blend + Milk';
    }

    getCost() {
        return 1.50 + 0.50;
    }
}

module.exports = HouseBlendWithMilk;

// Archivo: espressoWithMilkAndMocha.js
class EspressoWithMilkAndMocha {

    getDescription() {
        return 'Espresso + Milk + Mocha';
    }

    getCost() {
        return 2.00 + 0.50 + 0.30;
    }
}

module.exports = EspressoWithMilkAndMocha;

// Archivo: index.js
const Espresso = require('./espresso');
const EspressoWithMilk = require('./espressoWithMilk');
const HouseBlendWithMilk = require('./houseBlendWithMilk');
const EspressoWithMilkAndMocha = require('./espressoWithMilkAndMocha');

const espresso = new Espresso();
console.log(`${espresso.getDescription()} : $${espresso.getCost().toFixed(2)}`);

const espressoWithMilk = new EspressoWithMilk();
console.log(`${espressoWithMilk.getDescription()} : $${espressoWithMilk.getCost().toFixed(2)}`);

const houseBlendWithMilk = new HouseBlendWithMilk();
console.log(`${houseBlendWithMilk.getDescription()} : $${houseBlendWithMilk.getCost().toFixed(2)}`);

const espressoWithMilkAndMocha = new EspressoWithMilkAndMocha();
console.log(`${espressoWithMilkAndMocha.getDescription()} : $${espressoWithMilkAndMocha.getCost().toFixed(2)}`);
```

**Problemas**: Idénticos a la versión Java — explosión de clases, duplicación de lógica y rigidez extrema ante nuevos condimentos.

#### Con el patrón

```javascript
// Archivo: beverage.js
class Beverage {
    getDescription() {
        throw new Error('getDescription() must be implemented');
    }

    getCost() {
        throw new Error('getCost() must be implemented');
    }
}

module.exports = Beverage;

// Archivo: espresso.js
const Beverage = require('./beverage');

class Espresso extends Beverage {

    getDescription() {
        return 'Espresso';
    }

    getCost() {
        return 2.00;
    }
}

module.exports = Espresso;

// Archivo: houseBlend.js
const Beverage = require('./beverage');

class HouseBlend extends Beverage {

    getDescription() {
        return 'House Blend';
    }

    getCost() {
        return 1.50;
    }
}

module.exports = HouseBlend;

// Archivo: condimentDecorator.js
const Beverage = require('./beverage');

class CondimentDecorator extends Beverage {

    constructor(wrappedObj) {
        super();
        this.wrappedObj = wrappedObj;
    }
}

module.exports = CondimentDecorator;

// Archivo: milk.js
const CondimentDecorator = require('./condimentDecorator');

class Milk extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Milk';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.50;
    }
}

module.exports = Milk;

// Archivo: mocha.js
const CondimentDecorator = require('./condimentDecorator');

class Mocha extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Mocha';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.30;
    }
}

module.exports = Mocha;

// Archivo: whippedCream.js
const CondimentDecorator = require('./condimentDecorator');

class WhippedCream extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Whipped Cream';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.40;
    }
}

module.exports = WhippedCream;

// Archivo: caramel.js
const CondimentDecorator = require('./condimentDecorator');

class Caramel extends CondimentDecorator {

    getDescription() {
        return this.wrappedObj.getDescription() + ' + Caramel';
    }

    getCost() {
        return this.wrappedObj.getCost() + 0.25;
    }
}

module.exports = Caramel;

// Archivo: index.js
const Espresso = require('./espresso');
const HouseBlend = require('./houseBlend');
const Milk = require('./milk');
const Mocha = require('./mocha');
const WhippedCream = require('./whippedCream');
const Caramel = require('./caramel');

function printOrder(beverage) {
    console.log(`${beverage.getDescription()} : $${beverage.getCost().toFixed(2)}`);
}

// Espresso simple
const espresso = new Espresso();
printOrder(espresso);

// Espresso con leche
const espressoWithMilk = new Milk(new Espresso());
printOrder(espressoWithMilk);

// House Blend con Mocha y crema batida
const houseBlendDeluxe = new WhippedCream(new Mocha(new HouseBlend()));
printOrder(houseBlendDeluxe);

// Espresso con todos los condimentos
const ultimateEspresso = new Caramel(
    new WhippedCream(
        new Mocha(
            new Milk(new Espresso())
        )
    )
);
printOrder(ultimateEspresso);
```

**Beneficios**: Composición dinámica en *runtime*, sin clases predefinidas por cada combinación. Agregar un condimento nuevo solo requiere un nuevo archivo `ConcreteDecorator`. El cliente ensambla la bebida capa por capa.

---

## 7. Ejercicio propuesto

Implemente el patrón Decorator para un sistema de **formato de texto**. Debe permitir aplicar estilos opcionales a un texto base en tiempo de ejecución: negrita, cursiva y subrayado.

| Decorador | Formato aplicado |
|---|---|
| `BoldDecorator` | Envuelve el contenido con `<b>...</b>` |
| `ItalicDecorator` | Envuelve el contenido con `<i>...</i>` |
| `UnderlineDecorator` | Envuelve el contenido con `<u>...</u>` |

El cliente debe poder combinar estilos libremente, por ejemplo: `new BoldDecorator(new ItalicDecorator(new PlainText("Hola")))` debe producir `<b><i>Hola</i></b>`.

### Archivos de inicio

```java
// Java: archivos base en 03-decorator/ejercicio/java/
public interface Text {
    String getContent();
}

public class PlainText implements Text {

    private final String content;

    public PlainText(String content) {
        this.content = content;
    }

    @Override
    public String getContent() {
        return content;
    }
}
```

```javascript
// Node.js: archivos base en 03-decorator/ejercicio/nodejs/
class Text {
    getContent() {
        throw new Error('getContent() must be implemented');
    }
}

class PlainText extends Text {

    constructor(content) {
        super();
        this.content = content;
    }

    getContent() {
        return this.content;
    }
}
```

---

## 8. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Media |
| **Propósito** | Añadir responsabilidades a objetos de forma dinámica sin usar herencia estática |
| **Principio SOLID relacionado** | Open/Closed Principle (OCP) — abierto para extensión (nuevos decoradores), cerrado para modificación |
| **Uso en APIs reales** | `java.io` (InputStream, BufferedReader), Express.js `middleware`, Python `@decorator` |
| **Contraindicación principal** | Puede generar muchas clases pequeñas que complican la depuración si se abusa del patrón |

---

*El patrón Decorator demuestra que la composición dinámica puede ser más flexible y mantenible que la herencia estática, especialmente cuando las combinaciones de comportamientos son numerosas e impredecibles.*

[Volver](/README.md)