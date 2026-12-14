package actividades.actividad12_13_14;

import java.util.Scanner;

public class OchoReinas {

    // Constante con el tamaño del tablero de ajedrez (8x8)
    public static final int N = 8;

    // Imprime el tablero final donde 1 representa una reina y 0 una casilla vacia
    public static void imprimirTablero(int[][] tablero) {
        System.out.println();
        System.out.println("Solucion encontrada para las 8 reinas:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Comprueba si es seguro colocar una reina en (fila, col) revisando solo las filas superiores
    public static boolean esSeguro(int[][] tablero, int fila, int col) {
        // Revisa la columna hacia arriba
        for (int i = 0; i < fila; i++) {
            if (tablero[i][col] == 1) {
                return false;
            }
        }

        // Revisa la diagonal superior izquierda
        int i = fila - 1;
        int j = col - 1;
        while (i >= 0 && j >= 0) {
            if (tablero[i][j] == 1) {
                return false;
            }
            i--;
            j--;
        }

        // Revisa la diagonal superior derecha
        i = fila - 1;
        j = col + 1;
        while (i >= 0 && j < N) {
            if (tablero[i][j] == 1) {
                return false;
            }
            i--;
            j++;
        }

        // Si ninguna reina amenaza la casilla devuelve true
        return true;
    }

    // Funcion recursiva con backtracking que intenta colocar una reina en cada fila
    public static boolean resolver(int[][] tablero, int fila) {
        // Caso base: si llega a N todas las reinas estan colocadas
        if (fila == N) {
            return true;
        }

        // Prueba cada columna de la fila actual
        for (int columna = 0; columna < N; columna++) {
            if (esSeguro(tablero, fila, columna)) {
                // Coloca la reina en esa casilla (caso recursivo)
                tablero[fila][columna] = 1;

                // Intenta resolver el resto del tablero desde la fila siguiente
                if (resolver(tablero, fila + 1)) {
                    return true;
                }

                // Si no hay solucion por este camino retira la reina (backtracking)
                tablero[fila][columna] = 0;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crea el tablero 8x8 y lo inicializa con ceros
        int[][] tablero = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                tablero[i][j] = 0;
            }
        }
        int primeraColumna;

        // Solicita la columna inicial de la primera reina validando que este entre 0 y 7
        do {
            System.out.print("Introduce la columna para la primera reina (0 a 7): ");
            primeraColumna = sc.nextInt();
            sc.nextLine();
            if (primeraColumna < 0 || primeraColumna >= N) {
                System.out.println("Error: la columna tiene que estar entre 0 y 7.");
            }
        } while (primeraColumna < 0 || primeraColumna >= N);

        // Fija la primera reina en la fila 0
        tablero[0][primeraColumna] = 1;

        // Llama a la funcion recursiva empezando por la fila 1
        if (resolver(tablero, 1)) {
            imprimirTablero(tablero);
        } else {
            System.out.println("No hay solucion con la reina en esa columna.");
        }

        sc.close();
    }
}
