package relacionEJ.actividad5;

import java.util.Scanner;

public class OperacionesMatrices {

    // Rellena una matriz con numeros aleatorios entre 1 y 10
    public static void rellenarAleatoria(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 10) + 1;
            }
        }
    }

    // Devuelve una matriz de x filas y 3 columnas: columna 0 suma, columna 1 producto y columna 2 media entera
    public static int[][] operarMatrices(int[][] matrizA, int[][] matrizB) {
        int filas = matrizA.length;
        int[][] resultado = new int[filas][3];

        for (int i = 0; i < filas; i++) {
            resultado[i][0] = matrizA[i][0] + matrizB[i][0];
            resultado[i][1] = matrizA[i][1] * matrizB[i][1];
            resultado[i][2] = (matrizA[i][2] + matrizB[i][2]) / 2;
        }

        return resultado;
    }

    // Rellena un texto con espacios hasta el ancho indicado para cuadrar las columnas
    public static String rellenarEspacios(String texto, int ancho) {
        while (texto.length() < ancho) {
            texto = texto + " ";
        }
        return texto;
    }

    // Imprime una matriz de enteros con sus columnas cuadradas
    public static void mostrarMatriz(int[][] matriz) {
        System.out.println("----------------------");
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(rellenarEspacios("" + matriz[i][j], 4) + " | ");
            }
            System.out.println();
        }
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;

        // Solicita el numero de filas x comprobando que sea mayor que 0
        System.out.print("Introduce el numero de filas (x) para las matrices: ");
        x = sc.nextInt();
        sc.nextLine();

        while (x <= 0) {
            System.out.print("El numero de filas tiene que ser mayor que 0. Introduce otro: ");
            x = sc.nextInt();
            sc.nextLine();
        }

        // Matrices dinamicas de x filas y 3 columnas
        int[][] matrizA = new int[x][3];
        int[][] matrizB = new int[x][3];

        // Rellena ambas matrices con valores aleatorios entre 1 y 10
        rellenarAleatoria(matrizA);
        rellenarAleatoria(matrizB);

        // Calcula la matriz resultado a partir de A y B
        int[][] matrizResultado = operarMatrices(matrizA, matrizB);

        // Muestra las tres matrices por consola
        System.out.println();
        System.out.println("Matriz A:");
        mostrarMatriz(matrizA);

        System.out.println();
        System.out.println("Matriz B:");
        mostrarMatriz(matrizB);

        System.out.println();
        System.out.println("Matriz Resultado (Col 1: Suma | Col 2: Producto | Col 3: Media entera):");
        mostrarMatriz(matrizResultado);

        sc.close();
    }
}
