# Patrón Composite

## 1. Descripción

El patrón **Composite** (Compuesto) es un patrón de diseño estructural que permite componer objetos en estructuras de árbol para representar jerarquías parte-todo. Este patrón permite que los clientes traten de manera uniforme tanto a objetos individuales como a composiciones de objetos.

> **Analogía**: Piense en el sistema de archivos de su computadora. Una carpeta (`Folder`) puede contener tanto archivos (`File`) como otras carpetas. Puede realizar operaciones como "calcular el tamaño total" o "eliminar" sin preocuparse por si el elemento es un archivo individual o una carpeta llena de contenido. Ambos responden a las mismas operaciones y la carpeta delega recursivamente las llamadas a sus hijos.

## 2. Problema que resuelve

Cuando se modelan jerarquías parte-todo con un enfoque naive, el cliente debe:

- Diferenciar entre objetos individuales y colecciones de objetos mediante tipos distintos.
- Iterar manualmente sobre colecciones aplicando lógica diferente según el tipo de cada elemento.
- Escribir código condicional (`if`/`else` o `instanceof`) para manejar cada caso.

Esto genera **alto acoplamiento** entre el cliente y la estructura interna de la jerarquía, volviendo el código frágil y difícil de extender al añadir nuevos tipos de componentes.

El patrón Composite resuelve este problema definiendo una **interfaz común** para todos los elementos de la jerarquía, donde los objetos compuestos simplemente delegan las operaciones a sus hijos.

## 3. Estructura

```
┌─────────────────────────────────────────────────────────┐
│                        CLIENT                           │
│         (solo depende de la interfaz Component)         │
└───────────────────────┬─────────────────────────────────┘
                        │ usa
                        ▼
┌─────────────────────────────────────────────────────────┐
│         «interface» COMPONENT                           │
│  + operacion(): void                                    │
├─────────────────────────────────────────────────────────┤
│         ▲                                               │
│         │                                               │
│  ┌──────┴──────────────────────┐                        │
│  │                             │                        │
│  │        LEAF                 │        COMPOSITE       │
│  │  + operacion(): void        │  ──────────────────────│
│  │                             │  - children: List<C>   │
│  │                             │  + operacion(): void   │
│  │                             │  + add(c: C): void     │
│  │                             │  + remove(c: C): void  │
│  └─────────────────────────────┘  └─────────────────────┘
│                                                         │
│  La operación del Composite itera sobre children        │
│  y delega a cada uno. La hoja ejecuta directamente.     │
└─────────────────────────────────────────────────────────┘
```

### Participantes

| Rol | Descripción |
|---|---|
| **Component** | Declara la interfaz común para todos los objetos en la composición (hojas y compuestos). Define las operaciones que serán uniformes. |
| **Leaf** (*hoja*) | Representa un objeto individual sin hijos. Implementa directamente las operaciones definidas en Component. |
| **Composite** (*compuesto*) | Contiene una colección de componentes hijos (hojas u otros compuestos). Implementa las operaciones iterando y delegando a sus hijos. También ofrece métodos para gestionar la colección (`add`, `remove`). |
| **Cliente** (*Client*) | Manipula los objetos exclusivamente a través de la interfaz Component, sin necesidad de saber si trabaja con una hoja o una composición. |

## 4. ¿Cuándo usarlo?

- Cuando necesite representar jerarquías parte-todo (árboles) en su modelo de dominio.
- Cuando quiera que los clientes traten objetos individuales y composiciones de objetos de manera uniforme.
- Cuando la estructura tenga niveles anidados arbitrarios (no una profundidad fija).
- Cuando las operaciones sobre el todo puedan implementarse delegando recursivamente a las partes.

## 5. ¿Cuándo NO usarlo?

