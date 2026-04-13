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
