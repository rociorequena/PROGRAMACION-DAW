package actividades.actividad10;

public class InsertarElemento {

    // Imprime el contenido de un vector de enteros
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

    // Inserta un entero en la posicion indicada; si supera el tamaño actual rellena con ceros los huecos
    public static int[] insertarEnPosicion(int[] vector, int valor, int posicion) {
        // Si la posicion es negativa avisa y devuelve el vector sin cambios
        if (posicion < 0) {
            System.out.println("Error: la posicion no puede ser negativa.");
            return vector;
        }

        // Calcula el tamaño del nuevo vector segun la posicion indicada
        int tamanio;
        if (posicion < vector.length) {
            tamanio = vector.length + 1;
        } else {
            tamanio = posicion + 1;
        }

        // Crea el nuevo vector con el tamaño calculado
        int[] resultado = new int[tamanio];

        // Copia los elementos desde el inicio hasta la posicion de insercion o el final del vector original
        int i;
        for (i = 0; i < vector.length && i < posicion; i++) {
            resultado[i] = vector[i];
        }

        // Si la posicion supera el tamaño original rellena con ceros hasta ella y coloca el valor
        if (i == vector.length) {
            for (int k = vector.length; k < posicion; k++) {
                resultado[k] = 0;
            }
            resultado[posicion] = valor;
        } else {
            // Si la posicion esta dentro del vector inserta el valor y desplaza el resto una posicion
            resultado[i] = valor;
            for (int k = i; k < vector.length; k++) {
                resultado[k + 1] = vector[k];
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        int[] original = {1, 2, 3};

        System.out.print("Vector original: ");
        mostrarVector(original);

        // Insercion en una posicion intermedia (posicion 1 -> {1, 4, 2, 3})
        int[] caso1 = insertarEnPosicion(original, 4, 1);
        System.out.print("Insertar 4 en posicion 1: ");
        mostrarVector(caso1);

        // Insercion en una posicion mayor al tamaño actual (posicion 5 -> {1, 2, 3, 0, 0, 4})
        int[] caso2 = insertarEnPosicion(original, 4, 5);
        System.out.print("Insertar 4 en posicion 5: ");
        mostrarVector(caso2);

        // Insercion justo al final del vector (posicion 3 -> {1, 2, 3, 9})
        int[] caso3 = insertarEnPosicion(original, 9, 3);
        System.out.print("Insertar 9 en posicion 3: ");
        mostrarVector(caso3);

        // Comprobacion con posicion negativa
        insertarEnPosicion(original, 5, -1);
    }
}
