package relacionEJ.actividad6;

import java.util.Scanner;

public class Palindromo {

    // Elimina todos los espacios de una frase usando replace de la clase String
    public static String quitarEspacios(String frase) {
        return frase.replace(" ", "");
    }

    // Limpia la frase (minusculas, sin espacios ni tildes) y comprueba si se lee igual al reves
    public static boolean esPalindroma(String frase) {
        // Convierte a minusculas y quita los espacios
        String limpia = quitarEspacios(frase.toLowerCase());

        // Sustituye vocales con tilde por vocales normales por si se introducen tildes
        limpia = limpia.replace("á", "a");
        limpia = limpia.replace("é", "e");
        limpia = limpia.replace("í", "i");
        limpia = limpia.replace("ó", "o");
        limpia = limpia.replace("ú", "u");

        // Construye la cadena invertida recorriendo desde el final al principio con charAt
        String invertida = "";
        for (int i = limpia.length() - 1; i >= 0; i--) {
            invertida = invertida + limpia.charAt(i);
        }

        // Compara ambas cadenas con compareTo (devuelve 0 si son iguales)
        if (limpia.compareTo(invertida) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pruebas con frases palindromas y una no palindroma
        String frase1 = "Dabale arroz a la zorra el abad";
        String frase2 = "Acaso hubo buhos aca";
        String frase3 = "Esto no es palindromo";

        System.out.println("\"" + frase1 + "\" -> ¿Es palindroma? " + esPalindroma(frase1));
        System.out.println("\"" + frase2 + "\" -> ¿Es palindroma? " + esPalindroma(frase2));
        System.out.println("\"" + frase3 + "\" -> ¿Es palindroma? " + esPalindroma(frase3));

        // Permite al usuario introducir su propia frase por teclado
        System.out.println();
        System.out.print("Introduce una frase (sin tildes) para comprobar si es palindroma: ");
        String fraseUsuario = sc.nextLine();

        if (esPalindroma(fraseUsuario)) {
            System.out.println("La frase ES palindroma.");
        } else {
            System.out.println("La frase NO es palindroma.");
        }

        sc.close();
    }
}
