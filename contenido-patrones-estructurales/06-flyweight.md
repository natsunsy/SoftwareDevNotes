# Patrón Flyweight

## 1. Descripción

El patrón **Flyweight** (Peso ligero) es un patrón de diseño estructural que permite minimizar el uso de memoria compartiendo la mayor cantidad posible de datos entre objetos similares. En lugar de crear un objeto por cada instancia, el patrón separa el estado en **intrínseco** (compartido e inmutable) y **extrínseco** (específico del contexto, pasado por el cliente). Los objetos flyweight que comparten el mismo estado intrínseco son reutilizados múltiples veces desde una fábrica centralizada.

> **Analogía**: Imagine un editor de texto mostrando un documento de 10,000 líneas. Si cada carácter visible en pantalla fuera un objeto independiente con su propia fuente, tamaño y representación gráfica, el consumo de memoria sería prohibitivo. En su lugar, el editor utiliza un conjunto pequeño de objetos *glyph* compartidos: solo existe **un** objeto para la letra 'A', **un** objeto para 'B', y así sucesivamente. Cada aparición de 'A' en pantalla es simplemente una referencia al mismo objeto flyweight 'A' combinada con su posición (estado extrínseco).

## 2. Problema que resuelve

Cuando un sistema necesita manejar una gran cantidad de objetos con propiedades similares, crear una instancia para cada uno genera:

- **Consumo masivo de memoria RAM**: cada objeto ocupa espacio en el heap, con sobrecarga de headers de objeto y referencias.
- **Degradación de rendimiento**: el garbage collector se vuelve más lento al tener que rastrear millones de objetos.
- **Dificultad para escalar**: añadir más instancias puede agotar los recursos del sistema.

El patrón Flyweight aborda este problema identificando qué datos pueden ser **compartidos** (estado intrínseco) y cuáles son **únicos por contexto** (estado extrínseco). La memoria total pasa de `O(n)` a `O(1)` con respecto a la cantidad de objetos lógicos.

## 3. Estructura

```
┌─────────────────────────────────────────────────────────┐
│                       CLIENT                             │
│     (mantiene estado extrínseco, usa el factory)         │
└─────────────┬───────────────────────────────┬───────────┘
              │ usa                           │ pasa estado
              ▼                               │ extrínseco
┌─────────────────────────┐                   │
│   FlyweightFactory      │                   │
│   + getFlyweight(key)   │                   │
│   ┌───────────────────┐ │                   │
│   │ cache: HashMap    │ │                   │
│   │ flyweight1 ───────┼─┼───▶ FlyweightA    │
│   │ flyweight2 ───────┼─┼───▶ FlyweightB    │
│   └───────────────────┘ │                   │
└─────────────────────────┘                   │
                                              ▼
┌─────────────────────────────────────────────────────────┐
│                  <<interface>>                           │
│                   Flyweight                              │
│          + operation(extrinsicState)                     │
└──────────────────────┬──────────────────────────────────┘
                       │ implementa
          ┌────────────┴────────────┐
          ▼                         ▼
┌──────────────────┐     ┌──────────────────┐
│ ConcreteFlyweight│     │ ConcreteFlyweight │
│   A              │     │   B               │
│ - intrinsicState │     │ - intrinsicState  │
│ (shared)         │     │ (shared)          │
└──────────────────┘     └──────────────────┘
```

### Participantes

| Rol | Descripción |
|---|---|
| **Flyweight** (*interface*) | Declara la interfaz que recibe y actúa sobre el estado extrínseco. |
| **ConcreteFlyweight** | Implementa la interfaz Flyweight y almacena el **estado intrínseco** (compartido, inmutable). |
| **FlyweightFactory** | Crea y gestiona objetos flyweight. Mantiene un pool/caché (HashMap) de flyweights existentes y los retorna cuando se solicitan. |
| **Cliente** (*Client*) | Mantiene o calcula el **estado extrínseco** (específico del contexto) y lo pasa a los flyweights cuando los utiliza. |

### Estados

| Tipo | Característica | Responsabilidad |
|---|---|---|
| **Intrínseco** (*intrinsic*) | Compartido, inmutable, independiente del contexto | Almacenado en el ConcreteFlyweight |
| **Extrínseco** (*extrinsic*) | Único por cada uso, dependiente del contexto | Mantenido y pasado por el cliente |