- Si no existe una jerarquía parte-todo natural en el dominio del problema.
- Si los objetos hoja y los contenedores tienen interfaces completamente distintas que no tiene sentido unificar.
- Si el número de niveles de anidamiento está fijo y es pequeño (una simple lista podría ser suficiente).
- Si las operaciones de los compuestos no pueden implementarse mediante delegación simple (por ejemplo, necesitan lógica completamente distinta para hojas vs. contenedores).

## 6. Ejemplos

### 6.1 Ejemplo en Java

El siguiente ejemplo modela un sistema de gastos empresariales donde se necesita procesar pagos de gastos a empleados individuales y a equipos completos.

#### Sin el patrón

```java
// Archivo: Manager.java
public class Manager {

    private String name;
    private double totalExpenses;

    public Manager(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("Pagando $" + amount + " en gastos al gerente " + name);
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public String getName() {
        return name;
    }
}

// Archivo: Salesperson.java
public class Salesperson {

    private String name;
    private double totalExpenses;

    public Salesperson(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("Pagando $" + amount + " en gastos al vendedor " + name);
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public String getName() {
        return name;
    }
}

// Archivo: SalesTeam.java
import java.util.ArrayList;
import java.util.List;

public class SalesTeam {

    private String name;
    private List<Manager> managers;
    private List<Salesperson> salespeople;

    public SalesTeam(String name) {
        this.name = name;
        this.managers = new ArrayList<>();
        this.salespeople = new ArrayList<>();
    }

    public void addManager(Manager manager) {
        managers.add(manager);
    }

    public void addSalesperson(Salesperson salesperson) {
        salespeople.add(salesperson);
    }

    // El equipo tiene métodos DISTINTOS para pagar a cada tipo
    public void payExpensesToManagers(double amount) {
        for (Manager m : managers) {
            m.payExpenses(amount / (managers.size() + salespeople.size()));
        }
    }

    public void payExpensesToSalespeople(double amount) {
        for (Salesperson s : salespeople) {
            s.payExpenses(amount / (managers.size() + salespeople.size()));
        }
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Manager m : managers) {
            total += m.getTotalExpenses();
        }
        for (Salesperson s : salespeople) {
            total += s.getTotalExpenses();
        }
        return total;
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        Manager m1 = new Manager("Carlos");
        Manager m2 = new Manager("Ana");
        Salesperson s1 = new Salesperson("Luis");
        Salesperson s2 = new Salesperson("Maria");

        SalesTeam teamA = new SalesTeam("Equipo Alpha");
        teamA.addManager(m1);
        teamA.addSalesperson(s1);

        SalesTeam teamB = new SalesTeam("Equipo Beta");
        teamB.addManager(m2);
        teamB.addSalesperson(s2);

        // El cliente NO puede tratar equipos como empleados
        // Debe saber que teamA NO es un Manager ni un Salesperson
        // y llamar a métodos específicos para equipos
        m1.payExpenses(500);
        s1.payExpenses(300);
        teamA.payExpensesToManagers(1000);      // método distinto
        teamA.payExpensesToSalespeople(1000);   // método distinto

        // Para reportar, debe iterar manualmente por cada tipo
        System.out.println("\n--- Reporte de gastos (manual) ---");
        System.out.println(m1.getName() + ": $" + m1.getTotalExpenses());
        System.out.println(s1.getName() + ": $" + s1.getTotalExpenses());
        System.out.println("Equipo " + teamA.getClass().getSimpleName()
                           + ": $" + teamA.getTotalExpenses());
    }
}
```

**Problemas detectados**:
- El cliente conoce y depende de tres tipos distintos: `Manager`, `Salesperson` y `SalesTeam`.
- `SalesTeam` expone métodos separados por cada tipo de empleado (`payExpensesToManagers`, `payExpensesToSalespeople`).
- Si se añade un nuevo tipo de empleado (ej. `Intern`), `SalesTeam` y todos los clientes deben modificarse.
- El cliente debe escribir lógica condicional para iterar y reportar gastos de cada tipo por separado.
- No se puede tratar un equipo como un empleado más: un equipo no puede contener subequipos.

