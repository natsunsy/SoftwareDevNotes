# Patron Adapter

## 1. Descripcion

El patron **Adapter** (Adaptador) es un patron de diseno estructural que permite que dos interfaces incompatibles colaboren entre si. Actua como un traductor o intermediario que convierte la interfaz de una clase en la interfaz que el cliente espera.

> **Analogia**: Imagine que viaja de Estados Unidos a Europa y lleva su laptop con un enchufe de tres clavijas planas (tipo B). Al llegar al hotel, descubre que los tomacorrientes aceptan unicamente clavijas redondas (tipo C). En lugar de cambiar el enchufe de su laptop o el cableado del hotel, utiliza un *adaptador de viaje*: un dispositivo que se conecta al tomacorriente europeo por un extremo y recibe el enchufe americano por el otro. El adaptador no modifica ni la laptop ni el hotel, simplemente traduce entre ambos formatos.

## 2. Problema que resuelve

Cuando se integra un sistema existente con uno nuevo, es comun que las interfaces no coincidan:

- Una biblioteca externa expone metodos con nombres o firmas diferentes a los esperados.
- Un sistema legado utiliza un formato de datos incompatible con el nuevo sistema.
- Una clase retorna valores en una unidad de medida distinta a la requerida.

Modificar el codigo existente para que encaje con la nueva interfaz es riesgoso (puede romper otros modulos). Duplicar la logica de conversion en cada punto de uso genera **codigo repetido y fragil**. El patron Adapter centraliza la conversion en una sola clase, manteniendo ambos lados intactos.

## 3. Estructura

```
┌──────────────────────────────────────────────────┐
│                     CLIENT                       │
│          (depende unicamente de Target)          │
└────────────────────────┬─────────────────────────┘
                         │ usa
                         ▼
┌──────────────────────────────────────────────────┐
│             «interface» TARGET                   │
│  + request(): void                               │
└────────────────────────┬─────────────────────────┘
                         │ implementa
                         ▼
┌──────────────────────────────────────────────────┐
│                    ADAPTER                       │
│  - adaptee: Adaptee                              │
│  + request(): void         ┌──────────────────┐  │
│                            │     ADAPTEE      │  │
│   request() {              │                  │  │
│     adaptee ─────────────► │ + specificReq()  │  │
│       .specificRequest();  │                  │  │
│   }                        └──────────────────┘  │
└──────────────────────────────────────────────────┘
```

### Participantes

| Rol | Descripcion |
|---|---|
| **Target** | Define la interfaz que el cliente espera utilizar. Puede ser una interfaz o una clase abstracta. |
| **Adapter** | Implementa la interfaz Target y envuelve (wraps) una instancia de Adaptee. Traduce las llamadas del cliente en el formato que Adaptee entiende. |
| **Adaptee** | Clase existente con una interfaz incompatible que necesita ser integrada al sistema. No conoce al Adapter. |
| **Cliente** (*Client*) | Interactua exclusivamente con objetos que implementan la interfaz Target. |

## 4. ¿Cuándo usarlo?

- Cuando necesite integrar una clase existente cuya interfaz no coincide con la esperada por el resto del sistema.
- Cuando quiera reutilizar clases heredadas (*legacy*) sin modificar su codigo fuente.
- Cuando el sistema espere trabajar con una abstraccion comun y necesite incorporar clases con interfaces divergentes.
- Cuando necesite que varias clases con interfaces diferentes trabajen de forma uniforme (creando un adaptador para cada una).

## 5. ¿Cuándo NO usarlo?

- Si puede modificar directamente el Adaptee para que implemente la interfaz Target sin repercusiones.
- Si la interfaz de Adaptee es tan incompatible que el Adapter necesitaria reimplementar gran parte de la logica (considere refactorizar en su lugar).
- Si las diferencias entre Target y Adaptee son minimas (una simple renombracion de metodos); en ese caso, una capa de abstraccion tan ligera podria ser innecesaria.
- Si necesita adaptar multiples Adaptees con interfaces muy distintas — en ese caso el Adapter puede volverse demasiado complejo.

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela un sistema de alertas climaticas (`WeatherWarnings`) que procesa ciudades y emite alertas cuando la temperatura supera los 100 °F. El sistema funciona correctamente con ciudades norteamericanas (`NorthAmericanCity`) que reportan la temperatura en Fahrenheit, pero falla al procesar ciudades asiaticas (`AsianCity`) que reportan la temperatura en Celsius.

