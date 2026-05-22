# Introducción a los Patrones de Diseño

## ¿Qué es un patrón de diseño?

Un **patrón de diseño** (*design pattern*) es una solución probada y reutilizable para un problema recurrente en el diseño de software. No es código terminado que pueda copiarse directamente, sino una plantilla o descripción que muestra cómo resolver un problema en diferentes contextos.

Los patrones de diseño fueron popularizados en 1994 por el libro *Design Patterns: Elements of Reusable Object-Oriented Software*, escrito por Erich Gamma, Richard Helm, Ralph Johnson y John Vlissides, conocidos colectivamente como el **Gang of Four (GoF)**. Este libro catalogó 23 patrones, clasificándolos en tres categorías:

### Clasificación según el GoF

| Categoría | Propósito | Ejemplos |
|---|---|---|
| **Creacionales** (*Creational*) | Abstraen el proceso de instanciación de objetos | Singleton, Factory Method, Builder |
| **Estructurales** (*Structural*) | Describen cómo componer clases y objetos para formar estructuras más grandes | Adapter, Facade, Decorator |
| **De comportamiento** (*Behavioral*) | Definen cómo los objetos se comunican e interactúan entre sí | Observer, Strategy, Template Method |

Esta guía se enfoca exclusivamente en los patrones **estructurales**.

## ¿Por qué usar patrones de diseño?

- **Vocabulario común**: facilitan la comunicación entre desarrolladores al proporcionar nombres estándar para soluciones conocidas.
- **Reutilización de conocimiento**: encapsulan décadas de experiencia colectiva de la industria.
- **Mantenibilidad**: promueven código desacoplado, extensible y más fácil de mantener.
- **Evitar reinventar la rueda**: permiten reconocer problemas ya resueltos y aplicar la solución adecuada.

## ¿Cuándo NO usar patrones de diseño?

Aplicar patrones sin necesidad real conduce a **sobre-ingeniería** (*over-engineering*). Antes de implementar un patrón, verifique que:

1. El problema que enfrenta coincide con el que el patrón pretende resolver.
2. La complejidad adicional que introduce el patrón se justifica por los beneficios obtenidos.
3. No existe una solución más simple que resuelva el mismo problema.

## Cómo utilizar esta guía

Cada patrón incluye un ejemplo con dos versiones de código:

- **Sin el patrón** (`sin-patron/`): muestra el código problemático o ineficiente antes de aplicar la solución.
- **Con el patrón** (`con-patron/`): muestra el código refactorizado aplicando el patrón, evidenciando los beneficios obtenidos.

Se recomienda leer primero la sección teórica del patrón, luego estudiar el código sin patrón para entender el problema, y finalmente analizar la versión con patrón para comprender cómo se resuelve.

---

*Esta sección introductoria establece las bases conceptuales necesarias para abordar el estudio de cada patrón. La terminología técnica se mantiene en inglés por ser el estándar en la industria.*
