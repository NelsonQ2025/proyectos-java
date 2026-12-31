package sistema_calificaciones;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class SistemaDeCalificacion {
    //Constantes utilizadas
    private static final int CANTIDAD_NOTAS = 3;
    private static final int NOTA_MINIMA = 0;
    private static final int NOTA_MAXIMA = 100;
    private static final double NOTA_APROBACION = 51.0;
    
    private static String[] estudiantes;
    private static int[][] notas;
    
    public static void main(String[] args){
        try(Scanner entrada = new Scanner(System.in)){
            ejecutarMenu(entrada);
        }
    }
    // Metodo para mostrar el menu
    public static void mostrarMenu() {
        System.out.println("\n========== SISTEMA DE CALIFICACIONES ==========");
        System.out.println("1. Registrar estudiantes y notas");
        System.out.println("2. Mostrar estudiantes y notas");
        System.out.println("3. Calcular promedios individuales");
        System.out.println("4. Determinar aprobados y reprobados");
        System.out.println("5. Buscar estudiante por nombre");
        System.out.println("6. Mostrar promedio general del grupo");
        System.out.println("7. Mostrar estudiante con promedio más alto");
        System.out.println("8. Salir");
        System.out.println("===============================================");
    }
    //metodo para ejecutar el Menu
     public static void ejecutarMenu(Scanner esc) {
        boolean enEjecucion = true;

        while (enEjecucion) {
            mostrarMenu();
            int opcion = leerEntero(esc, "Ingresa una opción (1-8): ");

            switch (opcion) {
                case 1 -> registrarEstudiantes(esc);
                case 2 -> mostrarEstudiantes();
                case 3 -> mostrarPromedios();
                case 4 -> mostrarEstadoAprobacion();
                case 5 -> buscarEstudiante(esc);
                case 6 -> mostrarPromedioGeneral();
                case 7 -> mostrarMejorEstudiante();
                case 8 -> {
                    System.out.println("Saliendo del sistema...");
                    enEjecucion = false;
                }
                default -> System.out.println("Error: Opción no válida. Elija un número entre 1 y 8.");
            }
        }
    }
    //Metodo para ingresar numeros enteros
    public static int leerEntero(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int numero = entrada.nextInt();
                entrada.nextLine();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero válido.");
                entrada.nextLine();
            }
        }
    }
    public static int leerEnteroEnRango(Scanner entrada, String mensaje, int min, int max) {
        int numero;
        do {
            numero = leerEntero(entrada, mensaje);
            if (numero < min || numero > max) {
                System.out.println("Error: El valor debe estar entre " + min + " y " + max + ".");
            }
        } while (numero < min || numero > max);
        return numero;
    }
    //Metodo para ingresar cadenas de texto
    public static String leerString(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String cadena = entrada.nextLine().trim();
            if (cadena.isEmpty() || !cadena.matches("[\\p{L}\\s'-]+")) {
                System.out.println("Error: Ingrese un nombre válido (solo letras y espacios).");
            } else {
                return cadena;
            }
        }
    }
    //Metodo para registrar estudiantes.
    public static void registrarEstudiantes(Scanner sc) {
           // Verificar si ya existen registros previos
        if (estudiantes != null && estudiantes.length > 0) {
            System.out.println("\n⚠️ ADVERTENCIA: Ya existen " + estudiantes.length + " estudiante(s) registrado(s).");
            System.out.println("Si continúa, se borrarán y reemplazarán todos los datos actuales.");
            if (!confirmarAccion(sc, "¿Desea continuar y reemplazar los registros?")) {
                System.out.println("Operación cancelada. Se mantuvieron los registros anteriores.");
                return;
            }
        }
        int n;
        do {
            n = leerEntero(sc, "¿Cuántos estudiantes desea ingresar?: ");
            if (n <= 0) {
                System.out.println("Error: Debe registrar al menos 1 estudiante.");
            }
        } while (n <= 0);

        estudiantes = new String[n];
        notas = new int[n][CANTIDAD_NOTAS];

        for (int i = 0; i < n; i++) {
            String nombre;
            boolean repetido;
       
            do {
                nombre = leerString(sc, "\nIngrese el nombre del estudiante " + (i + 1) + ": ");
                repetido = existeEstudiante(nombre);
                if (repetido) {
                    System.out.println("Error: El estudiante '" + nombre + "' ya está registrado. Ingrese otro nombre.");
                }
            } while (repetido);

            estudiantes[i] = nombre;

            for (int j = 0; j < CANTIDAD_NOTAS; j++) {
                notas[i][j] = leerEnteroEnRango(
                    sc,
                    "Ingrese la nota " + (j + 1) + " de " + estudiantes[i] + " (" + NOTA_MINIMA + "-" + NOTA_MAXIMA + "): ",
                    NOTA_MINIMA,
                    NOTA_MAXIMA
                );
            }
        }
        System.out.println("Registro completado con éxito.");
    }
    //Metodo para mostrar a los estudiantes
    public static void mostrarEstudiantes() {
        if (!verificarDatosDisponibles()) return;

        System.out.println("\n--- LISTA DE ESTUDIANTES ---");
        for (int i = 0; i < estudiantes.length; i++) {
            System.out.printf("Estudiante: %-15s | Notas: ", estudiantes[i]);
            for (int j = 0; j < CANTIDAD_NOTAS; j++) {
                System.out.print(notas[i][j] + (j < CANTIDAD_NOTAS - 1 ? " | " : ""));
            }
            System.out.println();
        }
    }
    //Metodo para verificar si la lista ya tiene registros o no
    private static boolean verificarDatosDisponibles() {
        if (estudiantes == null || estudiantes.length == 0) {
            System.out.println("Aviso: No hay estudiantes registrados. Use la opción 1 primero.");
            return false;
        }
        return true;
    }
    //Metodo para calcular promedio.
    private static double calcularPromedioIndividual(int indiceEstudiante) {
        double suma = 0;
        for (int j = 0; j < CANTIDAD_NOTAS; j++) {
            suma += notas[indiceEstudiante][j];
        }
        return suma / CANTIDAD_NOTAS;
    }
    //Metodo para mostrar promedios.
    public static void mostrarPromedios() {
        if (!verificarDatosDisponibles()) return;

        System.out.println("\n--- PROMEDIOS INDIVIDUALES ---");
        for (int i = 0; i < estudiantes.length; i++) {
            double promedio = calcularPromedioIndividual(i);
            System.out.printf(Locale.US, "Estudiante: %-15s | Promedio: %.2f%n", estudiantes[i], promedio);
        }
    }
    //Metodo para mostrar aprobados.
    public static void mostrarEstadoAprobacion() {
        if (!verificarDatosDisponibles()) return;

        System.out.println("\n--- ESTADO DE APROBACIÓN ---");
        for (int i = 0; i < estudiantes.length; i++) {
            double promedio = calcularPromedioIndividual(i);
            String estado = (promedio >= NOTA_APROBACION) ? "APROBADO" : "REPROBADO";
            System.out.printf(Locale.US, "Estudiante: %-15s | Promedio: %.2f | Estado: %s%n", estudiantes[i], promedio, estado);
        }
    }
    //Metodo para buscar un estudiante.
      public static void buscarEstudiante(Scanner sc) {
        if (!verificarDatosDisponibles()) return;

        String nombreBuscado = leerString(sc, "Ingrese el nombre del estudiante a buscar: ");
        int indice = obtenerIndiceEstudiante(nombreBuscado);

        if (indice != -1) {
            double promedio = calcularPromedioIndividual(indice);
            System.out.printf(Locale.US, "Encontrado -> %s | Notas: [%d, %d, %d] | Promedio: %.2f%n",
                    estudiantes[indice], notas[indice][0], notas[indice][1], notas[indice][2], promedio);
        } else {
            System.out.println("El estudiante '" + nombreBuscado + "' no se encuentra registrado.");
        }
    }
    private static int obtenerIndiceEstudiante(String nombre) {
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null && estudiantes[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }
    //Metodo para buscar promedio en general.
     public static void mostrarPromedioGeneral() {
        if (!verificarDatosDisponibles()) return;

        double sumaPromedios = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            sumaPromedios += calcularPromedioIndividual(i);
        }
        double promedioGrupo = sumaPromedios / estudiantes.length;
        System.out.printf(Locale.US, "Promedio general del grupo: %.2f%n", promedioGrupo);
    }
    //Metodo para mostrar al mejor estudiante.
    public static void mostrarMejorEstudiante() {
        if (!verificarDatosDisponibles()) return;

        double maxPromedio = -1.0;
        int indiceMejor = 0;

        for (int i = 0; i < estudiantes.length; i++) {
            double promedioActual = calcularPromedioIndividual(i);
            if (promedioActual > maxPromedio) {
                maxPromedio = promedioActual;
                indiceMejor = i;
            }
        }
        System.out.printf(Locale.US, "Estudiante con el promedio más alto: %s (%.2f)%n", estudiantes[indiceMejor], maxPromedio);
    }
    //Metodo para verificar si existen repetidos en los registros.
    private static boolean existeEstudiante(String nombre) {
        if (estudiantes == null) {
            return false;
        }
        for (String estudiante : estudiantes) {
            if (estudiante != null &&
                estudiante.equalsIgnoreCase(nombre)) {
                return true;
            }
        }   
        return false;
    }
    // Método para confirmar acciones importantes (S/N)
    public static boolean confirmarAccion(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje + " (S/N): ");
            String respuesta = entrada.nextLine().trim().toUpperCase();
            if (respuesta.equals("S") || respuesta.equals("SI") || respuesta.equals("SÍ")) {
                return true;
            } else if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            } else {
                System.out.println("Error: Responda únicamente con 'S' (Sí) o 'N' (No).");
            }
        }
    }
}
