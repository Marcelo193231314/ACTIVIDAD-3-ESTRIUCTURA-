import java.util.Scanner;

public class FibonacciMain {
    // Variable para leer lo que escribe el usuario
    private static Scanner scanner = new Scanner(System.in);

    // Metodo principal donde empieza el programa
    public static void main(String[] args) {
        // Mostrar el titulo del programa
        System.out.println("FIBONACCI RECURSIVO");


        // Pedir al usuario que ingrese un numero
        int n = leerEntero("Ingrese el valor maximo para la serie de Fibonacci: ");

        // Revisar si el numero es negativo
        if (n < 0) {
            // Mostrar error si es negativo
            System.out.println("Error: n debe ser mayor o igual a 0");
            // Terminar el programa
            return;
        }

        // Mostrar hasta que numero vamos a calcular
        System.out.println("Serie de Fibonacci hasta " + n + ":");
        // Llamar al metodo que imprime todos los numeros
        imprimirSerieRecursivo(n, 0);
    }

    // Metodo que imprime todos los numeros de Fibonacci
    private static void imprimirSerieRecursivo(int n, int i) {
        // Parar cuando lleguemos al numero que pidio el usuario
        if (i > n) return;

        // Mostrar el numero actual de Fibonacci
        System.out.println("F(" + i + ") = " + calcularRecursivo(i));
        // Llamarse a si mismo para el siguiente numero
        imprimirSerieRecursivo(n, i + 1);
    }

    // Metodo que calcula cada numero de Fibonacci
    private static int calcularRecursivo(int n) {
        // El primer numero de Fibonacci es 0
        if (n == 0) return 0;
        // El segundo numero de Fibonacci es 1
        if (n == 1) return 1;
        // Para los demas sumar los dos anteriores
        return calcularRecursivo(n - 1) + calcularRecursivo(n - 2);
    }

    // Metodo para leer numeros del teclado
    private static int leerEntero(String mensaje) {
        // Mostrar el mensaje al usuario
        System.out.print(mensaje);
        // Leer lo que escribio el usuario
        String entrada = scanner.nextLine().trim();

        // Intentar convertir el texto a numero
        try {
            // Convertir y devolver el numero
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            // Si no es numero mostrar error
            System.out.println("Error: Ingrese un numero valido");
            // Volver a pedir el numero
            return leerEntero(mensaje);
        }
    }
}