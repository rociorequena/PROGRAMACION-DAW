package relacionEJ.actividad7;

import java.util.Scanner;

public class Oposiciones {

    // Comprueba si un numero ya esta dentro de un array hasta la posicion limite
    public static boolean estaEnVector(int[] vector, int limite, int numero) {
        boolean encontrado = false;
        for (int i = 0; i < limite && !encontrado; i++) {
            if (vector[i] == numero) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    // Genera un vector de 5 bolas aleatorias entre 1 y 65 sin que se repita ningun numero
    public static int[] generarBolas() {
        int[] bolas = new int[5];

        for (int i = 0; i < bolas.length; i++) {
            int numero;
            // Repite la generacion mientras el numero ya haya salido antes
            do {
                numero = (int) (Math.random() * 65) + 1;
            } while (estaEnVector(bolas, i, numero));

            bolas[i] = numero;
        }

        return bolas;
    }

    // Ordena un vector de menor a mayor mediante el metodo de la burbuja
    public static void ordenarAscendente(int[] vector) {
        for (int i = 0; i < vector.length - 1; i++) {
            for (int j = 0; j < vector.length - i - 1; j++) {
                if (vector[j] > vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    // Valida las bolas generadas frente a los temas del opositor y devuelve los coincidentes ordenados
    public static int[] validarTemas(int[] bolas, int[] temasOpositor) {
        int contador = 0;

        // Primero cuenta cuantos temas coinciden para crear el vector del tamaño exacto
        for (int i = 0; i < bolas.length; i++) {
            if (estaEnVector(temasOpositor, temasOpositor.length, bolas[i])) {
                contador++;
            }
        }

        int[] coincidentes = new int[contador];
        int j = 0;

        // Copia los temas coincidentes en el nuevo vector
        for (int i = 0; i < bolas.length; i++) {
            if (estaEnVector(temasOpositor, temasOpositor.length, bolas[i])) {
                coincidentes[j] = bolas[i];
                j++;
            }
        }

        // Ordena los temas coincidentes de menor a mayor antes de devolver el vector
        ordenarAscendente(coincidentes);
        return coincidentes;
    }

    // Imprime un vector de enteros entre llaves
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
        Scanner sc = new Scanner(System.in);

        // Vector fijo con los temas estudiados por el opositor
        int[] temasOpositor = {4, 11, 23, 34, 35, 36, 39, 50, 60, 65};
        int[] bolasSacadas = null;
        int opcion;

        // Menu con las opciones del sorteo y salida
        do {
            System.out.println();
            System.out.println("-------------------------------------------------");
            System.out.println("          SORTEO OPOSICIONES INFORMATICA         ");
            System.out.println("  1. Generar 5 bolas aleatorias sin repetir      ");
            System.out.println("  2. Validar bolas con temas del opositor        ");
            System.out.println("  3. Salir                                       ");
            System.out.println("-------------------------------------------------");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    bolasSacadas = generarBolas();
                    System.out.print("Bolas generadas: ");
                    mostrarVector(bolasSacadas);
                    break;
                case 2:
                    // Comprueba si ya se han generado las bolas antes de validar
                    if (bolasSacadas == null) {
                        System.out.println("Primero tienes que generar las bolas con la opcion 1.");
                    } else {
                        System.out.print("Temas del opositor: ");
                        mostrarVector(temasOpositor);
                        System.out.print("Bolas del sorteo:   ");
                        mostrarVector(bolasSacadas);

                        int[] aciertos = validarTemas(bolasSacadas, temasOpositor);

                        // Muestra los temas coincidentes ordenados o el mensaje de que no hubo suerte
                        if (aciertos.length > 0) {
                            System.out.print("Temas coincidentes: ");
                            for (int i = 0; i < aciertos.length; i++) {
                                System.out.print(aciertos[i]);
                                if (i < aciertos.length - 1) {
                                    System.out.print(", ");
                                }
                            }
                            System.out.println(". Enhorabuena");
                        } else {
                            System.out.println("No ha coincidido ningun tema. Lo siento.");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion incorrecta, elige del 1 al 3.");
                    break;
            }
        } while (opcion != 3);

        sc.close();
    }
}
