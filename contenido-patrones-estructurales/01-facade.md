# Patrón Facade

## 1. Descripción

El patrón **Facade** (Fachada) es un patrón de diseño estructural que proporciona una interfaz unificada y simplificada para un conjunto de interfaces en un subsistema. Define una clase de nivel superior que oculta la complejidad subyacente y facilita el uso del subsistema por parte del cliente.

> **Analogía**: Piense en el botón de encendido de una computadora. Cuando usted presiona ese único botón, internamente la fuente de poder se activa, el BIOS se carga, el sistema operativo arranca, los controladores se inicializan, y la interfaz gráfica aparece. El botón de encendido actúa como una *facade* que oculta toda la complejidad del arranque del sistema detrás de una operación simple.

## 2. Problema que resuelve

Cuando un sistema crece, tiende a dividirse en múltiples subsistemas especializados. Sin una facade, el cliente debe:

- Conocer todas las clases del subsistema y sus interrelaciones.
- Invocar múltiples métodos en un orden específico.
- Manejar las dependencias entre los subsistemas manualmente.

Esto genera **alto acoplamiento** y hace que el código cliente sea frágil ante cambios en los subsistemas.

## 3. Estructura

```
┌─────────────────────────────────────────────────────┐
│                    CLIENT                           │
│           (solo depende de Facade)                  │
└───────────────────────┬─────────────────────────────┘
                        │ usa
                        ▼
┌─────────────────────────────────────────────────────┐
│                    FACADE                           │
│  + operacionSimplificada(): void                    │
│                                                     │
│  coordina ▼          ▼           ▼                  │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐             │
│  │Subsistema│ │Subsistema│ │Subsistema│             │
│  │    A     │ │    B     │ │    C     │             │
│  └──────────┘ └──────────┘ └──────────┘             │
└─────────────────────────────────────────────────────┘
```

### Participantes

| Rol | Descripción |
|---|---|
| **Facade** | Clase que conoce qué subsistemas son responsables de cada petición y delega las llamadas apropiadas. |
| **Subsistemas** (*Subsystem classes*) | Implementan la funcionalidad real. La facade las coordina, pero no las reemplaza. |
| **Cliente** (*Client*) | Interactúa únicamente con la facade, sin conocer los detalles internos de los subsistemas. |

## 4. ¿Cuándo usarlo?

- Cuando necesite una interfaz simple para un sistema complejo.
- Cuando existan muchas dependencias entre clientes y clases de implementación.
- Cuando desee estratificar un sistema: use facades como puntos de entrada a cada capa.
- Cuando los subsistemas sean difíciles de usar directamente debido a su complejidad.

## 5. ¿Cuándo NO usarlo?

- Si el subsistema ya es simple y no requiere simplificación adicional.
- Si los clientes necesitan acceso directo y granular a las funcionalidades de los subsistemas.
- Si la facade se convierte en un **God Object** que centraliza demasiada lógica de negocio.
- Si la complejidad añadida por la facade supera los beneficios de simplificación.

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela un sistema de reserva de vacaciones con tres subsistemas: `Hotel`, `Flight` y `CarRental`. El cliente debe coordinar manualmente las reservas.

#### Sin el patrón

```java
// Archivo: Hotel.java
public class Hotel {

    public void bookHotel(String checkInDate, String checkOutDate) {
        System.out.println("Hotel reservado del " + checkInDate +
                           " al " + checkOutDate);
    }
}

// Archivo: Flight.java
public class Flight {

    public void bookOutwardFlight(String date) {
        System.out.println("Vuelo de ida reservado para el " + date);
    }

    public void bookReturnFlight(String date) {
        System.out.println("Vuelo de regreso reservado para el " + date);
    }
}

// Archivo: CarRental.java
public class CarRental {

    public void bookCarRental(String startDate, String endDate) {
        System.out.println("Alquiler de auto reservado del " +
                           startDate + " al " + endDate);
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Flight flight = new Flight();
        CarRental carRental = new CarRental();

        String checkIn = "2025-06-15";
        String checkOut = "2025-06-22";

        // El cliente debe coordinar manualmente cada subsistema
        hotel.bookHotel(checkIn, checkOut);
        flight.bookOutwardFlight(checkIn);
        flight.bookReturnFlight(checkOut);
        carRental.bookCarRental(checkIn, checkOut);
    }
}
```

