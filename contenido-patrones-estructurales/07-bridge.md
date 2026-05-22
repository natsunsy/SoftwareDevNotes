# Patrón Bridge

## 1. Descripción

El patrón **Bridge** (Puente) es un patrón de diseño estructural que separa una abstracción de su implementación, permitiendo que ambas puedan variar y evolucionar de forma independiente. En lugar de usar herencia directa para combinar variantes, Bridge utiliza composición: la abstracción contiene una referencia a la implementación y delega en ella el trabajo concreto.

> **Analogía**: Piense en un control remoto universal. El control remoto (la *abstracción*) define operaciones como `encender()`, `subirVolumen()` o `cambiarCanal()`. La televisión (la *implementación*) ejecuta físicamente esas operaciones. Lo crucial es que el mismo control remoto funciona con cualquier marca de televisor — Sony, LG, Samsung — porque la interfaz entre ambos está estandarizada. Si mañana compra un televisor nuevo, no necesita cambiar el control. Si diseña un control más avanzado, funciona con su televisor actual. El puente entre control y televisor es lo que permite que ambos evolucionen por separado.

## 2. Problema que resuelve

Cuando dos dimensiones de un dominio varían de forma independiente, usar herencia tradicional produce una **explosión combinatoria de clases**. Imagine un sistema de mensajería con:

- **Tipos de mensaje**: `TextMessage`, `EmailMessage`
- **Plataformas de envío**: `SMS`, `WhatsApp`, `Telegram`

Con herencia, necesitaría una subclase por cada combinación:

```
TextMessageSMS, TextMessageWhatsApp, TextMessageTelegram,
EmailMessageSMS, EmailMessageWhatsApp, EmailMessageTelegram
```

Esto son `M × N = 2 × 3 = 6 clases`. Si se añade un nuevo tipo (`VoiceMessage`), hay que crear **3 clases más**. Si se añade una nueva plataforma (`Signal`), hay que crear **3 clases más** (una por cada tipo de mensaje existente). El crecimiento es multiplicativo: `M tipos × N plataformas` clases.

Además, algunas combinaciones ni siquiera tienen sentido en el dominio (¿enviar un correo electrónico por SMS?), pero la estructura de herencia las fuerza a existir o a ser clases abstractas vacías.

## 3. Estructura

```
┌──────────────────────────────────────────────────────────────┐
│                         CLIENT                               │
└────────────────────────────┬─────────────────────────────────┘
                             │
                             ▼
┌──────────────────────────────────────────────────────────────┐
│                     ABSTRACTION                              │
│                  Message (abstract)                          │
│  - platform: Platform                                       │
│  + send(content: String): void                              │
│  + setPlatform(Platform): void                              │
└──────┬───────────────────────────────────────┬───────────────┘
       │ hereda                                │ usa (composición)
       ▼                                       ▼
┌──────────────────┐          ┌─────────────────────────────────┐
│ REFINED          │          │ IMPLEMENTOR                     │
│ ABSTRACTION      │          │ Platform <<interface>>          │
│                  │          │ + execute(content: String): void│
│ TextMessage      │          └──────────┬──────────────────────┘
│ EmailMessage     │                implements
└──────────────────┘          ┌──────────┼──────────┐
                              ▼          ▼          ▼
                     ┌──────────┐ ┌──────────┐ ┌──────────┐
                     │   SMS    │ │ WhatsApp │ │ Telegram │
                     │ Platform │ │ Platform │ │ Platform │
                     └──────────┘ └──────────┘ └──────────┘
```

### Participantes

| Rol | Descripción |
|---|---|
| **Abstraction** (`Message`) | Define la interfaz de alto nivel. Mantiene una referencia al `Implementor` y delega en él el trabajo concreto. |
| **RefinedAbstraction** (`TextMessage`, `EmailMessage`) | Extiende la abstracción base, añadiendo variaciones específicas sin modificar la interfaz. |
| **Implementor** (`Platform`) | Define la interfaz para las clases de implementación. Generalmente es más primitiva que la abstracción. |
| **ConcreteImplementor** (`SMSPlatform`, `WhatsAppPlatform`, `TelegramPlatform`) | Implementa la interfaz del `Implementor` con comportamientos concretos para cada plataforma. |

## 4. Bridge vs Adapter

Esta es una de las confusiones más frecuentes al estudiar patrones estructurales, ya que ambos utilizan composición para delegar trabajo. La diferencia fundamental está en la **intención** y el **momento de aplicación**:

