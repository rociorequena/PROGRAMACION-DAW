package relacionEJ.actividad4;

import java.util.Scanner;

public class Bonoloto {

    // Comprueba si un numero ya esta presente en el vector hasta la posicion limite
    public static boolean estaEnVector(int[] vector, int limite, int numero) {
        boolean encontrado = false;
        for (int i = 0; i < limite && !encontrado; i++) {
            if (vector[i] == numero) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    // Compara los numeros del boleto del usuario con la combinacion ganadora y devuelve el total de aciertos
    public static int contarAciertos(int[] ganadora, int[] boletoUsuario) {
        int aciertos = 0;

        for (int i = 0; i < boletoUsuario.length; i++) {
            if (estaEnVector(ganadora, ganadora.length, boletoUsuario[i])) {
                aciertos++;
            }
        }

        return aciertos;
    }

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array con la combinacion ganadora de la bonoloto (6 numeros del 1 al 49)
        int[] combinacionGanadora = {7, 14, 23, 31, 42, 48};

        // Array para almacenar los 6 numeros introducidos por el usuario
        int[] boletoUsuario = new int[6];

        System.out.println("--- VALIDACION DE BONOLOTO ---");
        System.out.println("Introduce los 6 numeros de tu boleto (entre 1 y 49, sin repetir):");

        for (int i = 0; i < boletoUsuario.length; i++) {
            int numero;
            boolean valido;

            // Repite la lectura mientras el numero este fuera de rango o repetido
            do {
                valido = true;
                System.out.print("Numero " + (i + 1) + ": ");
                numero = sc.nextInt();
                sc.nextLine();

                if (numero < 1 || numero > 49) {
                    System.out.println("Error: el numero tiene que estar entre 1 y 49.");
                    valido = false;
                } else if (estaEnVector(boletoUsuario, i, numero)) {
                    System.out.println("Error: ese numero ya lo has introducido, pon otro distinto.");
                    valido = false;
                }
            } while (!valido);

            boletoUsuario[i] = numero;
        }

        // Muestra ambas combinaciones y el numero de aciertos
        System.out.println();
        System.out.print("Combinacion ganadora: ");
        mostrarVector(combinacionGanadora);

        System.out.print("Tu boleto:            ");
        mostrarVector(boletoUsuario);

        int aciertos = contarAciertos(combinacionGanadora, boletoUsuario);
        System.out.println();
        System.out.println("Has tenido " + aciertos + " acierto(s).");

        if (aciertos == 6) {
            System.out.println("Enhorabuena! Has acertado toda la bonoloto!");
        }

        sc.close();
    }
}