**Problemas detectados**:
- El cliente conoce y depende directamente de tres subsistemas distintos.
- Si se añade un nuevo subsistema (ej. `TravelInsurance`), el cliente debe modificarse.
- Si cambia la API de algún subsistema, se rompen todos los clientes.
- La secuencia de llamadas está dispersa y no hay garantía de consistencia.

#### Con el patrón

```java
// Archivo: Hotel.java
public class Hotel {

    public void bookHotel(String checkInDate, String checkOutDate) {
        System.out.println("Hotel reservado del " + checkInDate +
                           " al " + checkOutDate);
    }
}

// Archivo: Flight.java
public class Flight {

    public void bookOutwardFlight(String date) {
        System.out.println("Vuelo de ida reservado para el " + date);
    }

    public void bookReturnFlight(String date) {
        System.out.println("Vuelo de regreso reservado para el " + date);
    }
}

// Archivo: CarRental.java
public class CarRental {

    public void bookCarRental(String startDate, String endDate) {
        System.out.println("Alquiler de auto reservado del " +
                           startDate + " al " + endDate);
    }
}

// Archivo: VacationFacade.java
public class VacationFacade {

    private final Hotel hotel;
    private final Flight flight;
    private final CarRental carRental;

    public VacationFacade() {
        this.hotel = new Hotel();
        this.flight = new Flight();
        this.carRental = new CarRental();
    }

    public void book(String checkInDate, String checkOutDate) {
        hotel.bookHotel(checkInDate, checkOutDate);
        flight.bookOutwardFlight(checkInDate);
        flight.bookReturnFlight(checkOutDate);
        carRental.bookCarRental(checkInDate, checkOutDate);
        System.out.println("\n--- Vacaciones reservadas con exito ---");
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        VacationFacade vacationFacade = new VacationFacade();

        // El cliente realiza UNA sola llamada
        vacationFacade.book("2025-06-15", "2025-06-22");
    }
}
```

**Beneficios obtenidos**:
- El cliente solo depende de `VacationFacade`, no de los tres subsistemas.
- La secuencia de reserva está centralizada y garantiza consistencia.
- Si se añade `TravelInsurance`, solo se modifica la facade, no los clientes.
- Si cambia la API de un subsistema, solo se ajusta la facade.

### 6.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: hotel.js
class Hotel {
    bookHotel(checkInDate, checkOutDate) {
        console.log(`Hotel reservado del ${checkInDate} al ${checkOutDate}`);
    }
}

module.exports = Hotel;

// Archivo: flight.js
class Flight {
    bookOutwardFlight(date) {
        console.log(`Vuelo de ida reservado para el ${date}`);
    }

    bookReturnFlight(date) {
        console.log(`Vuelo de regreso reservado para el ${date}`);
    }
}

module.exports = Flight;

// Archivo: carRental.js
class CarRental {
    bookCarRental(startDate, endDate) {
        console.log(`Alquiler de auto reservado del ${startDate} al ${endDate}`);
    }
}

module.exports = CarRental;

// Archivo: index.js
const Hotel = require('./hotel');
const Flight = require('./flight');
const CarRental = require('./carRental');

const hotel = new Hotel();
const flight = new Flight();
const carRental = new CarRental();

const checkIn = '2025-06-15';
const checkOut = '2025-06-22';

// El cliente coordina manualmente cada subsistema
hotel.bookHotel(checkIn, checkOut);
flight.bookOutwardFlight(checkIn);
flight.bookReturnFlight(checkOut);
carRental.bookCarRental(checkIn, checkOut);
```

**Problemas**: Idénticos a la versión Java — alto acoplamiento, fragilidad ante cambios y falta de centralización.

#### Con el patrón

```javascript
// Archivo: hotel.js
class Hotel {
    bookHotel(checkInDate, checkOutDate) {
        console.log(`Hotel reservado del ${checkInDate} al ${checkOutDate}`);
    }
}

module.exports = Hotel;

