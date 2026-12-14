package actividades.actividad8;

import java.util.Scanner;

public class NotasAlumnos {

    // Busca la posicion de un alumno por nombre en el vector y devuelve -1 si no existe
    public static int buscarAlumno(String[] alumnos, String nombreBuscado) {
        int posicion = -1;
        boolean encontrado = false;

        for (int i = 0; i < alumnos.length && !encontrado; i++) {
            if (alumnos[i].equalsIgnoreCase(nombreBuscado)) {
                posicion = i;
                encontrado = true;
            }
        }
        return posicion;
    }

    // Rellena un texto con espacios hasta el ancho indicado para cuadrar la tabla
    public static String rellenarEspacios(String texto, int ancho) {
        while (texto.length() < ancho) {
            texto = texto + " ";
        }
        return texto;
    }

    // Muestra la tabla con el nombre de cada alumno y sus 3 calificaciones
    public static void mostrarTabla(String[] alumnos, int[][] notas) {
        System.out.println();
        System.out.println("-------------------------------------------------");
        System.out.println("| " + rellenarEspacios("Alumno", 15)
                + " | " + rellenarEspacios("Nota 1", 7)
                + " | " + rellenarEspacios("Nota 2", 7)
                + " | " + rellenarEspacios("Nota 3", 7) + " |");
        System.out.println("-------------------------------------------------");

        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("| " + rellenarEspacios(alumnos[i], 15)
                    + " | " + rellenarEspacios("" + notas[i][0], 7)
                    + " | " + rellenarEspacios("" + notas[i][1], 7)
                    + " | " + rellenarEspacios("" + notas[i][2], 7) + " |");
        }
        System.out.println("-------------------------------------------------");
    }

    // Calcula y muestra la nota media de un alumno concreto buscado por nombre
    public static void mostrarMediaAlumno(String[] alumnos, int[][] notas, Scanner sc) {
        System.out.print("Introduce el nombre del alumno: ");
        String nombre = sc.nextLine();
        int pos = buscarAlumno(alumnos, nombre);

        if (pos == -1) {
            System.out.println("No se ha encontrado ningun alumno llamado " + nombre);
        } else {
            double suma = 0;
            for (int j = 0; j < notas[pos].length; j++) {
                suma = suma + notas[pos][j];
            }
            double media = suma / notas[pos].length;
            System.out.println("La nota media de " + alumnos[pos] + " es: " + media);
        }
    }

    // Cuenta cuantos alumnos tienen en Nota 2 una nota mayor o igual a la introducida
    public static void contarEnNota2(int[][] notas, Scanner sc) {
        System.out.print("Introduce la nota de referencia para Nota 2: ");
        int notaRef = sc.nextInt();
        sc.nextLine();

        int contador = 0;
        // La columna 1 corresponde a Nota 2 (0 es Nota 1, 1 es Nota 2, 2 es Nota 3)
        for (int i = 0; i < notas.length; i++) {
            if (notas[i][1] >= notaRef) {
                contador++;
            }
        }

        System.out.println("Numero de alumnos con Nota 2 mayor o igual que " + notaRef + ": " + contador);
    }

    // Busca un alumno y muestra su nota maxima y su nota minima
    public static void mostrarMaxMinAlumno(String[] alumnos, int[][] notas, Scanner sc) {
        System.out.print("Introduce el nombre del alumno: ");
        String nombre = sc.nextLine();
        int pos = buscarAlumno(alumnos, nombre);

        if (pos == -1) {
            System.out.println("No se ha encontrado ningun alumno llamado " + nombre);
        } else {
            int maxima = notas[pos][0];
            int minima = notas[pos][0];

            for (int j = 1; j < notas[pos].length; j++) {
                if (notas[pos][j] > maxima) {
                    maxima = notas[pos][j];
                }
                if (notas[pos][j] < minima) {
                    minima = notas[pos][j];
                }
            }

            System.out.println("Alumno: " + alumnos[pos]);
            System.out.println("Nota maxima: " + maxima);
            System.out.println("Nota minima: " + minima);
        }
    }

    // Crea el vector de estadisticas por calificacion segun la media de cada alumno
    public static void mostrarEstadisticas(int[][] notas) {
        // 0: Suspenso, 1: Aprobado, 2: Bien, 3: Notable, 4: Sobresaliente
        String[] calificaciones = {"Suspenso", "Aprobado", "Bien", "Notable", "Sobresaliente"};
        int[] estadistica = new int[5];

        for (int i = 0; i < notas.length; i++) {
            double media = (notas[i][0] + notas[i][1] + notas[i][2]) / 3.0;

            if (media < 5) {
                estadistica[0]++;
            } else if (media < 6) {
                estadistica[1]++;
            } else if (media < 7) {
                estadistica[2]++;
            } else if (media < 9) {
                estadistica[3]++;
            } else {
                estadistica[4]++;
            }
        }

        System.out.println();
        System.out.println("--- ESTADISTICA DE CALIFICACIONES (SEGUN MEDIA) ---");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println(calificaciones[i] + ": " + estadistica[i] + " alumno(s)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicita la cantidad X de alumnos comprobando que sea mayor que 0
        System.out.print("¿Cuantos alumnos quieres introducir? ");
        int numAlumnos = sc.nextInt();
        sc.nextLine();

        while (numAlumnos <= 0) {
            System.out.print("Introduce un numero mayor que 0: ");
            numAlumnos = sc.nextInt();
            sc.nextLine();
        }

        // Vector de nombres y matriz de 3 notas por cada alumno
        String[] alumnos = new String[numAlumnos];
        int[][] notas = new int[numAlumnos][3];

        // Lectura de los nombres de los alumnos
        System.out.println();
        System.out.println("--- INTRODUCIR NOMBRES ---");
        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = sc.nextLine();
        }

        // Lectura de las 3 notas de cada fila validando el rango entre 0 y 10
        System.out.println();
        System.out.println("--- INTRODUCIR NOTAS ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Notas de " + alumnos[i] + ":");
            for (int j = 0; j < notas[i].length; j++) {
                int nota;
                do {
                    System.out.print("  Nota " + (j + 1) + " (0 a 10): ");
                    nota = sc.nextInt();
                    sc.nextLine();
                    if (nota < 0 || nota > 10) {
                        System.out.println("  La nota debe estar entre 0 y 10.");
                    }
                } while (nota < 0 || nota > 10);
                notas[i][j] = nota;
            }
        }

        // Menu interactivo con las distintas opciones de consulta
        int opcion;
        do {
            System.out.println();
            System.out.println("----------------------------------------------------------");
            System.out.println("                   MENU DE CALIFICACIONES                 ");
            System.out.println("  1. Mostrar tabla con nombres y calificaciones           ");
            System.out.println("  2. Mostrar nota media de un alumno                      ");
            System.out.println("  3. Alumnos con Nota 2 mayor o igual a una dada          ");
            System.out.println("  4. Mostrar nota maxima y minima de un alumno            ");
            System.out.println("  5. Ver estadistica de calificaciones                    ");
            System.out.println("  6. Salir                                                ");
            System.out.println("----------------------------------------------------------");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarTabla(alumnos, notas);
                    break;
                case 2:
                    mostrarMediaAlumno(alumnos, notas, sc);
                    break;
                case 3:
                    contarEnNota2(notas, sc);
                    break;
                case 4:
                    mostrarMaxMinAlumno(alumnos, notas, sc);
                    break;
                case 5:
                    mostrarEstadisticas(notas);
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion incorrecta, elige del 1 al 6.");
                    break;
            }
        } while (opcion != 6);

        sc.close();
    }
}
