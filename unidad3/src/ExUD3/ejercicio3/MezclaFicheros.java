package ExUD3.ejercicio3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class MezclaFicheros {

    // creamos el metodo estatico que se encarga de leer los dos ficheros y mezclarlos linea a linea
    public static void mezclaFicheros(String fichero1, String fichero2) {
        // creamos los objetos File para comprobar las rutas de los dos ficheros
        File f1 = new File(fichero1);
        File f2 = new File(fichero2);

        // hacemos un if para comprobar antes de nada que el primer archivo existe y es un fichero
        if (!f1.exists() || !f1.isFile()) {
            System.out.println("Error: el primer fichero no existe o no es un fichero.");
            return;
        }
        // hacemos otro if para comprobar que el segundo archivo tambien existe y es un fichero
        if (!f2.exists() || !f2.isFile()) {
            System.out.println("Error: el segundo fichero no existe o no es un fichero.");
            return;
        }

        // aqui se encarga de pedir por teclado el nombre que queremos para el fichero de salida
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce el nombre del fichero de salida: ");
        String nombreSalida = teclado.nextLine();

        // aqui creamos el archivo de salida en la misma carpeta donde esta fichero1 usando getParent
        File archivoSalida;
        // hacemos un if por si fichero1 tiene carpeta padre, guardamos ahi el resultado
        if (f1.getParent() != null) {
            archivoSalida = new File(f1.getParent(), nombreSalida);
        } else {
            archivoSalida = new File(nombreSalida);
        }

        // metemos la lectura y escritura en un try-catch por si ocurre algun error con los ficheros
        try {
            // abrimos un Scanner para leer cada fichero y un PrintWriter para escribir el nuevo
            Scanner lector1 = new Scanner(f1);
            Scanner lector2 = new Scanner(f2);
            PrintWriter escritor = new PrintWriter(archivoSalida);

            // hacemos un bucle while para ir leyendo linea a linea hasta que los dos ficheros se acaben
            while (lector1.hasNextLine() || lector2.hasNextLine()) {
                // hacemos un if por si al fichero 1 le quedan lineas, leemos una y la escribimos
                if (lector1.hasNextLine()) {
                    String linea1 = lector1.nextLine();
                    escritor.println(linea1);
                }
                // hacemos un if por si al fichero 2 le quedan lineas, leemos una y la escribimos debajo
                if (lector2.hasNextLine()) {
                    String linea2 = lector2.nextLine();
                    escritor.println(linea2);
                }
            }

            // cerramos los dos scanner y el escritor al terminar
            lector1.close();
            lector2.close();
            escritor.close();

            System.out.println("Fichero creado correctamente en: " + archivoSalida.getPath());
        } catch (FileNotFoundException e) {
            System.out.println("No se ha encontrado el fichero: " + e.getMessage());
        }

        teclado.close();
    }

    public static void main(String[] args) {
        // aqui ponemos las rutas de los dos ficheros de entrada
        String ruta1 = "./unidad3/src/ExUD3/ejercicio3/fichero1.txt";
        String ruta2 = "./unidad3/src/ExUD3/ejercicio3/fichero2.txt";

        // hacemos estos if para comprobar desde que carpeta se ejecuta y encontrar siempre los ficheros
        if (!new File(ruta1).exists()) {
            ruta1 = "./src/ExUD3/ejercicio3/fichero1.txt";
            ruta2 = "./src/ExUD3/ejercicio3/fichero2.txt";
        }
        if (!new File(ruta1).exists()) {
            ruta1 = "./ExUD3/ejercicio3/fichero1.txt";
            ruta2 = "./ExUD3/ejercicio3/fichero2.txt";
        }
        if (!new File(ruta1).exists()) {
            ruta1 = "./ejercicio3/fichero1.txt";
            ruta2 = "./ejercicio3/fichero2.txt";
        }
        if (!new File(ruta1).exists()) {
            ruta1 = "./fichero1.txt";
            ruta2 = "./fichero2.txt";
        }

        // llamamos al metodo estatico pasandole las dos rutas
        mezclaFicheros(ruta1, ruta2);
    }
}