#### Sin el patrón

```java
// Archivo: City.java
public interface City {

    String getName();

    double getTemperature();

    String getTemperatureScale();

    void setHasWeatherWarning(boolean hasWarning);

    void setPostWarning(boolean postWarning);
}

// Archivo: NorthAmericanCity.java
public class NorthAmericanCity implements City {

    private final String name;
    private final double temperature;
    private boolean hasWeatherWarning;
    private boolean postWarning;

    public NorthAmericanCity(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getTemperatureScale() {
        return "Fahrenheit";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        this.postWarning = postWarning;
    }
}

// Archivo: AsianCity.java
public class AsianCity implements City {

    private final String name;
    private final double temperature;
    private boolean hasWeatherWarning;
    private boolean postWarning;

    public AsianCity(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getTemperatureScale() {
        return "Celsius";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        this.postWarning = postWarning;
    }
}

// Archivo: WeatherWarnings.java
public class WeatherWarnings {

    private static final double MAX_TEMPERATURE = 100.0;

    public void postWarning(City city) {
        double temperature = city.getTemperature();
        if (temperature > MAX_TEMPERATURE) {
            System.out.println("*** ALERT *** Heat warning for " + city.getName());
            System.out.println("    Temperature: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            System.out.println("Temperature in " + city.getName() +
                               " is within normal range.");
            System.out.println("    Current: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        WeatherWarnings weatherWarnings = new WeatherWarnings();

        NorthAmericanCity chicago = new NorthAmericanCity("Chicago", 105.0);
        AsianCity tokyo = new AsianCity("Tokyo", 40.0);

        System.out.println("=== Weather Warning System ===\n");

        System.out.println("[1] Processing North American city:");
        weatherWarnings.postWarning(chicago);

        System.out.println("\n[2] Processing Asian city:");
        weatherWarnings.postWarning(tokyo);
        // PROBLEM: Tokyo returns 40 (Celsius), but WeatherWarnings expects Fahrenheit.
        // 40 < 100, so NO warning is posted.
        // However, 40 C = 104 F, which SHOULD trigger a warning!
    }
}
```

**Problemas detectados**:
- `WeatherWarnings.postWarning()` espera temperaturas en Fahrenheit (umbral: 100 °F).
- `AsianCity` retorna temperaturas en Celsius. 40 °C se interpreta como 40 °F, muy por debajo del umbral.
- Esto produce un **falso negativo**: 40 °C equivale a 104 °F, que si deberia disparar la alerta.
- Sin el patron, el cliente deberia convertir manualmente la temperatura en cada punto de uso, duplicando logica y arriesgando errores de conversion.

#### Con el patrón

```java
// Archivo: City.java
public interface City {

    String getName();

    double getTemperature();

    String getTemperatureScale();

    void setHasWeatherWarning(boolean hasWarning);

    void setPostWarning(boolean postWarning);
}

// Archivo: NorthAmericanCity.java
public class NorthAmericanCity implements City {

    private final String name;
    private final double temperature;
    private boolean hasWeatherWarning;
    private boolean postWarning;

    public NorthAmericanCity(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getTemperatureScale() {
        return "Fahrenheit";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        this.postWarning = postWarning;
    }
}

// Archivo: AsianCity.java
public class AsianCity implements City {

    private final String name;
    private final double temperature;
    private boolean hasWeatherWarning;
    private boolean postWarning;

    public AsianCity(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getTemperatureScale() {
        return "Celsius";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        this.postWarning = postWarning;
    }
}

// Archivo: WeatherWarnings.java
public class WeatherWarnings {

    private static final double MAX_TEMPERATURE = 100.0;

    public void postWarning(City city) {
        double temperature = city.getTemperature();
        if (temperature > MAX_TEMPERATURE) {
            System.out.println("*** ALERT *** Heat warning for " + city.getName());
            System.out.println("    Temperature: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            System.out.println("Temperature in " + city.getName() +
                               " is within normal range.");
            System.out.println("    Current: " + temperature +
                               " " + city.getTemperatureScale());
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}

// Archivo: Adapter.java
public class Adapter implements City {

    private final AsianCity asianCity;

    public Adapter(AsianCity asianCity) {
        this.asianCity = asianCity;
    }

    @Override
    public String getName() {
        return asianCity.getName();
    }

    @Override
    public double getTemperature() {
        return (asianCity.getTemperature() * 9.0 / 5.0) + 32.0;
    }

    @Override
    public String getTemperatureScale() {
        return "Fahrenheit";
    }

    @Override
    public void setHasWeatherWarning(boolean hasWarning) {
        asianCity.setHasWeatherWarning(hasWarning);
    }

    @Override
    public void setPostWarning(boolean postWarning) {
        asianCity.setPostWarning(postWarning);
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        WeatherWarnings weatherWarnings = new WeatherWarnings();

        NorthAmericanCity chicago = new NorthAmericanCity("Chicago", 105.0);
        AsianCity tokyo = new AsianCity("Tokyo", 40.0);
        Adapter tokyoAdapter = new Adapter(tokyo);

        System.out.println("=== Weather Warning System (with Adapter) ===\n");

        System.out.println("[1] Processing North American city:");
        weatherWarnings.postWarning(chicago);

        System.out.println("\n[2] Processing Asian city via Adapter:");
        weatherWarnings.postWarning(tokyoAdapter);
        // 40 C is converted to 104 F. 104 > 100, so warning IS correctly posted.
    }
}
```

