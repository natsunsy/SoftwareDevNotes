# Patrón Proxy

## 1. Descripción

El patrón **Proxy** es un patrón de diseño estructural que proporciona un sustituto o intermediario (*placeholder*) para controlar el acceso a otro objeto. El proxy implementa la misma interfaz que el objeto real (*RealSubject*), de modo que el cliente no puede distinguir entre ambos. Esto permite añadir lógica adicional antes o después de delegar la petición al objeto real.

> **Analogía**: Una tarjeta de crédito actúa como un *proxy* del dinero en efectivo. Ambos permiten pagar, pero la tarjeta añade capas de control: verificación de fondos, registro de transacciones, límite de gasto y protección contra fraudes. El comercio no sabe (ni necesita saber) si detrás de la tarjeta hay una cuenta corriente, una línea de crédito o un monedero virtual.

## 2. Problema que resuelve

En muchos escenarios, interactuar directamente con un objeto no es conveniente o seguro:

- **Carga pesada bajo demanda**: Un objeto consume muchos recursos al crearse (imágenes de alta resolución, conexiones a bases de datos). Instanciarlo al iniciar la aplicación degrada el rendimiento y consume memoria innecesaria.
- **Control de acceso**: No todos los usuarios deberían tener permiso para ejecutar ciertas operaciones sobre un objeto.
- **Registro de operaciones**: Se necesita llevar un log de cada interacción sin modificar el objeto real.
- **Cache de resultados**: Consultas repetitivas que devuelven el mismo resultado deberían almacenarse en caché.
- **Objetos remotos**: El objeto real reside en otro espacio de direcciones (otra máquina, otro proceso).

El patrón Proxy encapsula todas estas preocupaciones en un solo lugar, manteniendo el objeto real limpio y enfocado en su responsabilidad principal.

## 3. Estructura

```
┌──────────────────────────────────────────────────────────┐
│                        CLIENT                            │
│              (depende solo de Subject)                   │
└───────────────────────────┬──────────────────────────────┘
                            │ usa
                            ▼
┌──────────────────────────────────────────────────────────┐
│                     «interface»                          │
│                       Subject                            │
│  + request(): void                                       │
└───────────────────────┬──────────────────────────────────┘
                        │ implementa
          ┌─────────────┴─────────────┐
          ▼                           ▼
┌──────────────────────┐   ┌──────────────────────────────┐
│    RealSubject       │   │          Proxy               │
│                      │   │                              │
│  + request(): void   │◄──│  - realSubject: RealSubject  │
│                      │   │  + request(): void           │
└──────────────────────┘   │  ┌──────────────────────┐    │
                           │  │ if (realSubject ==   │    │
                           │  │     null)            │    │
                           │  │   create it          │    │
                           │  │ // optional: logging │    │
                           │  │ // optional: access  │    │
                           │  │ //   control         │    │
                           │  │ realSubject.request()│    │
                           │  └──────────────────────┘    │
                           └──────────────────────────────┘
```

### Participantes

| Rol | Descripción |
|---|---|
| **Subject** | Interfaz común que declara las operaciones que tanto el `RealSubject` como el `Proxy` deben implementar. Permite que el cliente trate ambos de manera intercambiable. |
| **RealSubject** | Implementa la lógica de negocio real. El proxy le delega las peticiones una vez que decide que es apropiado hacerlo. |
| **Proxy** | Mantiene una referencia al `RealSubject`, controla el acceso y puede gestionar su ciclo de vida (creación perezosa, destrucción, etc.). Implementa la misma interfaz que `RealSubject`. |
| **Cliente** (*Client*) | Interactúa con el `Subject` sin saber si está hablando con el `Proxy` o con el `RealSubject` directamente. |

## 4. ¿Cuándo usarlo?

- Cuando necesite **inicialización perezosa** (*lazy initialization*) de objetos pesados que no siempre se utilizan (*Virtual Proxy*).
- Cuando requiera **control de acceso** basado en permisos o roles (*Protection Proxy*).
- Cuando desee **registrar** cada acceso a un objeto (*Logging Proxy*).
- Cuando trabaje con **objetos remotos** y necesite un representante local que maneje la comunicación (*Remote Proxy*).
- Cuando quiera implementar un **cache** de resultados para operaciones costosas (*Caching Proxy*).

## 5. ¿Cuándo NO usarlo?

- Si el objeto es ligero y no requiere control adicional: añadir un proxy solo introduce complejidad innecesaria.
- Si la lógica de control (permisos, logging, cache) puede resolverse con decoradores o middlewares existentes en el framework.
- Si el proxy introduce una penalización de rendimiento que supera los beneficios obtenidos.
- Si el cliente necesita acceso directo a características específicas del objeto real que no están en la interfaz `Subject`.

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela un **visor de imágenes** con carga perezosa. Una galería contiene 10 imágenes de alta resolución, pero el usuario solo visualiza 2. Sin el patrón, todas se cargan al abrir la galería, desperdiciando tiempo y memoria.

#### Sin el patrón