| Criterio | Bridge | Adapter |
|---|---|---|
| **Intención** | Separar una abstracción de su implementación para que ambas varíen independientemente. | Hacer que dos interfaces incompatibles puedan colaborar. |
| **Momento de diseño** | Se planifica **antes** de que el sistema crezca, como decisión de arquitectura. | Se aplica **después** de que las interfaces ya existen y son incompatibles. |
| **Propósito** | **Preventivo**: evitar la explosión combinatoria de clases. | **Correctivo**: reconciliar APIs que no encajan. |
| **Enfoque** | Ambas partes (abstracción e implementación) se diseñan para evolucionar. | Una parte se adapta a la otra sin modificar su código fuente. |
| **Ejemplo** | Un `Message` puede usar cualquier `Platform`. Ambas jerarquías crecen por separado. | Un sistema legacy (`OldPaymentGateway`) se adapta a una nueva interfaz (`PaymentProcessor`). |

> **Regla mnemotécnica**: Bridge se construye *desde el principio* para tender puentes entre jerarquías que se sabe que van a variar. Adapter se coloca *a posteriori* como un parche para conectar lo que ya existe pero no encaja.

## 5. ¿Cuándo usarlo?

- Cuando identifique **dos o más dimensiones ortogonales** que varían de forma independiente (ej. tipo de mensaje × plataforma de envío, forma geométrica × motor de renderizado).
- Cuando la herencia tradicional produzca una **explosión combinatoria** de subclases (`M × N` clases).
- Cuando quiera que tanto la abstracción como la implementación puedan ser **extendidas mediante subclases** sin afectarse mutuamente.
- Cuando necesite **ocultar los detalles de implementación** al cliente (el cliente solo conoce la abstracción).
- Cuando varias implementaciones deban **compartirse entre múltiples objetos** (la misma plataforma puede ser usada por diferentes tipos de mensaje).

## 6. ¿Cuándo NO usarlo?

- Si solo existe **una dimensión de variación**. Si los mensajes solo se envían por una plataforma, no hay puente que tender.
- Si la implementación es **fija y nunca cambiará**. Añadir una capa de indirección en ese caso solo agrega complejidad innecesaria.
- Si las abstracciones y las implementaciones están **fuertemente acopladas por naturaleza** (ej. una `WindowsButton` nunca podrá usar un renderer de `Linux`).
- Si el número de combinaciones es **reducido y estable** (2×2 = 4 clases puede ser aceptable sin el patrón).
- Si el rendimiento es **crítico** y la indirección extra del puente resulta inaceptable (raro en aplicaciones modernas, pero posible en sistemas embebidos).

## 7. Ejemplos

### 7.1 Ejemplo en Java

El siguiente ejemplo modela un sistema de envío de mensajes. La abstracción representa el **tipo de mensaje** (`TextMessage`, `EmailMessage`) y la implementación representa la **plataforma de envío** (`SMS`, `WhatsApp`, `Telegram`).

#### Sin el patrón

```java
// Archivo: sin-patron/TextMessageSMS.java
public class TextMessageSMS {

    public void send(String content) {
        System.out.println("[SMS] Enviando mensaje de texto: " + content);
    }
}

// Archivo: sin-patron/TextMessageWhatsApp.java
public class TextMessageWhatsApp {

    public void send(String content) {
        System.out.println("[WhatsApp] Enviando mensaje de texto: " + content);
    }
}

// Archivo: sin-patron/TextMessageTelegram.java
public class TextMessageTelegram {

    public void send(String content) {
        System.out.println("[Telegram] Enviando mensaje de texto: " + content);
    }
}

// Archivo: sin-patron/EmailMessageSMS.java
// INCORRECTO: enviar un email por SMS no tiene sentido,
// pero la herencia fuerza esta combinación a existir
public class EmailMessageSMS {

    public void send(String content) {
        System.out.println("[SMS] Enviando email (??): " + content);
    }
}

// Archivo: sin-patron/EmailMessageWhatsApp.java
public class EmailMessageWhatsApp {

    public void send(String content) {
        System.out.println("[WhatsApp] Enviando email: " + content);
    }
}

// Archivo: sin-patron/Client.java
public class Client {

    public static void main(String[] args) {
        // El cliente debe conocer e instanciar la clase exacta
        // para cada combinación de tipo + plataforma
        TextMessageSMS textSMS = new TextMessageSMS();
        textSMS.send("Hola por SMS");

        TextMessageWhatsApp textWA = new TextMessageWhatsApp();
        textWA.send("Hola por WhatsApp");

        TextMessageTelegram textTG = new TextMessageTelegram();
        textTG.send("Hola por Telegram");

        EmailMessageWhatsApp emailWA = new EmailMessageWhatsApp();
        emailWA.send("Reporte mensual por WhatsApp");

        // Si se añade VoiceMessage, hay que crear 3 clases más.
        // Si se añade Signal como plataforma, hay que crear 3 clases más.
        // Crecimiento: M tipos × N plataformas = explosión combinatoria
    }
}
```

