package relacionEJ.actividad2;

import java.util.Scanner;

public class OrdenarMayorMenor {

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

    // Ordena el vector de mayor a menor mediante el metodo de la burbuja
    public static void ordenarBurbujaDescendente(int[] vector) {
        for (int i = 0; i < vector.length - 1; i++) {
            for (int j = 0; j < vector.length - i - 1; j++) {
                // Si el elemento actual es menor que el siguiente los intercambia
                if (vector[j] < vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad;

        // Solicita cuantos numeros introducir validando que sea mayor que 0
        System.out.print("¿Cuantos numeros quieres introducir? ");
        cantidad = sc.nextInt();
        sc.nextLine();

        while (cantidad <= 0) {
            System.out.print("Tiene que ser mayor que 0. Introduce otro numero: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        }

        // Crea el vector dinamico con el tamaño indicado
        int[] numeros = new int[cantidad];

        // Guarda cada numero introducido por teclado
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
            sc.nextLine();
        }

        // Muestra el vector original antes de ordenarlo
        System.out.println();
        System.out.print("Vector original: ");
        mostrarVector(numeros);

        // Ordena de mayor a menor y muestra el resultado
        ordenarBurbujaDescendente(numeros);
        System.out.print("Vector ordenado de mayor a menor: ");
        mostrarVector(numeros);

        sc.close();
    }
}
