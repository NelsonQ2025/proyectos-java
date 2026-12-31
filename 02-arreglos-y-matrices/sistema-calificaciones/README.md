# Sistema de Gestión de Calificaciones en Consola ☕

Aplicación de consola desarrollada en **Java** para administrar estudiantes y sus calificaciones utilizando arreglos unidimensionales, matrices y validaciones estrictas de entrada.

## 🚀 Funcionalidades
- **Registro de estudiantes y notas:** Permite definir la cantidad de estudiantes, valida nombres duplicados y solicita confirmación (`S/N`) antes de sobrescribir registros existentes.
- **Visualización:** Muestra la lista completa de estudiantes con sus respectivas notas formateadas.
- **Cálculos académicos:**
  - Promedio individual por estudiante.
  - Estado de aprobación (Aprobado / Reprobado según nota mínima `51.0`).
  - Promedio general del grupo.
  - Estudiante con el promedio más alto.
- **Búsqueda:** Localiza a un estudiante por nombre (insensible a mayúsculas/minúsculas).

## 🛠️ Conceptos aplicados
- Arreglos (`String[]`) y matrices bidimensionales (`int[][]`).
- Constantes (`static final`) para evitar números mágicos.
- Validación de datos con expresiones regulares (`Regex`) y control de rangos.
- Manejo de excepciones (`InputMismatchException`) y limpieza de buffer de `Scanner`.
- Programación modular y reutilización de métodos.

## ▶️ Cómo ejecutar el proyecto
```bash
javac SistemaDeCalificacion.java
java sistema_calificaciones.SistemaDeCalificacion
