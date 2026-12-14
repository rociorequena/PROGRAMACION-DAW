package actividades.actividad3;

public class SumaMatrices {

    // Suma posicion a posicion los valores de las dos matrices y devuelve el resultado en una matriz C
    public static int[][] sumarMatrices(int[][] matrizA, int[][] matrizB) {
        int[][] matrizC = {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
        };

        // Recorre las filas (i) y las columnas (j) para calcular cada suma
        for (int i = 0; i < matrizA.length; i++) {
            for (int j = 0; j < matrizA[i].length; j++) {
                matrizC[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }

        return matrizC;
    }

    // Imprime una matriz de enteros por consola
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Declaracion de las matrices A y B
        int[][] matrizA = {
            {2, 0, 1},
            {3, 0, 0},
            {5, 1, 1}
        };

        int[][] matrizB = {
            {1, 0, 1},
            {1, 2, 1},
            {1, 0, 1}
        };

        // Guarda el resultado de la suma en la matriz C
        int[][] matrizC = sumarMatrices(matrizA, matrizB);

        // Muestra las tres matrices por pantalla
        System.out.println("Matriz A:");
        mostrarMatriz(matrizA);

        System.out.println();
        System.out.println("Matriz B:");
        mostrarMatriz(matrizB);

        System.out.println();
        System.out.println("Matriz C (A + B):");
        mostrarMatriz(matrizC);
    }
}