**Beneficios obtenidos**:
- `AsianCity` no se modifica: permanece trabajando en Celsius.
- `WeatherWarnings` no se modifica: sigue esperando Fahrenheit.
- La conversion de Celsius a Fahrenheit esta centralizada en `Adapter`.
- Si manana se agrega una ciudad europea con la misma incompatibilidad, se reutiliza el mismo Adapter.
- El cliente trabaja con la interfaz `City` de forma homogenea.

### 6.2 Ejemplo en Node.js

#### Sin el patron

```javascript
// Archivo: city.js
class City {

    getName() {
        throw new Error('Method not implemented');
    }

    getTemperature() {
        throw new Error('Method not implemented');
    }

    getTemperatureScale() {
        throw new Error('Method not implemented');
    }

    setHasWeatherWarning(hasWarning) {
        throw new Error('Method not implemented');
    }

    setPostWarning(postWarning) {
        throw new Error('Method not implemented');
    }
}

module.exports = City;

// Archivo: northAmericanCity.js
const City = require('./city');

class NorthAmericanCity extends City {

    constructor(name, temperature) {
        super();
        this.name = name;
        this.temperature = temperature;
        this.hasWeatherWarning = false;
        this.postWarning = false;
    }

    getName() {
        return this.name;
    }

    getTemperature() {
        return this.temperature;
    }

    getTemperatureScale() {
        return 'Fahrenheit';
    }

    setHasWeatherWarning(hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    setPostWarning(postWarning) {
        this.postWarning = postWarning;
    }
}

module.exports = NorthAmericanCity;

// Archivo: asianCity.js
const City = require('./city');

class AsianCity extends City {

    constructor(name, temperature) {
        super();
        this.name = name;
        this.temperature = temperature;
        this.hasWeatherWarning = false;
        this.postWarning = false;
    }

    getName() {
        return this.name;
    }

    getTemperature() {
        return this.temperature;
    }

    getTemperatureScale() {
        return 'Celsius';
    }

    setHasWeatherWarning(hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    setPostWarning(postWarning) {
        this.postWarning = postWarning;
    }
}

module.exports = AsianCity;

// Archivo: weatherWarnings.js
class WeatherWarnings {

    static MAX_TEMPERATURE = 100.0;

    postWarning(city) {
        const temperature = city.getTemperature();
        if (temperature > WeatherWarnings.MAX_TEMPERATURE) {
            console.log(`*** ALERT *** Heat warning for ${city.getName()}`);
            console.log(`    Temperature: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            console.log(`Temperature in ${city.getName()} is within normal range.`);
            console.log(`    Current: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}

module.exports = WeatherWarnings;

// Archivo: index.js
const NorthAmericanCity = require('./northAmericanCity');
const AsianCity = require('./asianCity');
const WeatherWarnings = require('./weatherWarnings');

const weatherWarnings = new WeatherWarnings();

const chicago = new NorthAmericanCity('Chicago', 105.0);
const tokyo = new AsianCity('Tokyo', 40.0);

console.log('=== Weather Warning System ===\n');

console.log('[1] Processing North American city:');
weatherWarnings.postWarning(chicago);

console.log('\n[2] Processing Asian city:');
weatherWarnings.postWarning(tokyo);
// PROBLEM: Tokyo returns 40 (Celsius), but WeatherWarnings expects Fahrenheit.
// 40 < 100, so NO warning is posted.
// However, 40 C = 104 F, which SHOULD trigger a warning!
```

**Problemas**: Identicos a la version Java — las temperaturas en Celsius no son interpretadas correctamente por el sistema de alertas, produciendo falsos negativos. Cualquier intento de corregirlo manualmente esparce la logica de conversion por todo el codigo cliente.

#### Con el patron

```javascript
// Archivo: city.js
class City {

    getName() {
        throw new Error('Method not implemented');
    }

    getTemperature() {
        throw new Error('Method not implemented');
    }

    getTemperatureScale() {
        throw new Error('Method not implemented');
    }

    setHasWeatherWarning(hasWarning) {
        throw new Error('Method not implemented');
    }

    setPostWarning(postWarning) {
        throw new Error('Method not implemented');
    }
}

module.exports = City;

// Archivo: northAmericanCity.js
const City = require('./city');

class NorthAmericanCity extends City {

    constructor(name, temperature) {
        super();
        this.name = name;
        this.temperature = temperature;
        this.hasWeatherWarning = false;
        this.postWarning = false;
    }

    getName() {
        return this.name;
    }

    getTemperature() {
        return this.temperature;
    }

    getTemperatureScale() {
        return 'Fahrenheit';
    }

    setHasWeatherWarning(hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    setPostWarning(postWarning) {
        this.postWarning = postWarning;
    }
}

module.exports = NorthAmericanCity;

// Archivo: asianCity.js
const City = require('./city');

class AsianCity extends City {

    constructor(name, temperature) {
        super();
        this.name = name;
        this.temperature = temperature;
        this.hasWeatherWarning = false;
        this.postWarning = false;
    }

    getName() {
        return this.name;
    }

    getTemperature() {
        return this.temperature;
    }

    getTemperatureScale() {
        return 'Celsius';
    }

    setHasWeatherWarning(hasWarning) {
        this.hasWeatherWarning = hasWarning;
    }

    setPostWarning(postWarning) {
        this.postWarning = postWarning;
    }
}

module.exports = AsianCity;

// Archivo: weatherWarnings.js
class WeatherWarnings {

    static MAX_TEMPERATURE = 100.0;

    postWarning(city) {
        const temperature = city.getTemperature();
        if (temperature > WeatherWarnings.MAX_TEMPERATURE) {
            console.log(`*** ALERT *** Heat warning for ${city.getName()}`);
            console.log(`    Temperature: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(true);
            city.setPostWarning(true);
        } else {
            console.log(`Temperature in ${city.getName()} is within normal range.`);
            console.log(`    Current: ${temperature} ${city.getTemperatureScale()}`);
            city.setHasWeatherWarning(false);
            city.setPostWarning(false);
        }
    }
}

