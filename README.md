# Curso de Java

## Introducción a Java

Java es uno de los lenguajes de programación más populares y versátiles del mundo. Fue creado por Sun Microsystems (ahora parte de Oracle) y lanzado en 1995. Su filosofía principal es **"Write Once, Run Anywhere"** (escríbelo una vez, ejecútalo en cualquier lado), gracias a la Máquina Virtual de Java (JVM).

## Características principales

- **Multiplataforma**: el código compilado se ejecuta en cualquier sistema con una JVM (Windows, macOS, Linux, Android...).
- **Orientado a objetos**: todo se organiza en clases y objetos, favoreciendo la reutilización y el mantenimiento.
- **Tipado fuerte y estático**: cada variable debe declarar su tipo y no cambia en tiempo de ejecución.
- **Gestión automática de memoria**: recolector de basura (garbage collector) que libera memoria no utilizada.
- **Gran ecosistema**: bibliotecas estándar (Java SE, Java EE) y frameworks como Spring, Hibernate, etc.

## ¿Qué necesitas para empezar?

1. **JDK (Java Development Kit)**: incluye el compilador (`javac`), la JVM y otras herramientas. Descarga la versión LTS más reciente (ej. Java 17 u 11).
2. **Editor o IDE**: puedes usar un editor simple (VS Code, Sublime) o un IDE completo como IntelliJ IDEA, Eclipse o NetBeans.
3. **Configuración de variables de entorno** (opcional pero recomendada): `JAVA_HOME` y añadir `bin` al `PATH`.

## Tu primer programa: "Hola, mundo"

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola, mundo!");
    }
}
```

**Explicación**:

- `public class HolaMundo` – define una clase pública con el mismo nombre del archivo (`HolaMundo.java`).
- `public static void main(String[] args)` – punto de entrada del programa. `public` para ser accesible, `static` para poder ejecutarse sin crear un objeto, `void` porque no devuelve valor.
- `System.out.println()` – imprime una línea en la consola.

Para compilar y ejecutar:

```bash
javac HolaMundo.java   # compila
java HolaMundo         # ejecuta
```

## Elementos básicos del lenguaje

### Variables y tipos de datos

Java tiene tipos primitivos y tipos por referencia (objetos).

| Tipo    | Tamaño     | Ejemplo                  |
| ------- | ---------- | ------------------------ |
| byte    | 8 bits     | `byte edad = 25;`        |
| int     | 32 bits    | `int contador = 100;`    |
| double  | 64 bits    | `double precio = 19.99;` |
| char    | 16 bits    | `char letra = 'A';`      |
| boolean | true/false | `boolean esJava = true;` |

Además, existen clases envolventes (`Integer`, `Double`, `Boolean`) y cadenas (`String`).

### Estructuras de control

**Condicionales**:

```java
int nota = 85;
if (nota >= 70) {
    System.out.println("Aprobado");
} else {
    System.out.println("Reprobado");
}
```

**Bucles**:

```java
// for
for (int i = 0; i < 5; i++) {
    System.out.print(i + " ");
}
// while
int j = 0;
while (j < 5) {
    System.out.print(j + " ");
    j++;
}
```

## Programación orientada a objetos en Java

Java es puramente orientado a objetos (excepto los tipos primitivos). Los conceptos clave son:

- **Clase**: plantilla que define atributos y métodos.
- **Objeto**: instancia de una clase.
- **Herencia**: una clase puede heredar de otra (`extends`).
- **Encapsulamiento**: ocultar detalles internos usando modificadores (`private`, `public`, `protected`).
- **Polimorfismo**: un mismo método puede comportarse de distintas formas.

**Ejemplo de clase y objeto**:

```java
public class Persona {
    private String nombre;
    private int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método
    public void saludar() {
        System.out.println("Hola, me llamo " + nombre);
    }

    // Getters y setters (omitidos por brevedad)
}

// Uso
Persona p = new Persona("Ana", 28);
p.saludar();
```

## Manejo de excepciones

Java fuerza a manejar errores mediante bloques `try-catch` (o declarar `throws`):

```java
try {
    int resultado = 10 / 0;  // ArithmeticException
} catch (ArithmeticException e) {
    System.out.println("Error: división entre cero.");
} finally {
    System.out.println("Siempre se ejecuta.");
}
```

## Colecciones básicas

El framework de colecciones proporciona estructuras de datos dinámicas:

```java
import java.util.ArrayList;
import java.util.HashMap;

// Lista dinámica
ArrayList<String> nombres = new ArrayList<>();
nombres.add("Luis");
nombres.add("Marta");
System.out.println(nombres.get(0));

