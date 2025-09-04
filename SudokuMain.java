import java.util.Scanner;

public class SudokuMain {
    private static Scanner scanner = new Scanner(System.in);
    private static final int TAMANIO = 9;
    private static final int SUBCUADRO = 3;

    public static void main(String[] args) {
        System.out.println("SUDOKU SOLVER RECURSIVO");
        System.out.println("======================");

        // Pedir al usuario que ingrese el tablero
        int[][] tablero = leerTableroSudoku();

        // Mostrar el tablero que ingreso el usuario
        System.out.println("\nTablero inicial:");
        imprimirTableroRecursivo(tablero, 0, 0);
        System.out.println();

        // Intentar resolver el sudoku
        System.out.println("\nResolviendo sudoku");
        boolean resuelto = resolver(tablero);

        // Mostrar el resultado
        if (resuelto) {
            System.out.println("Sudoku resuelto");
            System.out.println("Tablero solucion:");
            imprimirTableroRecursivo(tablero, 0, 0);
            System.out.println();
        } else {
            System.out.println("No se pudo resolver el sudoku");
        }
    }

    // Metodo principal para resolver el sudoku
    public static boolean resolver(int[][] tablero) {
        // Buscar una celda vacia en el tablero
        int[] celdaVacia = encontrarCeldaVacia(tablero, 0, 0);
        // Si no hay celdas vacias el sudoku esta resuelto
        if (celdaVacia == null) return true;

        // Obtener la posicion de la celda vacia
        int fila = celdaVacia[0];
        int columna = celdaVacia[1];

        // Probar numeros del 1 al 9 en esa celda
        return probarNumeros(tablero, fila, columna, 1);
    }

    // Probar numeros en una celda
    private static boolean probarNumeros(int[][] tablero, int fila, int columna, int num) {
        // Si ya probamos todos los numeros no hay solucion
        if (num > 9) return false;

        // Verificar si el numero es valido en esta posicion
        if (esMovimientoValido(tablero, fila, columna, num)) {
            // Poner el numero en la celda
            tablero[fila][columna] = num;

            // Intentar resolver el resto del tablero
            if (resolver(tablero)) {
                return true;
            }

            // Si no funciona quitar el numero
            tablero[fila][columna] = 0;
        }

        // Probar el siguiente numero
        return probarNumeros(tablero, fila, columna, num + 1);
    }

    // Buscar la siguiente celda vacia
    private static int[] encontrarCeldaVacia(int[][] tablero, int fila, int columna) {
        // Si llegamos al final del tablero
        if (fila >= TAMANIO) return null;
        // Si llegamos al final de la fila pasar a la siguiente
        if (columna >= TAMANIO) return encontrarCeldaVacia(tablero, fila + 1, 0);

        // Si encontramos una celda vacia devolver su posicion
        if (tablero[fila][columna] == 0) {
            return new int[]{fila, columna};
        }

        // Buscar en la siguiente celda
        return encontrarCeldaVacia(tablero, fila, columna + 1);
    }

    // Verificar si un numero es valido en una posicion
    private static boolean esMovimientoValido(int[][] tablero, int fila, int columna, int num) {
        return !existeEnFila(tablero, fila, num, 0) &&
                !existeEnColumna(tablero, columna, num, 0) &&
                !existeEnSubcuadro(tablero, fila - fila % SUBCUADRO, columna - columna % SUBCUADRO, num, 0, 0);
    }

    // Verificar si el numero ya existe en la fila
    private static boolean existeEnFila(int[][] tablero, int fila, int num, int columna) {
        if (columna >= TAMANIO) return false;
        if (tablero[fila][columna] == num) return true;
        return existeEnFila(tablero, fila, num, columna + 1);
    }

    // Verificar si el numero ya existe en la columna
    private static boolean existeEnColumna(int[][] tablero, int columna, int num, int fila) {
        if (fila >= TAMANIO) return false;
        if (tablero[fila][columna] == num) return true;
        return existeEnColumna(tablero, columna, num, fila + 1);
    }

    // Verificar si el numero ya existe en el cuadro 3x3
    private static boolean existeEnSubcuadro(int[][] tablero, int inicioFila, int inicioColumna, int num, int i, int j) {
        if (i >= SUBCUADRO) return false;
        if (j >= SUBCUADRO) return existeEnSubcuadro(tablero, inicioFila, inicioColumna, num, i + 1, 0);

        if (tablero[inicioFila + i][inicioColumna + j] == num) return true;

        return existeEnSubcuadro(tablero, inicioFila, inicioColumna, num, i, j + 1);
    }

    // Imprimir el tablero de sudoku
    private static void imprimirTableroRecursivo(int[][] tablero, int fila, int columna) {
        if (fila >= TAMANIO) return;
        if (columna >= TAMANIO) {
            System.out.println();
            // Dibujar lineas entre cuadros 3x3
            if ((fila + 1) % SUBCUADRO == 0 && fila != TAMANIO - 1) {
                System.out.println("------+-------+------");
            }
            imprimirTableroRecursivo(tablero, fila + 1, 0);
            return;
        }

        // Dibujar lineas verticales entre cuadros 3x3
        if (columna % SUBCUADRO == 0 && columna != 0) {
            System.out.print("| ");
        }

        // Imprimir punto para celdas vacias o el numero
        System.out.print(tablero[fila][columna] == 0 ? "." : tablero[fila][columna]);
        System.out.print(" ");

        imprimirTableroRecursivo(tablero, fila, columna + 1);
    }

    // Leer el tablero completo del usuario
    private static int[][] leerTableroSudoku() {
        int[][] tablero = new int[9][9];
        System.out.println("Ingrese el tablero de sudoku (9x9):");
        System.out.println("Use 0 para celdas vacias numeros del 1-9 para celdas llenas");
        System.out.println("Ingrese fila por fila separando numeros por espacios:");

        leerFilasTablero(tablero, 0);
        return tablero;
    }

    // Leer cada fila del tablero
    private static void leerFilasTablero(int[][] tablero, int fila) {
        if (fila >= 9) return;

        // Leer una fila con validacion
        leerFilaConValidacion(tablero, fila);

        // Leer la siguiente fila
        leerFilasTablero(tablero, fila + 1);
    }

    // Leer una fila con validacion recursiva
    private static void leerFilaConValidacion(int[][] tablero, int fila) {
        System.out.print("Fila " + (fila + 1) + ": ");
        String linea = scanner.nextLine().trim();
        String[] numeros = linea.split("\\s+");

        // Validar que haya exactamente 9 numeros
        if (numeros.length != 9) {
            System.out.println("Debe ingresar exactamente 9 numeros");
            leerFilaConValidacion(tablero, fila);
            return;
        }

        // Intentar procesar los numeros
        try {
            leerNumerosFila(tablero, fila, numeros, 0);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese solo numeros del 0 al 9 separados por espacios");
            leerFilaConValidacion(tablero, fila);
        }
    }

    // Leer los numeros de una fila
    private static void leerNumerosFila(int[][] tablero, int fila, String[] numeros, int columna) {
        if (columna >= 9) return;

        int num = Integer.parseInt(numeros[columna]);
        if (num < 0 || num > 9) {
            throw new NumberFormatException();
        }
        tablero[fila][columna] = num;

        leerNumerosFila(tablero, fila, numeros, columna + 1);
    }

    // Metodo para leer un numero entero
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