module.exports = WeatherWarnings;

// Archivo: adapter.js
const City = require('./city');
const AsianCity = require('./asianCity');

class Adapter extends City {

    constructor(asianCity) {
        super();
        this.asianCity = asianCity;
    }

    getName() {
        return this.asianCity.getName();
    }

    getTemperature() {
        return (this.asianCity.getTemperature() * 9.0 / 5.0) + 32.0;
    }

    getTemperatureScale() {
        return 'Fahrenheit';
    }

    setHasWeatherWarning(hasWarning) {
        this.asianCity.setHasWeatherWarning(hasWarning);
    }

    setPostWarning(postWarning) {
        this.asianCity.setPostWarning(postWarning);
    }
}

module.exports = Adapter;

// Archivo: index.js
const NorthAmericanCity = require('./northAmericanCity');
const AsianCity = require('./asianCity');
const WeatherWarnings = require('./weatherWarnings');
const Adapter = require('./adapter');

const weatherWarnings = new WeatherWarnings();

const chicago = new NorthAmericanCity('Chicago', 105.0);
const tokyo = new AsianCity('Tokyo', 40.0);
const tokyoAdapter = new Adapter(tokyo);

console.log('=== Weather Warning System (with Adapter) ===\n');

console.log('[1] Processing North American city:');
weatherWarnings.postWarning(chicago);