// Archivo: flight.js
class Flight {
    bookOutwardFlight(date) {
        console.log(`Vuelo de ida reservado para el ${date}`);
    }

    bookReturnFlight(date) {
        console.log(`Vuelo de regreso reservado para el ${date}`);
    }
}

module.exports = Flight;

// Archivo: carRental.js
class CarRental {
    bookCarRental(startDate, endDate) {
        console.log(`Alquiler de auto reservado del ${startDate} al ${endDate}`);
    }
}

module.exports = CarRental;

// Archivo: vacationFacade.js
const Hotel = require('./hotel');
const Flight = require('./flight');
const CarRental = require('./carRental');

class VacationFacade {
    constructor() {
        this.hotel = new Hotel();
        this.flight = new Flight();
        this.carRental = new CarRental();
    }

    book(checkInDate, checkOutDate) {
        this.hotel.bookHotel(checkInDate, checkOutDate);
        this.flight.bookOutwardFlight(checkInDate);
        this.flight.bookReturnFlight(checkOutDate);
        this.carRental.bookCarRental(checkInDate, checkOutDate);
        console.log('\n--- Vacaciones reservadas con éxito ---');
    }
}

module.exports = VacationFacade;

// Archivo: index.js
const VacationFacade = require('./vacationFacade');

const vacationFacade = new VacationFacade();
vacationFacade.book('2025-06-15', '2025-06-22');
```

**Beneficios**: Una única dependencia, la secuencia de pasos está encapsulada y el cliente es inmune a cambios en los subsistemas.

---

## 7. Ejercicio propuesto

Implemente una facade `ComputerFacade` que simplifique el proceso de arranque de una computadora. Los subsistemas son:

| Subsistema | Responsabilidad |
|---|---|
| `PowerSupply` | `turnOn()`, `turnOff()` |
| `CPU` | `start()`, `executeBootLoader()` |
| `Memory` | `initialize()`, `test()` |
| `HardDrive` | `readBootSector()` |

El cliente debe poder iniciar la computadora con una sola llamada `computer.start()` y apagarla con `computer.shutdown()`.

### Archivos de inicio

```java
// Java: archivos base en 01-facade/ejercicio/java/
public class PowerSupply {
    public void turnOn() { System.out.println("Fuente de poder encendida."); }
    public void turnOff() { System.out.println("Fuente de poder apagada."); }
}

public class CPU {
    public void start() { System.out.println("CPU iniciada."); }
    public void executeBootLoader() { System.out.println("Boot loader ejecutado."); }
    public void shutdown() { System.out.println("CPU detenida."); }
}

public class Memory {
    public void initialize() { System.out.println("Memoria inicializada."); }
    public void test() { System.out.println("Prueba de memoria completada."); }
}

public class HardDrive {
    public byte[] readBootSector() {
        System.out.println("Leyendo sector de arranque...");
        return new byte[512];
    }
}
```

```javascript
// Node.js: archivos base en 01-facade/ejercicio/nodejs/
class PowerSupply {
    turnOn() { console.log('Fuente de poder encendida.'); }
    turnOff() { console.log('Fuente de poder apagada.'); }
}

class CPU {
    start() { console.log('CPU iniciada.'); }
    executeBootLoader() { console.log('Boot loader ejecutado.'); }
    shutdown() { console.log('CPU detenida.'); }
}

class Memory {
    initialize() { console.log('Memoria inicializada.'); }
    test() { console.log('Prueba de memoria completada.'); }
}

class HardDrive {
    readBootSector() {
        console.log('Leyendo sector de arranque...');
        return Buffer.alloc(512);
    }
}
```

---

## 8. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Baja |
| **Propósito** | Simplificar el uso de sistemas complejos |
| **Principio SOLID relacionado** | Principio de responsabilidad única (SRP) — la facade centraliza la coordinación |
| **Uso en APIs reales** | JDBC `DataSource`, frameworks web, librerías de logging |
| **Contraindicación principal** | No debe usarse como excusa para crear *God Objects* |

---

*El patrón Facade es frecuentemente la puerta de entrada al estudio de patrones estructurales por su simplicidad conceptual y su amplia aplicabilidad en sistemas reales.*

[Volver](/README.md)