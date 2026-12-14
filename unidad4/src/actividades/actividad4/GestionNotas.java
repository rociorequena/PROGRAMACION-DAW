package actividades.actividad4;

import java.util.Scanner;

public class GestionNotas {

    // Solicita por teclado las 10 notas validando que esten comprendidas entre 0 y 10
    public static void pedirNotas(int[] notas, Scanner sc) {
        int nota;
        for (int i = 0; i < notas.length; i++) {
            // Repite la lectura mientras la nota este fuera del rango permitido
            do {
                System.out.print("Introduce la nota del alumno " + (i + 1) + " (0 a 10): ");
                nota = sc.nextInt();
                sc.nextLine();
                if (nota < 0 || nota > 10) {
                    System.out.println("Error: la nota tiene que estar entre 0 y 10.");
                }
            } while (nota < 0 || nota > 10);

            notas[i] = nota;
        }
        System.out.println("Notas guardadas correctamente.");
    }

    // Recorre el array entero para mostrar todas las notas almacenadas
    public static void mostrarNotas(int[] notas) {
        System.out.println("--- NOTAS DE LA CLASE ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + notas[i]);
        }
    }

    // Suma todas las notas y divide entre el numero de alumnos para calcular la media
    public static void mostrarMedia(int[] notas) {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        double media = (double) suma / notas.length;
        System.out.println("La nota media de la clase es: " + media);
    }

    // Inicializa maximo y minimo en la primera vuelta y compara el resto de notas
    public static void mostrarMaxMin(int[] notas) {
        int maxima = 0;
        int minima = 0;

        for (int i = 0; i < notas.length; i++) {
            if (i == 0) {
                maxima = notas[i];
                minima = notas[i];
            } else {
                if (notas[i] > maxima) {
                    maxima = notas[i];
                }
                if (notas[i] < minima) {
                    minima = notas[i];
                }
            }
        }

        System.out.println("La nota mas alta es: " + maxima);
        System.out.println("La nota mas baja es: " + minima);
    }

    // Cuenta cuantos alumnos han aprobado (nota >= 5) y cuantos han suspendido
    public static void mostrarAprobadosSuspendidos(int[] notas) {
        int aprobados = 0;
        int suspendidos = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 5) {
                aprobados++;
            } else {
                suspendidos++;
            }
        }

        System.out.println("Alumnos aprobados: " + aprobados);
        System.out.println("Alumnos suspendidos: " + suspendidos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Vector estatico de 10 enteros para almacenar las calificaciones
        int[] calificaciones = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        // Controla si ya se han introducido notas antes de consultar o calcular la media
        boolean hayNotas = false;
        int opcion;

        // Bucle do-while que repite el menu hasta elegir la opcion de salir
        do {
            System.out.println();
            System.out.println("---------------------------------------------");
            System.out.println("          GESTION DE CALIFICACIONES          ");
            System.out.println("  1. Introducir notas de los 10 alumnos      ");
            System.out.println("  2. Mostrar todas las notas                 ");
            System.out.println("  3. Calcular la nota media                  ");
            System.out.println("  4. Mostrar nota mas alta y mas baja        ");
            System.out.println("  5. Contar aprobados y suspendidos          ");
            System.out.println("  6. Salir                                   ");
            System.out.println("---------------------------------------------");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    pedirNotas(calificaciones, sc);
                    hayNotas = true;
                    break;
                case 2:
                    if (!hayNotas) {
                        System.out.println("Error: todavia no hay notas introducidas.");
                    } else {
                        mostrarNotas(calificaciones);
                    }
                    break;
                case 3:
                    // Si todavia no hay notas muestra un mensaje de error
                    if (!hayNotas) {
                        System.out.println("Error: no se puede calcular la media porque no hay notas.");
                    } else {
                        mostrarMedia(calificaciones);
                    }
                    break;
                case 4:
                    if (!hayNotas) {
                        System.out.println("Error: todavia no hay notas introducidas.");
                    } else {
                        mostrarMaxMin(calificaciones);
                    }
                    break;
                case 5:
                    if (!hayNotas) {
                        System.out.println("Error: todavia no hay notas introducidas.");
                    } else {
                        mostrarAprobadosSuspendidos(calificaciones);
                    }
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida, elige un numero del 1 al 6.");
                    break;
            }
        } while (opcion != 6);

        // Cierra el Scanner al terminar
        sc.close();
    }
}