#### Con el patrón

```java
// Archivo: Employee.java
public interface Employee {

    void payExpenses(double amount);

    double getTotalExpenses();

    String getName();
}

// Archivo: Manager.java
public class Manager implements Employee {

    private String name;
    private double totalExpenses;

    public Manager(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    @Override
    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("  [Manager] " + name + " recibe $" + amount);
    }

    @Override
    public double getTotalExpenses() {
        return totalExpenses;
    }

    @Override
    public String getName() {
        return name;
    }
}

// Archivo: Salesperson.java
public class Salesperson implements Employee {

    private String name;
    private double totalExpenses;

    public Salesperson(String name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    @Override
    public void payExpenses(double amount) {
        totalExpenses += amount;
        System.out.println("  [Salesperson] " + name + " recibe $" + amount);
    }

    @Override
    public double getTotalExpenses() {
        return totalExpenses;
    }

    @Override
    public String getName() {
        return name;
    }
}

// Archivo: SalesTeam.java
import java.util.ArrayList;
import java.util.List;

public class SalesTeam implements Employee {

    private String name;
    private List<Employee> members;

    public SalesTeam(String name) {
        this.name = name;
        this.members = new ArrayList<>();
    }

    public void add(Employee employee) {
        members.add(employee);
    }

    public void remove(Employee employee) {
        members.remove(employee);
    }

    @Override
    public void payExpenses(double amount) {
        double share = members.isEmpty() ? 0 : amount / members.size();
        for (Employee member : members) {
            member.payExpenses(share);
        }
    }

    @Override
    public double getTotalExpenses() {
        double total = 0;
        for (Employee member : members) {
            total += member.getTotalExpenses();
        }
        return total;
    }

    @Override
    public String getName() {
        return name;
    }
}

// Archivo: Client.java
public class Client {

    public static void main(String[] args) {
        Manager m1 = new Manager("Carlos");
        Salesperson s1 = new Salesperson("Luis");
        Salesperson s2 = new Salesperson("Maria");

        SalesTeam subTeam = new SalesTeam("Subequipo Norte");
        subTeam.add(new Manager("Ana"));
        subTeam.add(new Salesperson("Pedro"));

        SalesTeam rootTeam = new SalesTeam("Equipo Global");
        rootTeam.add(m1);
        rootTeam.add(s1);
        rootTeam.add(s2);
        rootTeam.add(subTeam);  // El equipo contiene otro equipo

        System.out.println("=== Pago de gastos a todo el equipo ===");
        rootTeam.payExpenses(1500);

        System.out.println("\n=== Reporte de gastos ===");
        printReport(rootTeam, 0);
    }

    // El cliente trata todo como Employee, sin instanceof
    private static void printReport(Employee employee, int indent) {
        String prefix = "  ".repeat(indent);
        System.out.println(prefix + employee.getName()
                           + " ($" + employee.getTotalExpenses() + ")");
        // Si fuera necesario distinguir composites (ej. para formateo visual),
        // se usaría un método isComposite() en la interfaz. El cliente
        // principal nunca necesita saber el tipo concreto.
    }
}
```

**Beneficios obtenidos**:
- El cliente solo depende de la interfaz `Employee`, sin importar si es hoja o compuesto.
- `SalesTeam` acepta cualquier `Employee`: managers, salespeople u otros equipos. La composición es recursiva.
- Si se añade un nuevo tipo de empleado (ej. `Intern`), solo debe implementar `Employee`; el resto del sistema funciona sin cambios.
- Operaciones como `payExpenses` y `getTotalExpenses` se delegan automáticamente a toda la jerarquía mediante recursión.
- El código del cliente se simplifica drásticamente: una sola llamada procesa toda la estructura.

### 6.2 Ejemplo en Node.js

#### Sin el patrón

```javascript
// Archivo: manager.js
class Manager {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`Pagando $${amount} en gastos al gerente ${this.name}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Manager;