```java
// Archivo: Image.java
public interface Image {
    void display();
}

// Archivo: HighResolutionImage.java
public class HighResolutionImage implements Image {
    private final String filename;

    public HighResolutionImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Cargando " + filename + " desde disco...");
        try {
            Thread.sleep(500); // simula carga pesada
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void display() {
        System.out.println("Mostrando " + filename);
    }
}

// Archivo: Gallery.java
public class Gallery {

    private final Image[] images = new Image[10];

    public Gallery() {
        System.out.println("Abriendo galeria...\n");
        for (int i = 0; i < images.length; i++) {
            images[i] = new HighResolutionImage("foto_" + (i + 1) + ".jpg");
        }
        System.out.println("\nGaleria lista.");
    }

    public void showImage(int index) {
        if (index >= 0 && index < images.length) {
            images[index].display();
        }
    }
}

// Archivo: Client.java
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
```

**Problemas detectados**:
- Las 10 imágenes se cargan al construir la galería, aunque el usuario solo vea 2.
- El tiempo de apertura es proporcional a la cantidad de imágenes (≈ 5 segundos para 10 imágenes).
- Toda la memoria se asigna desde el inicio, incluso para imágenes que nunca se mostrarán.
- Si se añaden 100 imágenes, la aplicación se vuelve inusable.

#### Con el patrón

```java
// Archivo: Image.java
public interface Image {
    void display();
}

// Archivo: HighResolutionImage.java
public class HighResolutionImage implements Image {
    private final String filename;

    public HighResolutionImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Cargando " + filename + " desde disco...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void display() {
        System.out.println("Mostrando " + filename);
    }
}

// Archivo: ImageProxy.java
public class ImageProxy implements Image {

    private final String filename;
    private HighResolutionImage realImage;

    public ImageProxy(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new HighResolutionImage(filename);
        }
        realImage.display();
    }
}

// Archivo: Gallery.java
public class Gallery {

    private final Image[] images = new Image[10];

    public Gallery() {
        System.out.println("Abriendo galeria...\n");
        for (int i = 0; i < images.length; i++) {
            images[i] = new ImageProxy("foto_" + (i + 1) + ".jpg");
        }
        System.out.println("\nGaleria lista. Ninguna imagen cargada aun.");
    }

    public void showImage(int index) {
        if (index >= 0 && index < images.length) {
            images[index].display();
        }
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        System.out.println("=== GALERIA CON PROXY ===\n");

        long start = System.currentTimeMillis();
        Gallery gallery = new Gallery(); // Crea solo proxies (instante)
        long end = System.currentTimeMillis();

        System.out.println("\nTiempo de apertura: " + (end - start) + " ms\n");

        // Solo se cargan las imagenes que realmente se muestran
        gallery.showImage(0);
        gallery.showImage(4);
    }
}
```

**Beneficios obtenidos**:
- La galería abre instantáneamente. Solo se crean proxies ligeros que almacenan el nombre del archivo.
- Las imágenes se cargan del disco únicamente cuando `display()` es invocado por primera vez.
- La memoria solo se ocupa para las imágenes que el usuario realmente visualiza.
- El `ImageProxy` puede reutilizarse para añadir otras preocupaciones transversales (logging, permisos) sin modificar `HighResolutionImage`.

### 6.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: image.js
class Image {
    display() {
        throw new Error('Method display() must be implemented');
    }
}

module.exports = Image;

// Archivo: highResolutionImage.js
class HighResolutionImage {
    constructor(filename) {
        this.filename = filename;
        this.loadFromDisk();
    }

    loadFromDisk() {
        console.log(`Cargando ${this.filename} desde disco...`);
        const start = Date.now();
        while (Date.now() - start < 500) { /* simula carga pesada */ }
    }

    display() {
        console.log(`Mostrando ${this.filename}`);
    }
}

module.exports = HighResolutionImage;

// Archivo: gallery.js
const HighResolutionImage = require('./highResolutionImage');

class Gallery {
    constructor() {
        console.log('Abriendo galeria...\n');
        this.images = [];
        for (let i = 0; i < 10; i++) {
            this.images.push(new HighResolutionImage(`foto_${i + 1}.jpg`));
        }
        console.log('\nGaleria lista.');
    }

    showImage(index) {
        if (index >= 0 && index < this.images.length) {
            this.images[index].display();
        }
    }
}

module.exports = Gallery;

// Archivo: index.js
const Gallery = require('./gallery');

console.log('=== GALERIA SIN PROXY ===\n');

const start = Date.now();
const gallery = new Gallery(); // Carga TODAS las imagenes
const end = Date.now();

console.log(`\nTiempo de apertura: ${end - start} ms\n`);

gallery.showImage(0);
gallery.showImage(4);
```

**Problemas**: Idénticos a la versión Java — todas las imágenes se cargan al inicio, tiempo de apertura elevado y alto consumo de memoria.

#### Con el patrón

```javascript
// Archivo: image.js
class Image {
    display() {
        throw new Error('Method display() must be implemented');
    }
}

module.exports = Image;

