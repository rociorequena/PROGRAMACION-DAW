package relacionEJ.actividad3;

public class MaximoMinimoArray {

    // Recorre el vector para obtener el valor maximo y minimo y los devuelve en un array de 2 posiciones
    public static int[] calcularMaxMin(int[] vector) {
        int maximo = 0;
        int minimo = 0;

        for (int i = 0; i < vector.length; i++) {
            // Inicializa maximo y minimo en la primera vuelta con el primer valor del array
            if (i == 0) {
                maximo = vector[i];
                minimo = vector[i];
            } else {
                if (vector[i] > maximo) {
                    maximo = vector[i];
                }
                if (vector[i] < minimo) {
                    minimo = vector[i];
                }
            }
        }

        // Guarda el maximo en la posicion 0 y el minimo en la posicion 1
        int[] resultado = {maximo, minimo};
        return resultado;
    }

    // Imprime un vector de enteros por pantalla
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

    public static void main(String[] args) {
        // Vector de prueba con numeros positivos y negativos
        int[] datos = {14, -3, 27, 8, 0, 42, -9, 15};

        System.out.print("Array introducido: ");
        mostrarVector(datos);

        // Recoge el array devuelto con el maximo y el minimo
        int[] maxMin = calcularMaxMin(datos);

        System.out.print("Array devuelto [maximo, minimo]: ");
        mostrarVector(maxMin);
        System.out.println("Valor maximo: " + maxMin[0]);
        System.out.println("Valor minimo: " + maxMin[1]);
    }
}
