package calculadora;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class CalculadoraMatematica {
    public static void main(String[] args){
        try(Scanner entrada = new Scanner(System.in).useLocale(Locale.US)){
            ejecutarMenu(entrada);
        }
        System.out.println("El programa ha finalizado correctamente.");
    }
    private static void ejecutarMenu(Scanner entrada){
        boolean ejecutando = true;
        while(ejecutando){
            mostrarOpciones();
            int opcion = leerEntero(entrada, "Introduzca la opción: ");
            try{
                switch (opcion) {
                    case 1 -> {
                        double a = leerDouble(entrada, "Introduzca el primer número: ");
                        double b = leerDouble(entrada, "Introduzca el segundo número: ");
                        System.out.printf(Locale.US, "La suma es: %.2f%n", sumar(a, b));
                    }
                    case 2 -> {
                        double a = leerDouble(entrada, "Introduzca el primer número: ");
                        double b = leerDouble(entrada, "Introduzca el segundo número: ");
                        System.out.printf(Locale.US, "La resta es: %.2f%n", restar(a, b));
                    }
                    case 3 -> {
                        double a = leerDouble(entrada, "Introduzca el primer número: ");
                        double b = leerDouble(entrada, "Introduzca el segundo número: ");
                        System.out.printf(Locale.US, "La multiplicación es: %.2f%n", multiplicar(a, b));
                    }
                    case 4 -> {
                        double a = leerDouble(entrada, "Introduzca el dividendo: ");
                        double b = leerDouble(entrada, "Introduzca el divisor: ");
                        System.out.printf(Locale.US, "La división es: %.2f%n", dividir(a, b));
                    }
                    case 5 -> {
                        double base = leerDouble(entrada, "Introduzca la base: ");
                        double exponente = leerDouble(entrada, "Introduzca el exponente: ");
                        System.out.printf(Locale.US, "%.2f elevado a %.2f es: %.2f%n", base, exponente, potencia(base, exponente));
                    }
                    case 6 -> {
                        double numero = leerDouble(entrada, "Introduzca el número: ");
                        System.out.printf(Locale.US, "La raíz cuadrada de %.2f es: %.2f%n", numero, raizCuadrada(numero));
                    }
                    case 7 -> {
                        System.out.println("Saliendo de la calculadora...");
                        ejecutando = false;
                    }
                    default -> System.out.println("Opción no válida. Elija un número entre 1 y 7.");
                }
            }catch(ArithmeticException e){
                System.out.println("Error matemático: " + e.getMessage());
            }
        }
    }
    //------Mostrar las opciones de Menu-----
    private static void mostrarOpciones(){
        System.out.println("\n============ CALCULADORA ============");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Potencia");
        System.out.println("6. Raíz cuadrada");
        System.out.println("7. Salir");
    }
    //------Ingreso de datos Double y Enteros------------------
    private static int leerEntero(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return entrada.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
                entrada.nextLine();
            }
        }
    }
    private static double leerDouble(Scanner entrada, String mensaje){
        while(true){
            System.out.println(mensaje);
            try{
                double numero = entrada.nextDouble();
                if(!Double.isFinite(numero)){
                    System.out.println("Error: ingrese un número finito.");
                    continue;
                }
                return numero;
            }catch(InputMismatchException e){
                System.out.println("Error: debe ingresar un número válido (use punto para decimales).");
                entrada.nextLine();
            }
        }
    }
    //-------Operaciones Aritmeticas----------
    public static double sumar(double a, double b){
        return a + b;
    }
    public static double restar(double a, double b){
        return a - b;
    }
    public static double multiplicar(double a, double b){
        double resultado = a * b;
        if(!Double.isFinite(resultado)){
            throw new ArithmeticException("Resultado fuera del rango permitido.");
        }
        return resultado;
    }
    public static double dividir(double dividendo, double divisor){
        if(divisor == 0){
            throw new ArithmeticException("No es posible dividir entre cero.");
        }
        return dividendo / divisor;
    }
    public static double potencia(double base, double exponente){
        double resultado = Math.pow(base, exponente);
        if(!Double.isFinite(resultado)){
            throw new ArithmeticException("La operación produce un resultado no válido.");
        }
        return resultado;
    }
    public static double raizCuadrada(double numero){
        if(numero < 0){
            throw new ArithmeticException("No existe raíz cuadrada real de un número negativo.");
        }
        return Math.sqrt(numero);
    }
}
