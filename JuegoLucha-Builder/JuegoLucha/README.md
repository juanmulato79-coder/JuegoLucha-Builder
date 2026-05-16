# Juego de Lucha — Refinamiento con Patrones de Diseño

![CI](https://github.com/TU_USUARIO/juego-lucha-patrones/actions/workflows/ci.yml/badge.svg)

Refinamiento arquitectónico de un juego de lucha por turnos en Java, aplicando
los patrones de diseño **Decorator** (estructural, ya existente) y **Builder**
(creacional, añadido en este refinamiento), junto con pruebas unitarias con
JUnit 5 y Mockito.

---

## Estructura del proyecto

```
JuegoLucha/
├── .github/
│   └── workflows/
│       └── ci.yml               ← Pipeline de GitHub Actions
├── Src/
│   ├── Builder/
│   │   └── PersonajeBuilder.java  ← NUEVO: Patrón Builder
│   ├── Decorator/
│   │   ├── PersonajeDecorator.java
│   │   ├── EscudoDecorator.java
│   │   └── FuegoDecorator.java
│   ├── Modelo/
│   │   ├── IPersonaje.java
│   │   └── Personaje.java         ← Extendido para soportar Builder
│   └── Main/
│       └── Main.java              ← Actualizado con Builder + Decorator
├── src/test/java/Src/
│   ├── model/PersonajeTest.java
│   ├── builder/PersonajeBuilderTest.java
│   └── decorator/DecoratorTest.java
└── pom.xml
```

---

## Patrones de diseño implementados

### 1. Decorator (estructural) — ya existía

Permite añadir comportamiento a un `IPersonaje` en tiempo de ejecución
**sin modificar su clase**.

| Decorator | Efecto |
|---|---|
| `FuegoDecorator` | Suma daño extra (5-14) en cada ataque |
| `EscudoDecorator` | Reduce en 5 el daño recibido |

```java
IPersonaje heroe = new FuegoDecorator(new Personaje("Thor"));
```

### 2. Builder (creacional) — NUEVO

Resuelve la **creación rígida** de personajes: antes solo existía
`new Personaje(nombre)` con vida=100 y daño fijo 10-30. Ahora cada
personaje se configura con atributos propios:

```java
Personaje mago = new PersonajeBuilder("Gandalf")
        .tipo("Mago")
        .vida(80)         // más frágil
        .dano(20, 45)     // pero golpea más fuerte
        .build();
```

**Ventajas frente al constructor directo:**

- El código cliente es legible (no hay `new Personaje("X", 80, 20, 45, "Mago")`).
- Los valores por defecto siguen funcionando (retrocompatible).
- Las validaciones están centralizadas en el Builder.
- Se pueden añadir nuevos atributos sin romper el código existente.

#### Cómo se integra con Decorator

Builder y Decorator se **complementan**: Builder crea el personaje base
con atributos personalizados, y Decorator le añade habilidades dinámicas.

```java
Personaje base = new PersonajeBuilder("Loki")
        .tipo("Mago").vida(80).dano(20, 45).build();

IPersonaje loki = new FuegoDecorator(new EscudoDecorator(base));
```

---

## Pruebas unitarias

| Archivo | Qué prueba |
|---|---|
| `PersonajeTest` | Constructor original y extendido, `recibirDano`, `atacar` |
| `PersonajeBuilderTest` | Valores por defecto, atributos, validaciones, method chaining |
| `DecoratorTest` | EscudoDecorator, FuegoDecorator, integración Builder+Decorator con Mockito |

### Ejecutar pruebas

```bash
# Compilar y ejecutar todas las pruebas
mvn clean test

# Generar reporte de cobertura JaCoCo
mvn jacoco:report
# Reporte en: target/site/jacoco/index.html
```

---

## Cómo ejecutar el juego

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="Src.Main.Main"
```

---

## Requisitos

- Java 17
- Maven 3.8+