// Mapa clave-valor
HashMap<String, Integer> edades = new HashMap<>();
edades.put("Luis", 30);
edades.put("Marta", 25);
System.out.println(edades.get("Marta"));
```

## Conclusión

Java es un lenguaje robusto, con una curva de aprendizaje razonable y aplicable a desarrollo web, móvil (Android), escritorio, sistemas embebidos y grandes sistemas empresariales. Con lo visto aquí ya puedes empezar a escribir tus primeros programas. Los siguientes pasos incluyen profundizar en herencia, interfaces, genéricos, streams, manejo de archivos y bases de datos.

---

## Variables en Java

En Java, una variable es un contenedor que almacena un valor mientras el programa se ejecuta. Cada variable tiene un **tipo** (primitivo o referencia), un **nombre** (identificador) y un **valor**.

## Declaración e inicialización

Para declarar una variable se especifica primero el tipo y luego el nombre:

```java
int edad;           // declaración
edad = 25;          // inicialización (asignación)
double precio = 19.99;  // declaración + inicialización
```

Se pueden declarar varias del mismo tipo en una línea:

```java
int a, b, c;
a = 1;
b = 2;
c = 3;
```

## Tipos de variables en Java

### 1. Variables primitivas
Almacenan valores simples. Hay 8 tipos primitivos:

| Tipo      | Tamaño  | Rango / valores                           | Ejemplo                      |
| --------- | ------- | ----------------------------------------- | ---------------------------- |
| `byte`    | 8 bits  | -128 a 127                                | `byte nivel = 10;`           |
| `short`   | 16 bits | -32,768 a 32,767                          | `short distancia = 1000;`    |
| `int`     | 32 bits | -2³¹ a 2³¹-1 (aprox ±2 mil M)             | `int poblacion = 70000;`     |
| `long`    | 64 bits | -2⁶³ a 2⁶³-1                              | `long estrellas = 100_000L;` |
| `float`   | 32 bits | decimales, precisión simple               | `float pi = 3.14f;`          |
| `double`  | 64 bits | decimales, precisión doble                | `double saldo = 45.99;`      |
| `char`    | 16 bits | un carácter Unicode ('' comillas simples) | `char letra = 'A';`          |
| `boolean` | 1 bit   | `true` o `false`                          | `boolean esMayor = true;`    |

**Nota**: `long` necesita `L` al final, `float` necesita `f`.

### 2. Variables de tipo referencia (objetos)
Almacenan la dirección de memoria (referencia) a un objeto creado con `new` o mediante literales especiales.

```java
String nombre = "Ana";          // String es una clase
Persona persona = new Persona(); // variable referencia a objeto
int[] numeros = {1, 2, 3};      // array (también objeto)
```

## Ámbito (scope) de las variables

- **Variables locales**: se declaran dentro de un método, constructor o bloque `{}`. Solo existen dentro de ese bloque. Deben inicializarse antes de usarse.

```java
public void miMetodo() {
    int x = 5;          // variable local
    if (x > 0) {
        int y = 10;     // y solo vive dentro del if
    }
    // y no es accesible aquí
}
```

- **Variables de instancia (atributos)**: se declaran dentro de la clase pero fuera de cualquier método. Cada objeto tiene su copia. Tienen valor por defecto (0, false, null).

```java
public class Coche {
    String modelo;   // variable de instancia (null por defecto)
    int año;         // 0 por defecto
}
```

- **Variables de clase (estáticas)**: se declaran con `static`. Pertenecen a la clase, no a los objetos. Se comparten entre todas las instancias.

```java
public class Contador {
    static int total = 0;   // variable de clase
}
```

## Constantes (variables inmutables)

Se usa `final` para que el valor no pueda cambiar:

```java
final double PI = 3.1415926535;
// PI = 3.14;  // ERROR: no se puede reasignar
```

Por convención, las constantes se nombran en **MAYÚSCULAS** con guiones bajos.

## Nombres de variables (identificadores)

- Pueden contener letras, dígitos, `_` y `$` (evitar `$` por convención).
- No pueden comenzar con dígito.
- Sensibles a mayúsculas: `miVar` ≠ `mivar`.
- Convención: **camelCase** para variables (comienza con minúscula, cada palabra interna con mayúscula): `precioTotal`, `nombreCompleto`.
- No usar palabras reservadas de Java (`int`, `class`, `static`, `public`, etc.).

## Ejemplo completo

```java
public class EjemploVariables {
    static int contadorGlobal = 0;          // variable de clase
    String mensaje = "Hola";               // variable de instancia

    public void mostrar() {
        int numero = 42;                    // variable local
        System.out.println(numero);
        System.out.println(mensaje);
        System.out.println(contadorGlobal);
    }

    public static void main(String[] args) {
        EjemploVariables obj = new EjemploVariables();
        obj.mostrar();

        // Variables locales en main
        double temperatura = 22.5;
        boolean encendido = true;
    }
}
```

## Conversión entre tipos (casting)

- **Automático** (widening): de tipo más pequeño a más grande sin pérdida (ej. `int` → `double`).
- **Explícito** (narrowing): de tipo más grande a más pequeño, se debe hacer cast y puede perder datos.

```java
double d = 100.5;
int i = (int) d;        // i = 100 (pierde decimal)
```

## Buenas prácticas

- Inicializa siempre las variables locales antes de usarlas.
- Usa nombres descriptivos (`salarioBruto` en lugar de `sb`).
- Prefiere `final` para valores que no cambian.
- Declara las variables en el ámbito más reducido posible (cerca de donde se usan).

Con estos conceptos ya puedes manejar variables en Java de forma efectiva. Practica creando pequeños programas que declaren, asignen y operen con distintos tipos.