## 4. ¿Cuándo usarlo?

- Cuando una aplicación utiliza una **gran cantidad de objetos** con propiedades repetidas.
- Cuando los costos de almacenamiento son altos debido a la **proliferación de objetos**.
- Cuando la mayoría del estado del objeto puede hacerse **extrínseco**.
- Cuando la aplicación **no depende de la identidad del objeto** (muchos objetos lógicos pueden ser representados por el mismo objeto físico).
- Cuando se pueden identificar grupos de objetos que comparten datos comunes y se pueden reemplazar por un número reducido de objetos compartidos.

## 5. ¿Cuándo NO usarlo?

- Si el número de objetos es **pequeño** y no hay presión de memoria.
- Si el costo de instanciar nuevos objetos es **trivial** comparado con la complejidad añadida por el patrón.
- Si el estado intrínseco varía tanto que **casi no hay reutilización** real (cada objeto requeriría su propio flyweight).
- Si gestionar el estado extrínseco desde el cliente introduce **complejidad excesiva** o errores de sincronización.
- Si la identidad del objeto es importante (ej. comparaciones con `==` o necesidad de `equals()` por instancia).

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela una **simulación de tráfico** donde miles de vehículos (`Car` y `Truck`) se mueven por una ciudad. El tipo y color de cada vehículo es inherente al modelo (intrínseco), mientras que su ubicación GPS cambia constantemente (extrínseco).

#### Sin el patrón

```java
// Archivo: Vehicle.java
public class Vehicle {

    private String type;
    private String color;
    private double latitude;
    private double longitude;

    public Vehicle(String type, String color, double latitude, double longitude) {
        this.type = type;
        this.color = color;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getType() { return type; }
    public String getColor() { return color; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    public void setLocation(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}

// Archivo: TrafficSimulator.java
import java.util.ArrayList;
import java.util.List;

public class TrafficSimulator {

    private List<Vehicle> vehicles = new ArrayList<>();

    public void generateVehicles(int count) {
        for (int i = 0; i < count; i++) {
            String type = (i % 2 == 0) ? "Car" : "Truck";
            String color = (i % 2 == 0) ? "Red" : "Blue";
            double lat = Math.random() * 180 - 90;
            double lon = Math.random() * 360 - 180;
            vehicles.add(new Vehicle(type, color, lat, lon));
        }
        System.out.println("Creados " + count + " vehiculos (cada uno es un objeto independiente)");
    }

    public long getEstimatedMemoryUsage() {
        return vehicles.size() * 64L;
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        int count = 10000;

        TrafficSimulator simulator = new TrafficSimulator();
        simulator.generateVehicles(count);

        long memoryBytes = simulator.getEstimatedMemoryUsage();
        long memoryMB = memoryBytes / (1024 * 1024);
        System.out.println("Memoria estimada: ~" + memoryMB + " MB");
        System.out.println("Objetos creados: " + count);
    }
}
```

**Problemas detectados**:
- Cada vehículo es una instancia independiente, aunque el `type` y `color` se repiten constantemente.
- Para 10,000 vehículos, se crean 10,000 objetos con campos duplicados. En un sistema real con cientos de miles de vehículos, la memoria se dispara.
- El garbage collector se vuelve ineficiente con tantos objetos vivos.
- Los atributos `type` y `color` rara vez cambian (son intrínsecos) pero ocupan espacio en cada instancia.

#### Con el patrón

