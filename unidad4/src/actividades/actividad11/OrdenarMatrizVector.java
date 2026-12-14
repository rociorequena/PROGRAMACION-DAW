package actividades.actividad11;

public class OrdenarMatrizVector {

    // Imprime la matriz por consola
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Imprime el vector por consola
    public static void mostrarVector(int[] vector) {
        System.out.print("{ ");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i]);
            if (i < vector.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }

    // Copia todos los elementos de la matriz en un unico vector de tamaño filas * columnas
    public static int[] pasarMatrizAVector(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[] vector = new int[filas * columnas];

        // Contador pos para ir asignando cada elemento de la matriz al vector
        int pos = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                vector[pos] = matriz[i][j];
                pos++;
            }
        }

        return vector;
    }

    // Ordena el vector de menor a mayor mediante el metodo de la burbuja
    public static void ordenarBurbuja(int[] vector) {
        for (int i = 0; i < vector.length - 1; i++) {
            for (int j = 0; j < vector.length - i - 1; j++) {
                if (vector[j] > vector[j + 1]) {
                    // Intercambio de posiciones usando una variable auxiliar
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        // Matriz inicial de prueba
        int[][] matrizA = {
            {3, 7, 1},
            {4, -4, 2},
            {5, 0, 5}
        };

        System.out.println("Matriz original:");
        mostrarMatriz(matrizA);

        // Pasa el contenido de la matriz a un vector y lo muestra sin ordenar
        int[] vectorDatos = pasarMatrizAVector(matrizA);
        System.out.println();
        System.out.print("Vector sacado de la matriz (sin ordenar): ");
        mostrarVector(vectorDatos);

        // Ordena el vector de menor a mayor y muestra el resultado
        ordenarBurbuja(vectorDatos);
        System.out.print("Vector ordenado de menor a mayor: ");
        mostrarVector(vectorDatos);
    }
}
