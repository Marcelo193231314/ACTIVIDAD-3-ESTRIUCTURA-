import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SubsetSumMain {
    // Para leer lo que escribe el usuario
    private static Scanner scanner = new Scanner(System.in);
    // Donde guardamos los grupos de numeros que suman lo que queremos
    private static List<List<Integer>> subconjuntosEncontrados;

    // Donde empieza el programa
    public static void main(String[] args) {
        // Titulo del programa
        System.out.println("SUBSET SUM RECURSIVO");
        System.out.println("====================");

        // Preguntar cuantos numeros va a tener el conjunto
        int tamaño = leerEnteroConValidacion("Cuantos numeros desea ingresar en el conjunto? ");

        // Crear un arreglo para guardar los numeros
        int[] conjunto = new int[tamaño];
        // Pedir que ingrese los numeros uno por uno
        System.out.println("Ingrese los " + tamaño + " numeros:");
        leerConjuntoRecursivo(conjunto, 0);

        // Preguntar que numero quiere que sumen los grupos
        int objetivo = leerEntero("Ingrese el valor objetivo a sumar: ");

        // Empezar a buscar
        System.out.println("Buscando subconjuntos");
        subconjuntosEncontrados = new ArrayList<>();
        List<Integer> subconjuntoActual = new ArrayList<>();
        encontrarSubconjuntosRecursivo(conjunto, 0, objetivo, 0, subconjuntoActual);

        // Mostrar lo que encontramos
        imprimirResultados(conjunto, objetivo);
    }

    // Para asegurarnos que el tamaño sea mayor a cero
    private static int leerEnteroConValidacion(String mensaje) {
        int valor = leerEntero(mensaje);
        if (valor <= 0) {
            System.out.println("El tamaño debe ser mayor a 0");
            return leerEnteroConValidacion(mensaje);
        }
        return valor;
    }

    // Leer todos los numeros del conjunto
    private static void leerConjuntoRecursivo(int[] conjunto, int indice) {
        if (indice >= conjunto.length) return;

        conjunto[indice] = leerEntero("Ingrese el numero " + (indice + 1) + ": ");
        leerConjuntoRecursivo(conjunto, indice + 1);
    }

    // Buscar grupos de numeros que sumen el objetivo
    private static void encontrarSubconjuntosRecursivo(int[] conjunto, int indice, int objetivo, int sumaActual, List<Integer> subconjuntoActual) {
        // Si encontramos un grupo que suma exacto lo guardamos
        if (sumaActual == objetivo) {
            subconjuntosEncontrados.add(new ArrayList<>(subconjuntoActual));
            return;
        }

        // Si nos pasamos del objetivo o ya no hay mas numeros paramos
        if (sumaActual > objetivo || indice >= conjunto.length) {
            return;
        }

        // Probar incluyendo el numero actual
        subconjuntoActual.add(conjunto[indice]);
        encontrarSubconjuntosRecursivo(conjunto, indice + 1, objetivo, sumaActual + conjunto[indice], subconjuntoActual);

        // Probar sin incluir el numero actual
        subconjuntoActual.remove(subconjuntoActual.size() - 1);
        encontrarSubconjuntosRecursivo(conjunto, indice + 1, objetivo, sumaActual, subconjuntoActual);
    }

    // Mostrar los resultados de la busqueda
    private static void imprimirResultados(int[] conjunto, int objetivo) {
        System.out.println("Resultados");
        System.out.print("Conjunto: [");
        imprimirConjunto(conjunto, 0);
        System.out.println("]");
        System.out.println("Objetivo: " + objetivo);

        if (subconjuntosEncontrados.isEmpty()) {
            System.out.println("No se encontraron subconjuntos que sumen " + objetivo);
        } else {
            System.out.println("Se encontraron " + subconjuntosEncontrados.size() + " subconjunto(s):");
            imprimirSubconjuntos(subconjuntosEncontrados, 0);
        }
    }

    // Imprimir todos los numeros del conjunto original
    private static void imprimirConjunto(int[] conjunto, int indice) {
        if (indice >= conjunto.length) return;

        System.out.print(conjunto[indice]);
        if (indice < conjunto.length - 1) System.out.print(" ");
        imprimirConjunto(conjunto, indice + 1);
    }

    // Imprimir cada grupo de numeros que encontramos
    private static void imprimirSubconjuntos(List<List<Integer>> subconjuntos, int indice) {
        if (indice >= subconjuntos.size()) return;

        List<Integer> subconjunto = subconjuntos.get(indice);
        int suma = calcularSumaRecursivo(subconjunto, 0, 0);

        System.out.print((indice + 1) + ". [");
        imprimirLista(subconjunto, 0);
        System.out.println("] = " + suma);

        imprimirSubconjuntos(subconjuntos, indice + 1);
    }

    // Imprimir los numeros de un grupo
    private static void imprimirLista(List<Integer> lista, int indice) {
        if (indice >= lista.size()) return;

        System.out.print(lista.get(indice));
        if (indice < lista.size() - 1) System.out.print(" ");
        imprimirLista(lista, indice + 1);
    }

    // Calcular cuanto suman los numeros de un grupo
    private static int calcularSumaRecursivo(List<Integer> numeros, int indice, int suma) {
        if (indice >= numeros.size()) return suma;
        return calcularSumaRecursivo(numeros, indice + 1, suma + numeros.get(indice));
    }

    // Leer un numero del teclado y asegurarse que sea valido
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        String entrada = scanner.nextLine().trim();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese un numero valido");
            return leerEntero(mensaje);
        }
    }
}