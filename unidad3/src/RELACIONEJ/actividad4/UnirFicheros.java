package RELACIONEJ.actividad4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class UnirFicheros {

    // esto sirve para unir los dos archivos de texto en uno solo como pide el enunciado
    public static void unirDosFicheros(String ruta1, String ruta2, String rutaDestino) {
        try {
            // aqui hacemos esto porque necesitamos objetos File para manejar las rutas y comprobar que existen
            File f1 = new File(ruta1);
            File f2 = new File(ruta2);
            File dirDest = new File(rutaDestino);

            // aqui hacemos esto porque si alguno no existe no podemos continuar
            if (!f1.exists()) {
                System.out.println("Error: El fichero 1 no existe en " + ruta1);
                return;
            }
            if (!f2.exists()) {
                System.out.println("Error: El fichero 2 no existe en " + ruta2);
                return;
            }

            // esto sirve para crear la carpeta de destino si no estuviera creada todavia
            if (!dirDest.exists()) {
                dirDest.mkdirs();
            }

            // aqui hacemos esto porque el profesor en la actividad 7 nos dijo que para quitar la extension
            // usamos substring(0, lastIndexOf('.'))
            String nombre1 = f1.getName();
            if (nombre1.contains(".")) {
                nombre1 = nombre1.substring(0, nombre1.lastIndexOf('.'));
            }

            String nombre2 = f2.getName();
            if (nombre2.contains(".")) {
                nombre2 = nombre2.substring(0, nombre2.lastIndexOf('.'));
            }

            // esto sirve para formar el nombre final uniendo ambos con guion bajo: A_B.txt
            String nombreFinal = nombre1 + "_" + nombre2 + ".txt";
            File fDestino = new File(dirDest, nombreFinal);

            // aqui hacemos esto porque usamos Scanner para leer linea a linea y PrintWriter para escribir
            Scanner lector1 = new Scanner(f1);
            Scanner lector2 = new Scanner(f2);
            PrintWriter escritor = new PrintWriter(fDestino);

            // esto sirve para copiar todo el contenido del primer archivo
            while (lector1.hasNextLine()) {
                escritor.println(lector1.nextLine());
            }

            // esto sirve para copiar todo el contenido del segundo archivo a continuacion
            while (lector2.hasNextLine()) {
                escritor.println(lector2.nextLine());
            }

            // aqui hacemos esto porque siempre hay que cerrar los ficheros tras usarlos como dice Domingo
            lector1.close();
            lector2.close();
            escritor.close();

            System.out.println("Fichero creado con exito en: " + fDestino.getAbsolutePath());

        } catch (FileNotFoundException e) {
            System.out.println("Error al procesar los ficheros: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // aqui hacemos esto porque pedimos los datos por teclado al usuario con Scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("=== UNIR DOS FICHEROS DE TEXTO ===");

        System.out.print("Introduce la ruta del primer fichero: ");
        String ruta1 = sc.nextLine();

        System.out.print("Introduce la ruta del segundo fichero: ");
        String ruta2 = sc.nextLine();

        System.out.print("Introduce el directorio de destino: ");
        String dirDestino = sc.nextLine();

        // esto sirve para llamar a la funcion pasandole las rutas leidas por teclado
        unirDosFicheros(ruta1, ruta2, dirDestino);

        sc.close();
    }
}
