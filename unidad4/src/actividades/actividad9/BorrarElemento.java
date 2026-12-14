package actividades.actividad9;

public class BorrarElemento {

    // Imprime un vector de enteros por consola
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

    // Cuenta las apariciones del valor a borrar y crea un vector nuevo copiando solo los elementos distintos
    public static int[] borrarValor(int[] vector, int valorABorrar) {
        int contador = 0;

        // Cuenta cuantas veces aparece el numero que se va a eliminar
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == valorABorrar) {
                contador++;
            }
        }

        // Crea el nuevo vector restando las posiciones eliminadas
        int[] resultado = new int[vector.length - contador];

        // Indice j para rellenar el nuevo vector solo con los valores distintos
        int j = 0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] != valorABorrar) {
                resultado[j] = vector[i];
                j++;
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        // Vector inicial de prueba
        int[] numeros = {2, 3, 5, 7, 8, 2};

        System.out.print("Vector original: ");
        mostrarVector(numeros);

        // Prueba borrando el valor 2 del vector
        int[] sinDos = borrarValor(numeros, 2);
        System.out.print("Vector tras quitar el 2: ");
        mostrarVector(sinDos);

        // Prueba borrando el valor 7 del vector
        int[] sinSiete = borrarValor(numeros, 7);
        System.out.print("Vector tras quitar el 7: ");
        mostrarVector(sinSiete);
    }
}
