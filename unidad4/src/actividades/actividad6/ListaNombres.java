package actividades.actividad6;

import java.util.Scanner;

public class ListaNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad;

        // Solicita cuantos nombres almacenar comprobando que sea mayor que 0
        System.out.print("¿Cuantos nombres quieres almacenar? ");
        cantidad = sc.nextInt();
        sc.nextLine();

        while (cantidad <= 0) {
            System.out.print("Tiene que ser un numero mayor que 0. Introduce otro: ");
            cantidad = sc.nextInt();
            sc.nextLine();
        }

        // Crea el array dinamico de String con el tamaño indicado por el usuario
        String[] nombres = new String[cantidad];

        // Solicita cada nombre y lo guarda en su posicion del vector
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Introduce el nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
        }

        // Muestra la primera posicion (indice 0) y la ultima (length - 1)
        System.out.println();
        System.out.println("Primer nombre guardado: " + nombres[0]);
        System.out.println("Ultimo nombre guardado: " + nombres[nombres.length - 1]);

        // Recorre el array completo para mostrar todos los nombres almacenados
        System.out.println();
        System.out.println("--- LISTA COMPLETA DE NOMBRES ---");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i]);
        }

        sc.close();
    }
}