// Archivo: salesperson.js
class Salesperson {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`Pagando $${amount} en gastos al vendedor ${this.name}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Salesperson;

// Archivo: salesTeam.js
class SalesTeam {
    constructor(name) {
        this.name = name;
        this.managers = [];
        this.salespeople = [];
    }

    addManager(manager) {
        this.managers.push(manager);
    }

    addSalesperson(salesperson) {
        this.salespeople.push(salesperson);
    }

    payExpensesToManagers(amount) {
        const totalMembers = this.managers.length + this.salespeople.length;
        for (const m of this.managers) {
            m.payExpenses(amount / totalMembers);
        }
    }

    payExpensesToSalespeople(amount) {
        const totalMembers = this.managers.length + this.salespeople.length;
        for (const s of this.salespeople) {
            s.payExpenses(amount / totalMembers);
        }
    }

    getTotalExpenses() {
        let total = 0;
        for (const m of this.managers) total += m.getTotalExpenses();
        for (const s of this.salespeople) total += s.getTotalExpenses();
        return total;
    }
}

module.exports = SalesTeam;

// Archivo: index.js
const Manager = require('./manager');
const Salesperson = require('./salesperson');
const SalesTeam = require('./salesTeam');

const m1 = new Manager('Carlos');
const s1 = new Salesperson('Luis');

const teamA = new SalesTeam('Equipo Alpha');
teamA.addManager(m1);
teamA.addSalesperson(s1);

// El cliente debe llamar métodos diferentes para cada tipo
m1.payExpenses(500);
s1.payExpenses(300);
teamA.payExpensesToManagers(1000);
teamA.payExpensesToSalespeople(1000);

// Reporte manual por tipo
console.log('\n--- Reporte de gastos (manual) ---');
console.log(`${m1.getName()}: $${m1.getTotalExpenses()}`);
console.log(`${s1.getName()}: $${s1.getTotalExpenses()}`);
console.log(`Equipo: $${teamA.getTotalExpenses()}`);
```

**Problemas**: Idénticos a la versión Java — el cliente conoce múltiples tipos concretos, los métodos del equipo están fragmentados por tipo de empleado, y es imposible anidar equipos dentro de equipos.

#### Con el patrón

```javascript
// Archivo: employee.js (interface conceptual — en JS se documenta)
// No existe interfaz nativa en JS; cada clase implementa los mismos métodos:
//   payExpenses(amount), getTotalExpenses(), getName()

// Archivo: manager.js
class Manager {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`  [Manager] ${this.name} recibe $${amount}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Manager;

// Archivo: salesperson.js
class Salesperson {
    constructor(name) {
        this.name = name;
        this.totalExpenses = 0;
    }

    payExpenses(amount) {
        this.totalExpenses += amount;
        console.log(`  [Salesperson] ${this.name} recibe $${amount}`);
    }

    getTotalExpenses() {
        return this.totalExpenses;
    }

    getName() {
        return this.name;
    }
}

module.exports = Salesperson;

// Archivo: salesTeam.js
class SalesTeam {
    constructor(name) {
        this.name = name;
        this.members = [];
    }

    add(employee) {
        this.members.push(employee);
    }

    remove(employee) {
        this.members = this.members.filter(m => m !== employee);
    }

    payExpenses(amount) {
        const share = this.members.length === 0
            ? 0
            : amount / this.members.length;
        for (const member of this.members) {
            member.payExpenses(share);
        }
    }

    getTotalExpenses() {
        return this.members.reduce((total, member) => {
            return total + member.getTotalExpenses();
        }, 0);
    }

