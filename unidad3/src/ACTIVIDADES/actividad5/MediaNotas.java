package ACTIVIDADES.actividad5;

import java.io.File;
import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        // aqui hacemos esto porque declaramos todas las variables arriba como hacemos siempre en clase
        File archivo;
        Scanner leer;
        Scanner sc;
        String linea;
        int grupo = 1;
        int suma;
        double contador;
        int nota;
        double media;

        // aqui hacemos esto porque necesitamos leer el fichero de notas con try-catch para controlar errores
        try {
            // esto sirve para localizar el archivo notas.txt
            archivo = new File("./notas.txt");
            if (!archivo.exists()) {
                archivo = new File("src/ACTIVIDADES/actividad5/notas.txt");
            }
            if (!archivo.exists()) {
                archivo = new File("unidad3/src/ACTIVIDADES/actividad5/notas.txt");
            }

            // esto sirve para abrir el Scanner sobre el archivo y leerlo linea a linea
            leer = new Scanner(archivo);

            // aqui hacemos esto porque recorremos el fichero mientras sigan quedando lineas
            while (leer.hasNextLine()) {
                linea = leer.nextLine();
                System.out.println("Notas leidas del Grupo " + grupo + ": " + linea);

                // esto sirve para procesar los numeros de cada fila por separado con otro Scanner
                sc = new Scanner(linea);

                // aqui hacemos esto porque las notas pueden venir separadas por comas o espacios
                sc.useDelimiter("[,;\\s]+");

                suma = 0;
                contador = 0;

                // esto sirve para sumar todas las notas de esa fila y contar cuantas hay
                while (sc.hasNextInt()) {
                    nota = sc.nextInt();
                    suma += nota;
                    contador++;
                }

                // aqui hacemos esto para calcular la media solo si habia notas en la fila
                if (contador > 0) {
                    media = suma / contador;
                    System.out.printf("-> Media del Grupo %d: %.2f (Total notas: %d, Suma: %d)%n%n",
                            grupo, media, (int) contador, suma);
                } else {
                    System.out.println("-> Grupo " + grupo + ": Fila vacia sin notas.");
                }

                sc.close();
                grupo++;
            }

            // aqui hacemos esto porque siempre cerramos los flujos al terminar
            leer.close();

        } catch (Exception e) {
            System.out.println("Error al procesar el fichero de notas: " + e.getMessage());
        }
    }
}