```java
// Archivo: Vehicle.java
public interface Vehicle {
    String getType();
    void display(double latitude, double longitude);
}

// Archivo: Car.java
public class Car implements Vehicle {

    private final String type;
    private final String color;

    public Car() {
        this.type = "Car";
        this.color = "Red";
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void display(double latitude, double longitude) {
        System.out.println("[" + type + " | " + color + "] ubicado en (" +
                           String.format("%.4f", latitude) + ", " +
                           String.format("%.4f", longitude) + ")");
    }

    public String getColor() {
        return color;
    }
}

// Archivo: Truck.java
public class Truck implements Vehicle {

    private final String type;
    private final String color;

    public Truck() {
        this.type = "Truck";
        this.color = "Blue";
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void display(double latitude, double longitude) {
        System.out.println("[" + type + " | " + color + "] ubicado en (" +
                           String.format("%.4f", latitude) + ", " +
                           String.format("%.4f", longitude) + ")");
    }

    public String getColor() {
        return color;
    }
}

// Archivo: VehicleFactory.java
import java.util.HashMap;
import java.util.Map;

public class VehicleFactory {

    private static final Map<String, Vehicle> cache = new HashMap<>();

    public static Vehicle getVehicle(String type) {
        Vehicle vehicle = cache.get(type);

        if (vehicle == null) {
            switch (type) {
                case "Car":
                    vehicle = new Car();
                    break;
                case "Truck":
                    vehicle = new Truck();
                    break;
                default:
                    throw new IllegalArgumentException("Tipo de vehiculo desconocido: " + type);
            }
            cache.put(type, vehicle);
            System.out.println("[Factory] Nuevo flyweight creado: " + type);
        } else {
            System.out.println("[Factory] Flyweight reutilizado: " + type);
        }

        return vehicle;
    }

    public static int getCacheSize() {
        return cache.size();
    }
}

// Archivo: TrafficSimulator.java
import java.util.ArrayList;
import java.util.List;

public class TrafficSimulator {

    private final List<VehicleAssignment> assignments = new ArrayList<>();

    static class VehicleAssignment {
        Vehicle vehicle;
        double latitude;
        double longitude;

        VehicleAssignment(Vehicle vehicle, double latitude, double longitude) {
            this.vehicle = vehicle;
            this.latitude = latitude;
            this.longitude = longitude;
        }
    }

    public void generateVehicles(int count) {
        for (int i = 0; i < count; i++) {
            String type = (i % 2 == 0) ? "Car" : "Truck";
            double lat = Math.random() * 180 - 90;
            double lon = Math.random() * 360 - 180;

            Vehicle vehicle = VehicleFactory.getVehicle(type);
            assignments.add(new VehicleAssignment(vehicle, lat, lon));
        }
        System.out.println("\nAsignaciones creadas: " + count);
    }

    public void displaySample(int n) {
        System.out.println("\n--- Muestra de " + n + " vehiculos ---");
        int limit = Math.min(n, assignments.size());
        for (int i = 0; i < limit; i++) {
            VehicleAssignment a = assignments.get(i);
            a.vehicle.display(a.latitude, a.longitude);
        }
    }

    public void printStats() {
        System.out.println("\n--- Estadisticas ---");
        System.out.println("Asignaciones logicas: " + assignments.size());
        System.out.println("Objetos flyweight creados: " + VehicleFactory.getCacheSize());
        long logicalMemory = assignments.size() * 64L;
        long actualMemory = VehicleFactory.getCacheSize() * 64L;
        System.out.println("Memoria SIN Flyweight (estimada): ~" +
                           (logicalMemory / (1024 * 1024)) + " MB");
        System.out.println("Memoria CON Flyweight (estimada): ~" +
                           (actualMemory / 1024) + " KB");
        double savings = 100.0 - (actualMemory * 100.0 / logicalMemory);
        System.out.println("Ahorro de memoria: ~" + String.format("%.2f", savings) + "%");
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        int count = 10000;

        TrafficSimulator simulator = new TrafficSimulator();
        simulator.generateVehicles(count);
        simulator.displaySample(5);
        simulator.printStats();
    }
}
```

**Beneficios obtenidos**:
- Solo existen **2 objetos flyweight** (un `Car` y un `Truck`) para 10,000 asignaciones lógicas.
- El estado intrínseco (`type`, `color`) se almacena una sola vez, no 10,000 veces.
- La memoria se reduce drásticamente: de ~640 KB a ~128 bytes para el estado del vehículo.
- La fábrica centraliza la creación y reutilización, garantizando que nunca existan duplicados.
- Si se añade un nuevo tipo de vehículo (ej. `Motorcycle`), solo se crea un nuevo flyweight.