// Archivo: highResolutionImage.js
class HighResolutionImage {
    constructor(filename) {
        this.filename = filename;
        this.loadFromDisk();
    }

    loadFromDisk() {
        console.log(`Cargando ${this.filename} desde disco...`);
        const start = Date.now();
        while (Date.now() - start < 500) { /* simula carga pesada */ }
    }

    display() {
        console.log(`Mostrando ${this.filename}`);
    }
}

module.exports = HighResolutionImage;

// Archivo: imageProxy.js
const HighResolutionImage = require('./highResolutionImage');

class ImageProxy {
    constructor(filename) {
        this.filename = filename;
        this.realImage = null;
    }

    display() {
        if (this.realImage === null) {
            this.realImage = new HighResolutionImage(this.filename);
        }
        this.realImage.display();
    }
}

module.exports = ImageProxy;

// Archivo: gallery.js
const ImageProxy = require('./imageProxy');

class Gallery {
    constructor() {
        console.log('Abriendo galeria...\n');
        this.images = [];
        for (let i = 0; i < 10; i++) {
            this.images.push(new ImageProxy(`foto_${i + 1}.jpg`));
        }
        console.log('\nGaleria lista. Ninguna imagen cargada aun.');
    }

    showImage(index) {
        if (index >= 0 && index < this.images.length) {
            this.images[index].display();
        }
    }
}

module.exports = Gallery;

// Archivo: index.js
const Gallery = require('./gallery');

console.log('=== GALERIA CON PROXY ===\n');

const start = Date.now();
const gallery = new Gallery(); // Crea solo proxies (instante)
const end = Date.now();

console.log(`\nTiempo de apertura: ${end - start} ms\n`);

gallery.showImage(0);
gallery.showImage(4);
```

**Beneficios**: Apertura instantánea, carga perezosa bajo demanda y uso eficiente de memoria.

---

## 7. Ejercicio propuesto

Implemente un **Protection Proxy** para un sistema de documentos confidenciales. El proxy debe verificar el rol del usuario antes de permitir el acceso al contenido:

| Componente | Responsabilidad |
|---|---|
| `Document` | Interfaz con `displayContent()` y `getTitle()` |
| `ConfidentialDocument` | Implementa `Document`. Contiene título y contenido sensible. |
| `User` | Tiene un campo `role`: `"admin"` (acceso total) o `"viewer"` (acceso solo a título). |
| `DocumentProxy` | **A implementar por el estudiante**. Recibe un `Document` y un `User`. En `displayContent()`, si el rol es `"admin"`, delega al documento real; si es `"viewer"`, lanza una excepción de acceso denegado. `getTitle()` es público para todos. |

### Archivos de inicio

```java
// Java: archivos base en 04-proxy/ejercicio/java/

// Archivo: Document.java
public interface Document {
    String getTitle();
    String displayContent();
}

// Archivo: ConfidentialDocument.java
public class ConfidentialDocument implements Document {
    private final String title;
    private final String content;

    public ConfidentialDocument(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String displayContent() {
        return "CONTENIDO CONFIDENCIAL: " + content;
    }
}

// Archivo: User.java
public class User {
    public enum Role { ADMIN, VIEWER }

    private final String name;
    private final Role role;

    public User(String name, Role role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }
}
```

```javascript
// Node.js: archivos base en 04-proxy/ejercicio/nodejs/

// Archivo: document.js
class Document {
    getTitle() {
        throw new Error('Method getTitle() must be implemented');
    }

    displayContent() {
        throw new Error('Method displayContent() must be implemented');
    }
}

module.exports = Document;

// Archivo: confidentialDocument.js
class ConfidentialDocument {
    constructor(title, content) {
        this.title = title;
        this.content = content;
    }

    getTitle() {
        return this.title;
    }

    displayContent() {
        return `CONTENIDO CONFIDENCIAL: ${this.content}`;
    }
}

module.exports = ConfidentialDocument;

// Archivo: user.js
class User {
    constructor(name, role) {
        this.name = name;
        this.role = role; // 'admin' | 'viewer'
    }

    getName() {
        return this.name;
    }

    getRole() {
        return this.role;
    }
}

module.exports = User;
```

---

## 8. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Media |
| **Propósito** | Controlar el acceso a un objeto mediante un intermediario |
| **Principio SOLID relacionado** | Principio de sustitución de Liskov (LSP) — el proxy y el objeto real son intercambiables a través de la interfaz común |
| **Tipos principales** | *Virtual Proxy* (carga perezosa), *Protection Proxy* (control de acceso), *Remote Proxy* (objetos en otra JVM/máquina) |
| **Uso en APIs reales** | Hibernate lazy-loading, Spring AOP, Java RMI, `Proxy` de ES6 |
| **Contraindicación principal** | No debe añadirse si el objeto es ligero y no requiere control adicional |

---

*El patrón Proxy demuestra que "no todo lo que parece un pato y grazna como un pato es necesariamente un pato" — a veces es un proxy que decide si, cuándo y cómo delegar al pato real.*

[Volver](/README.md)