console.log('\n[2] Processing Asian city via Adapter:');
weatherWarnings.postWarning(tokyoAdapter);
// 40 C is converted to 104 F. 104 > 100, so warning IS correctly posted.
```

**Beneficios**: El Adapter centraliza la conversion de unidades. Ni el sistema de alertas ni `AsianCity` requieren modificaciones. El cliente maneja todas las ciudades a traves de la misma interfaz `City`.

---

## 7. Ejercicio propuesto

Implemente un `PaymentAdapter` que permita a un nuevo sistema de procesamiento de pagos utilizar un sistema legado. El nuevo sistema espera trabajar con la interfaz `PaymentProcessor`, mientras que el sistema legado (`OldPaymentSystem`) expone una interfaz incompatible.

| Componente | Metodo | Descripcion |
|---|---|---|
| `PaymentProcessor` *(Target)* | `makePayment(amount, cardDetails)` | Interfaz que el nuevo sistema espera. `cardDetails` es un objeto con `cardNumber` y `expiryDate`. |
| `OldPaymentSystem` *(Adaptee)* | `processCheck(cardNumber, expiryDate, amount)` | Sistema legado que procesa pagos mediante cheques. |
| `PaymentAdapter` *(Adapter)* | — *(a implementar)* | Debe implementar `PaymentProcessor` y delegar en `OldPaymentSystem`. |

El cliente debe poder realizar un pago usando exclusivamente `PaymentProcessor.makePayment()`.

### Archivos de inicio

```java
// Java: archivos base en 02-adapter/ejercicio/java/

// CardDetails.java
public class CardDetails {

    private final String cardNumber;
    private final String expiryDate;

    public CardDetails(String cardNumber, String expiryDate) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}

// PaymentProcessor.java
public interface PaymentProcessor {

    void makePayment(double amount, CardDetails cardDetails);
}

// OldPaymentSystem.java
public class OldPaymentSystem {

    public void processCheck(String cardNumber, String expiryDate, double amount) {
        System.out.println("Processing payment of $" + amount +
                           " with card: " + cardNumber);
        System.out.println("Expiry: " + expiryDate);
        System.out.println("[OldPaymentSystem] Transaction completed via check processing.");
    }
}
```

```javascript
// Node.js: archivos base en 02-adapter/ejercicio/nodejs/

// paymentProcessor.js
class PaymentProcessor {

    makePayment(amount, cardDetails) {
        throw new Error('Method not implemented');
    }
}

module.exports = PaymentProcessor;

// oldPaymentSystem.js
class OldPaymentSystem {

    processCheck(cardNumber, expiryDate, amount) {
        console.log(`Processing payment of $${amount} with card: ${cardNumber}`);
        console.log(`Expiry: ${expiryDate}`);
        console.log('[OldPaymentSystem] Transaction completed via check processing.');
    }
}

module.exports = OldPaymentSystem;
```

**Tareas**:
1. Implemente la clase `PaymentAdapter` (Java) o `paymentAdapter.js` (Node.js) que implemente `PaymentProcessor` y envuelva `OldPaymentSystem`.
2. Escriba un `Client.java` / `index.js` que demuestre el pago usando exclusivamente `makePayment()`.

---

## 8. Resumen

| Aspecto | Evaluacion |
|---|---|
| **Complejidad** | Baja |
| **Proposito** | Permitir que interfaces incompatibles colaboren sin modificar el codigo existente |
| **Principio SOLID relacionado** | Principio de inversion de dependencias (DIP) — el cliente depende de la abstraccion Target, no del Adaptee concreto |
| **Uso en APIs reales** | `InputStreamReader` en Java (adapta `InputStream` a `Reader`), adaptadores de bases de datos (JDBC), wrappers de librerias de terceros |
| **Contraindicacion principal** | No debe usarse para parchar disenos mal planificados cuando es posible refactorizar el Adaptee |

---

*El patron Adapter es uno de los patrones mas utilizados en la practica, especialmente en integracion de sistemas legados y consumo de APIs externas. Su simplicidad lo convierte en una herramienta indispensable en el arsenal de cualquier desarrollador.*

[Volver](/README.md)