    getName() {
        return this.name;
    }
}

module.exports = SalesTeam;

// Archivo: index.js
const Manager = require('./manager');
const Salesperson = require('./salesperson');
const SalesTeam = require('./salesTeam');

const m1 = new Manager('Carlos');
const s1 = new Salesperson('Luis');
const s2 = new Salesperson('Maria');

const subTeam = new SalesTeam('Subequipo Norte');
subTeam.add(new Manager('Ana'));
subTeam.add(new Salesperson('Pedro'));

const rootTeam = new SalesTeam('Equipo Global');
rootTeam.add(m1);
rootTeam.add(s1);
rootTeam.add(s2);
rootTeam.add(subTeam);

console.log('=== Pago de gastos a todo el equipo ===');
rootTeam.payExpenses(1500);

console.log('\n=== Reporte de gastos ===');
printReport(rootTeam, 0);

function printReport(employee, indent) {
    const prefix = '  '.repeat(indent);
    console.log(`${prefix}${employee.getName()} ($${employee.getTotalExpenses()})`);
}
```

**Beneficios**: El cliente interactúa con cualquier empleado mediante la misma interfaz. La composición es recursiva (`subTeam` dentro de `rootTeam`). Nuevos tipos de empleados solo requieren implementar los mismos métodos, sin modificar `SalesTeam` ni los clientes.

---

## 7. Ejercicio propuesto

Implemente un simulador de sistema de archivos utilizando el patrón Composite. Debe existir una interfaz `FileSystemComponent` que defina las operaciones comunes, una hoja `File` que represente un archivo individual, y un compuesto `Folder` que pueda contener otros `FileSystemComponent`.

| Interfaz / Clase | Responsabilidad |
|---|---|
| `FileSystemComponent` | Define `getSize(): long` y `print(int depth): void` |
| `File` (Leaf) | Archivo individual con nombre y tamaño en bytes. `getSize()` retorna su tamaño. `print()` muestra nombre y tamaño con indentación. |
| `Folder` (Composite) | Carpeta con nombre. Contiene una lista de `FileSystemComponent`. `getSize()` retorna la suma recursiva. `print()` muestra la carpeta y todos sus hijos indentados. |

El cliente debe poder crear una jerarquía de archivos y carpetas, calcular el tamaño total y mostrar el árbol completo con una sola llamada.

### Archivos de inicio

```java
// Java: archivos base en 05-composite/ejercicio/java/

// Archivo: FileSystemComponent.java
public interface FileSystemComponent {

    long getSize();

    void print(int depth);
}

// Archivo: File.java
public class File implements FileSystemComponent {

    private String name;
    private long size; // en bytes

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void print(int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "[FILE] " + name + " (" + size + " bytes)");
    }

    public String getName() {
        return name;
    }
}
```

```javascript
// Node.js: archivos base en 05-composite/ejercicio/nodejs/

// Archivo: fileSystemComponent.js
// Interfaz documentada: las clases deben implementar getSize() y print(depth)

// Archivo: file.js
class File {
    constructor(name, size) {
        this.name = name;
        this.size = size;
    }

    getSize() {
        return this.size;
    }

    print(depth = 0) {
        const indent = '  '.repeat(depth);
        console.log(`${indent}[FILE] ${this.name} (${this.size} bytes)`);
    }

    getName() {
        return this.name;
    }
}

module.exports = File;
```

---

## 8. Resumen

| Aspecto | Evaluación |
|---|---|
| **Complejidad** | Media |
| **Propósito** | Componer objetos en estructuras de árbol para tratar uniformemente hojas y compuestos |
| **Principio SOLID relacionado** | Principio de sustitución de Liskov (LSP) — las hojas y los compuestos son intercambiables desde la perspectiva del cliente |
| **Uso en APIs reales** | Jerarquías de componentes gráficos (Java Swing/AWT), DOM en navegadores, estructuras de menú, sistemas de archivos |
| **Contraindicación principal** | No forzar la unificación cuando hojas y compuestos tienen responsabilidades fundamentalmente diferentes |

---

*El patrón Composite es una de las bases de las arquitecturas de componentes modernas. Su combinación con el patrón Decorator permite construir sistemas altamente flexibles donde las responsabilidades se añaden y componen dinámicamente.*

[Volver](/README.md)