**Problemas detectados**:
- **Explosión de clases**: `2 tipos × 3 plataformas = 6 clases`. Con 4 tipos y 5 plataformas serían 20 clases.
- **Combinaciones sin sentido**: `EmailMessageSMS` existe porque la herencia obliga a cubrir toda la matriz.
- **Código duplicado**: La lógica de envío de cada plataforma (`[SMS]`, `[WhatsApp]`, `[Telegram]`) se repite en cada tipo de mensaje.
- **Difícil de extender**: Añadir un nuevo tipo o plataforma requiere crear `N` o `M` clases nuevas respectivamente.
- **Cliente fuertemente acoplado**: Debe conocer e instanciar la clase específica para cada combinación.

#### Con el patrón

```java
// Archivo: con-patron/Platform.java
public interface Platform {
    void execute(String content, String messageType);
}

// Archivo: con-patron/SMSPlatform.java
public class SMSPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[SMS] Enviando " + messageType + ": " + content);
    }
}

// Archivo: con-patron/WhatsAppPlatform.java
public class WhatsAppPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[WhatsApp] Enviando " + messageType + ": " + content);
    }
}

// Archivo: con-patron/TelegramPlatform.java
public class TelegramPlatform implements Platform {

    @Override
    public void execute(String content, String messageType) {
        System.out.println("[Telegram] Enviando " + messageType + ": " + content);
    }
}

// Archivo: con-patron/Message.java
public abstract class Message {

    protected Platform platform;

    public Message(Platform platform) {
        this.platform = platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public abstract void send(String content);
}

// Archivo: con-patron/TextMessage.java
public class TextMessage extends Message {

    public TextMessage(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String content) {
        System.out.print("[Texto] ");
        platform.execute(content, "mensaje de texto");
    }
}

// Archivo: con-patron/EmailMessage.java
public class EmailMessage extends Message {

    public EmailMessage(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String content) {
        System.out.print("[Email] ");
        platform.execute(content, "correo electronico");
    }
}

// Archivo: con-patron/Client.java
public class Client {

    public static void main(String[] args) {
        Platform sms = new SMSPlatform();
        Platform whatsApp = new WhatsAppPlatform();
        Platform telegram = new TelegramPlatform();

        // Cualquier tipo de mensaje con cualquier plataforma
        Message textBySMS = new TextMessage(sms);
        textBySMS.send("Hola por SMS");

        Message textByWA = new TextMessage(whatsApp);
        textByWA.send("Hola por WhatsApp");

        Message textByTG = new TextMessage(telegram);
        textByTG.send("Hola por Telegram");

        Message emailByWA = new EmailMessage(whatsApp);
        emailByWA.send("Reporte mensual");

        // Cambiar plataforma en tiempo de ejecución
        Message dynamicMessage = new TextMessage(sms);
        dynamicMessage.send("Usando SMS...");
        dynamicMessage.setPlatform(telegram);
        dynamicMessage.send("Ahora usando Telegram!");

        // NUEVO: añadir VoiceMessage es 1 sola clase (no 3).
        // NUEVO: añadir Signal es 1 sola clase (no 2+).
    }
}
```

**Salida esperada**:
```
[Texto] [SMS] Enviando mensaje de texto: Hola por SMS
[Texto] [WhatsApp] Enviando mensaje de texto: Hola por WhatsApp
[Texto] [Telegram] Enviando mensaje de texto: Hola por Telegram
[Email] [WhatsApp] Enviando correo electronico: Reporte mensual
[Texto] [SMS] Enviando mensaje de texto: Usando SMS...
[Texto] [Telegram] Enviando mensaje de texto: Ahora usando Telegram!
```

**Beneficios obtenidos**:
- **Crecimiento aditivo**: `M tipos + N plataformas` clases en lugar de `M × N`. 5 clases vs 6 en este caso; con 4 tipos y 5 plataformas serían 9 vs 20.
- **Sin combinaciones forzadas**: No existe `EmailMessageSMS` porque `EmailMessage` recibe cualquier `Platform` válida como parámetro.
- **Reutilización de código**: La lógica de cada plataforma se escribe una sola vez en su `ConcreteImplementor`.
- **Extensibilidad**: Añadir un nuevo tipo de mensaje es **1 clase**. Añadir una nueva plataforma es **1 clase**.
- **Cambio en runtime**: Se puede cambiar la plataforma de un mensaje sin recrear el objeto (`setPlatform()`).