### 6.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: vehicle.js
class Vehicle {
    constructor(type, color, latitude, longitude) {
        this.type = type;
        this.color = color;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    getType() { return this.type; }
    getColor() { return this.color; }
    getLatitude() { return this.latitude; }
    getLongitude() { return this.longitude; }

    setLocation(latitude, longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}

module.exports = Vehicle;

// Archivo: trafficSimulator.js
const Vehicle = require('./vehicle');

class TrafficSimulator {
    constructor() {
        this.vehicles = [];
    }

    generateVehicles(count) {
        for (let i = 0; i < count; i++) {
            const type = (i % 2 === 0) ? 'Car' : 'Truck';
            const color = (i % 2 === 0) ? 'Red' : 'Blue';
            const lat = Math.random() * 180 - 90;
            const lon = Math.random() * 360 - 180;
            this.vehicles.push(new Vehicle(type, color, lat, lon));
        }
        console.log(`Creados ${count} vehiculos (cada uno es un objeto independiente)`);
    }

    getEstimatedMemoryUsage() {
        return this.vehicles.length * 64;
    }
}

module.exports = TrafficSimulator;

// Archivo: index.js
const TrafficSimulator = require('./trafficSimulator');

const count = 10000;

const simulator = new TrafficSimulator();
simulator.generateVehicles(count);

const memoryBytes = simulator.getEstimatedMemoryUsage();
const memoryMB = Math.floor(memoryBytes / (1024 * 1024));
console.log(`Memoria estimada: ~${memoryMB} MB`);
console.log(`Objetos creados: ${count}`);
```

**Problemas**: La duplicación de datos intrínsecos (`type`, `color`) en cada una de las 10,000 instancias genera un desperdicio masivo de memoria. En Node.js, cada objeto tiene overhead adicional por las propiedades dinámicas y el hidden class del motor V8.

#### Con el patrón

```javascript
// Archivo: vehicle.js
class Vehicle {
    getType() {
        throw new Error('Method getType() must be implemented');
    }

    display(latitude, longitude) {
        throw new Error('Method display() must be implemented');
    }
}

module.exports = Vehicle;

// Archivo: car.js
const Vehicle = require('./vehicle');

class Car extends Vehicle {
    constructor() {
        super();
        this.type = 'Car';
        this.color = 'Red';
        Object.freeze(this);
    }

    getType() {
        return this.type;
    }

    display(latitude, longitude) {
        console.log(`[${this.type} | ${this.color}] ubicado en (` +
                    `${latitude.toFixed(4)}, ${longitude.toFixed(4)})`);
    }
}

module.exports = Car;

// Archivo: truck.js
const Vehicle = require('./vehicle');

class Truck extends Vehicle {
    constructor() {
        super();
        this.type = 'Truck';
        this.color = 'Blue';
        Object.freeze(this);
    }

    getType() {
        return this.type;
    }

    display(latitude, longitude) {
        console.log(`[${this.type} | ${this.color}] ubicado en (` +
                    `${latitude.toFixed(4)}, ${longitude.toFixed(4)})`);
    }
}

module.exports = Truck;

// Archivo: vehicleFactory.js
const Car = require('./car');
const Truck = require('./truck');

class VehicleFactory {
    constructor() {
        this.cache = new Map();
    }

    getVehicle(type) {
        let vehicle = this.cache.get(type);

        if (!vehicle) {
            switch (type) {
                case 'Car':
                    vehicle = new Car();
                    break;
                case 'Truck':
                    vehicle = new Truck();
                    break;
                default:
                    throw new Error(`Tipo de vehiculo desconocido: ${type}`);
            }
            this.cache.set(type, vehicle);
            console.log(`[Factory] Nuevo flyweight creado: ${type}`);
        } else {
            console.log(`[Factory] Flyweight reutilizado: ${type}`);
        }

        return vehicle;
    }

    getCacheSize() {
        return this.cache.size;
    }
}

module.exports = VehicleFactory;

// Archivo: trafficSimulator.js
const VehicleFactory = require('./vehicleFactory');

class TrafficSimulator {
    constructor() {
        this.factory = new VehicleFactory();
        this.assignments = [];
    }

    generateVehicles(count) {
        for (let i = 0; i < count; i++) {
            const type = (i % 2 === 0) ? 'Car' : 'Truck';
            const lat = Math.random() * 180 - 90;
            const lon = Math.random() * 360 - 180;

            const vehicle = this.factory.getVehicle(type);
            this.assignments.push({ vehicle, lat, lon });
        }
        console.log(`\nAsignaciones creadas: ${count}`);
    }

    displaySample(n) {
        console.log(`\n--- Muestra de ${n} vehiculos ---`);
        const limit = Math.min(n, this.assignments.length);
        for (let i = 0; i < limit; i++) {
            const a = this.assignments[i];
            a.vehicle.display(a.lat, a.lon);
        }
    }

    printStats() {
        console.log('\n--- Estadisticas ---');
        console.log(`Asignaciones logicas: ${this.assignments.length}`);
        console.log(`Objetos flyweight creados: ${this.factory.getCacheSize()}`);
        const logicalMemory = this.assignments.length * 64;
        const actualMemory = this.factory.getCacheSize() * 64;
        console.log(`Memoria SIN Flyweight (estimada): ~${Math.floor(logicalMemory / (1024 * 1024))} MB`);
        console.log(`Memoria CON Flyweight (estimada): ~${Math.floor(actualMemory / 1024)} KB`);
        const savings = 100 - (actualMemory * 100 / logicalMemory);
        console.log(`Ahorro de memoria: ~${savings.toFixed(2)}%`);
    }
}

module.exports = TrafficSimulator;

// Archivo: index.js
const TrafficSimulator = require('./trafficSimulator');

const count = 10000;

const simulator = new TrafficSimulator();
simulator.generateVehicles(count);
simulator.displaySample(5);
simulator.printStats();
```

**Beneficios**: La fábrica garantiza que solo existan 2 objetos flyweight. Las 10,000 asignaciones lógicas son objetos ligeros `{ vehicle, lat, lon }` que referencian al mismo flyweight.

---

## 7. Ejercicio propuesto

Implemente el patrón Flyweight para un **editor de texto** que renderiza caracteres en pantalla. Cada carácter del alfabeto es un flyweight compartido; su posición, tamaño de fuente y color son estado extrínseco.

| Elemento | Responsabilidad |
|---|---|
| `CharacterFlyweight` (interfaz) | `display(fontSize, color, positionX, positionY)` |
| `ConcreteCharacter` | Almacena el valor `char` como estado intrínseco |
| `CharacterFactory` | Caché de flyweights por carácter. Retorna el flyweight existente o crea uno nuevo. |
| `TextEditor` (cliente) | Mantiene lista de caracteres con su estado extrínseco y renderiza el documento. |

### Archivos de inicio

```java
// Java: archivos base en 06-flyweight/ejercicio/java/

// CharacterFlyweight.java
public interface CharacterFlyweight {
    void display(int fontSize, String color, int positionX, int positionY);
}

// ConcreteCharacter.java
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
```

```javascript
// Node.js: archivos base en 06-flyweight/ejercicio/nodejs/

// characterFlyweight.js
class CharacterFlyweight {
    display(fontSize, color, positionX, positionY) {
        throw new Error('Method display() must be implemented');
    }
}

module.exports = CharacterFlyweight;

// concreteCharacter.js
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
```

**Tareas del estudiante**:
1. Implementar `CharacterFactory` con un `HashMap` (Java) o `Map` (Node.js) que almacene y reutilice flyweights por carácter.
2. Implementar `TextEditor` como cliente que mantenga una lista de caracteres con su estado extrínseco (`{ char, fontSize, color, x, y }`).
3. Crear un documento de prueba con 500 caracteres (solo letras minúsculas a-z) y verificar que la fábrica solo contenga 26 flyweights.
4. Mostrar estadísticas de memoria ahorrada comparando el número de objetos flyweight vs. el número de caracteres en el documento.

---

## 8. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Media |
| **Propósito** | Reducir el uso de memoria compartiendo objetos con estado similar |
| **Principio SOLID relacionado** | Principio de responsabilidad única (SRP) — separa estado intrínseco de extrínseco |
| **Uso en APIs reales** | Java `Integer.valueOf()` (caché de -128 a 127), `String.intern()`, renderizado de fuentes en editores de texto, videojuegos (partículas, árboles) |
| **Contraindicación principal** | No usarlo si hay pocos objetos o el estado compartido es insignificante frente a la complejidad añadida |

---

*El patrón Flyweight es fundamental en aplicaciones con restricciones de memoria y gráficos, como motores de videojuegos, editores de texto y simulaciones a gran escala. Su correcta implementación puede significar la diferencia entre una aplicación que escala y una que colapsa por falta de recursos.*

[Volver](/README.md)