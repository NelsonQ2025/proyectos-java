# Calculadora Matemática en Consola ☕

Aplicación de consola desarrollada en **Java** que permite realizar operaciones matemáticas básicas y avanzadas mediante un menú interactivo, aplicando validaciones estrictas de entrada y manejo de excepciones.

## 🚀 Funcionalidades
- **Operaciones básicas:** Suma, resta, multiplicación y división (con soporte para números decimales).
- **Operaciones avanzadas:** Potencia y raíz cuadrada.
- **Control de errores matemáticos:**
  - División entre cero (`throw new ArithmeticException`).
  - Raíz cuadrada de números negativos.
  - Detección de desbordamiento o resultados no finitos (`Infinity` / `NaN`) mediante `Double.isFinite()`.
- **Validación de entrada:** Si el usuario introduce texto o valores no válidos, el programa captura el error, limpia el buffer y vuelve a solicitar el dato sin cerrarse.

## 🛠️ Conceptos y buenas prácticas aplicadas
- Estructuras de control (`while`, `switch` moderno con flecha `->`).
- Programación modular (separación en métodos con una sola responsabilidad).
- Manejo de excepciones (`try-catch`, `throw`, `InputMismatchException`, `ArithmeticException`).
- Uso de `try-with-resources` para el cierre automático de `Scanner`.
- Formato numérico consistente con `Locale.US`.

## ▶️ Cómo ejecutar el proyecto
1. Asegúrate de tener instalado **Java JDK 14 o superior**.
2. Abre una terminal en la carpeta raíz del proyecto (`calculadora-matematica`).
3. Compila y ejecuta el programa con los siguientes comandos:

```bash
javac calculadora/CalculadoraMatematica.java
java calculadora.CalculadoraMatematica