### 7.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: sin-patron/textMessageSMS.js
class TextMessageSMS {
    send(content) {
        console.log(`[SMS] Enviando mensaje de texto: ${content}`);
    }
}

module.exports = TextMessageSMS;

// Archivo: sin-patron/textMessageWhatsApp.js
class TextMessageWhatsApp {
    send(content) {
        console.log(`[WhatsApp] Enviando mensaje de texto: ${content}`);
    }
}

module.exports = TextMessageWhatsApp;

// Archivo: sin-patron/textMessageTelegram.js
class TextMessageTelegram {
    send(content) {
        console.log(`[Telegram] Enviando mensaje de texto: ${content}`);
    }
}

module.exports = TextMessageTelegram;

// Archivo: sin-patron/emailMessageSMS.js
// INCORRECTO: enviar un email por SMS no tiene sentido
class EmailMessageSMS {
    send(content) {
        console.log(`[SMS] Enviando email (??): ${content}`);
    }
}

module.exports = EmailMessageSMS;

// Archivo: sin-patron/emailMessageWhatsApp.js
class EmailMessageWhatsApp {
    send(content) {
        console.log(`[WhatsApp] Enviando email: ${content}`);
    }
}

module.exports = EmailMessageWhatsApp;

// Archivo: sin-patron/index.js
const TextMessageSMS = require('./textMessageSMS');
const TextMessageWhatsApp = require('./textMessageWhatsApp');
const TextMessageTelegram = require('./textMessageTelegram');
const EmailMessageWhatsApp = require('./emailMessageWhatsApp');

const textSMS = new TextMessageSMS();
textSMS.send('Hola por SMS');

const textWA = new TextMessageWhatsApp();
textWA.send('Hola por WhatsApp');

const textTG = new TextMessageTelegram();
textTG.send('Hola por Telegram');

const emailWA = new EmailMessageWhatsApp();
emailWA.send('Reporte mensual por WhatsApp');
```

**Problemas**: Idénticos a la versión Java — explosión combinatoria, combinaciones sin sentido, duplicación de lógica por plataforma y acoplamiento del cliente a clases concretas.

#### Con el patrón

```javascript
// Archivo: con-patron/platform.js
class Platform {
    execute(content, messageType) {
        throw new Error('execute() debe ser implementado');
    }
}

module.exports = Platform;

// Archivo: con-patron/smsPlatform.js
const Platform = require('./platform');

class SMSPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[SMS] Enviando ${messageType}: ${content}`);
    }
}

module.exports = SMSPlatform;

// Archivo: con-patron/whatsAppPlatform.js
const Platform = require('./platform');

class WhatsAppPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[WhatsApp] Enviando ${messageType}: ${content}`);
    }
}

module.exports = WhatsAppPlatform;

// Archivo: con-patron/telegramPlatform.js
const Platform = require('./platform');

class TelegramPlatform extends Platform {
    execute(content, messageType) {
        console.log(`[Telegram] Enviando ${messageType}: ${content}`);
    }
}

module.exports = TelegramPlatform;

// Archivo: con-patron/message.js
class Message {
    constructor(platform) {
        this.platform = platform;
    }

    setPlatform(platform) {
        this.platform = platform;
    }

    send(content) {
        throw new Error('send() debe ser implementado');
    }
}

module.exports = Message;

// Archivo: con-patron/textMessage.js
const Message = require('./message');

class TextMessage extends Message {
    send(content) {
        process.stdout.write('[Texto] ');
        this.platform.execute(content, 'mensaje de texto');
    }
}

module.exports = TextMessage;

// Archivo: con-patron/emailMessage.js
const Message = require('./message');

class EmailMessage extends Message {
    send(content) {
        process.stdout.write('[Email] ');
        this.platform.execute(content, 'correo electrónico');
    }
}

module.exports = EmailMessage;

// Archivo: con-patron/index.js
const SMSPlatform = require('./smsPlatform');
const WhatsAppPlatform = require('./whatsAppPlatform');
const TelegramPlatform = require('./telegramPlatform');
const TextMessage = require('./textMessage');
const EmailMessage = require('./emailMessage');

const sms = new SMSPlatform();
const whatsApp = new WhatsAppPlatform();
const telegram = new TelegramPlatform();

// Cualquier tipo de mensaje con cualquier plataforma
const textBySMS = new TextMessage(sms);
textBySMS.send('Hola por SMS');

const textByWA = new TextMessage(whatsApp);
textByWA.send('Hola por WhatsApp');

const textByTG = new TextMessage(telegram);
textByTG.send('Hola por Telegram');

const emailByWA = new EmailMessage(whatsApp);
emailByWA.send('Reporte mensual');

// Cambiar plataforma en tiempo de ejecución
const dynamicMessage = new TextMessage(sms);
dynamicMessage.send('Usando SMS...');
dynamicMessage.setPlatform(telegram);
dynamicMessage.send('Ahora usando Telegram!');
```

**Beneficios**: Una única jerarquía de mensajes y una única jerarquía de plataformas. Crecimiento lineal en lugar de multiplicativo. El cliente compone la combinación que necesita sin instanciar clases específicas para cada par.

---

## 8. Ejercicio propuesto

Implemente el patrón Bridge para un sistema de dibujo de formas geométricas que pueden renderizarse en dos motores distintos: **vectorial** (`VectorRenderer`) y **raster** (`RasterRenderer`).

### Dominio

| Capa | Rol en Bridge | Entidades |
|---|---|---|
| **Implementor** | Motor de renderizado | `Renderer` (interfaz), `VectorRenderer`, `RasterRenderer` |
| **Abstraction** | Forma geométrica | `Shape` (abstracta), `Circle`, `Square`, `Triangle` |

El estudiante debe implementar `Circle`, `Square` y `Triangle` extendiendo `Shape` y delegando el renderizado al `Renderer` que reciban como parámetro.

### Archivos de inicio

```java
// Java: archivos base en 07-bridge/ejercicio/java/
// Archivo: Renderer.java
public interface Renderer {
    void renderShape(String shapeName, double[] dimensions);
}

// Archivo: VectorRenderer.java
public class VectorRenderer implements Renderer {

    @Override
    public void renderShape(String shapeName, double[] dimensions) {
        System.out.println("Dibujando " + shapeName + " como grafico vectorial. " +
                           "Dimensiones: " + java.util.Arrays.toString(dimensions));
    }
}

// Archivo: RasterRenderer.java
public class RasterRenderer implements Renderer {

    @Override
    public void renderShape(String shapeName, double[] dimensions) {
        System.out.println("Dibujando " + shapeName + " como imagen raster (pixeles). " +
                           "Dimensiones: " + java.util.Arrays.toString(dimensions));
    }
}

// Archivo: Shape.java
public abstract class Shape {

    protected Renderer renderer;

    public Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
    }

    public abstract void draw();
}
```

```javascript
// Node.js: archivos base en 07-bridge/ejercicio/nodejs/
// Archivo: renderer.js
class Renderer {
    renderShape(shapeName, dimensions) {
        throw new Error('renderShape() debe ser implementado');
    }
}

module.exports = Renderer;

// Archivo: vectorRenderer.js
const Renderer = require('./renderer');

class VectorRenderer extends Renderer {
    renderShape(shapeName, dimensions) {
        console.log(`Dibujando ${shapeName} como gráfico vectorial. Dimensiones: [${dimensions}]`);
    }
}

module.exports = VectorRenderer;

// Archivo: rasterRenderer.js
const Renderer = require('./renderer');

class RasterRenderer extends Renderer {
    renderShape(shapeName, dimensions) {
        console.log(`Dibujando ${shapeName} como imagen raster (píxeles). Dimensiones: [${dimensions}]`);
    }
}

module.exports = RasterRenderer;

// Archivo: shape.js
class Shape {
    constructor(renderer) {
        this.renderer = renderer;
    }

    setRenderer(renderer) {
        this.renderer = renderer;
    }

    draw() {
        throw new Error('draw() debe ser implementado');
    }
}

module.exports = Shape;
```

---

## 9. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Alta |
| **Propósito** | Separar una abstracción de su implementación para que varíen independientemente |
| **Principio SOLID relacionado** | Principio de responsabilidad única (SRP) — cada jerarquía tiene una razón para cambiar; Principio abierto/cerrado (OCP) — ambas jerarquías pueden extenderse sin modificar la otra |
| **Uso en APIs reales** | JDBC (`Driver` como implementor), Java AWT (`Component` y `Peer`), streams de Node.js (`Readable` y `_read()`), ORMs (`Connection` y `Driver`) |
| **Contraindicación principal** | No debe usarse si solo existe una dimensión de variación o si la indirección añade complejidad injustificada |

---

*El patrón Bridge cierra la serie de patrones estructurales resolviendo el problema de la explosión combinatoria mediante composición estratégica. Es frecuentemente malinterpretado como Adapter, pero su propósito preventivo y su enfoque en dos dimensiones de variación lo distinguen claramente.*

[Volver](/README.md)