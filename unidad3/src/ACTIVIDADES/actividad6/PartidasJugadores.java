package ACTIVIDADES.actividad6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PartidasJugadores {

    // aqui hacemos esto porque creamos el metodo leerDatos que recibe la ruta
    // esto sirve para leer el archivo de partidas y calcular cuantas ha ganado cada jugador
    public static void leerDatos(String ruta) {

        // aqui hacemos esto porque declaramos todas las variables arriba como nos pide el profesor
        // esto sirve para tener organizadas las variables antes de empezar la logica
        File archivo;
        Scanner sc;
        Scanner scLinea;
        String linea;
        String jugador;
        int partidas;
        int partidasJugador1 = 0;
        int partidasJugador2 = 0;
        int partidasJugador3 = 0;

        // aqui hacemos esto porque abrimos el bloque try-catch
        // esto sirve para capturar la excepcion si el fichero no existe o si da algun error
        try {
            // aqui hacemos esto porque creamos el objeto File con la ruta pasada
            // esto sirve para localizar el fichero en el disco
            archivo = new File(ruta);

            // aqui hacemos esto porque comprobamos si el archivo esta en la carpeta del ejercicio
            // esto sirve para encontrar el fichero aunque se ejecute desde otra carpeta
            if (!archivo.exists()) {
                archivo = new File("src/ACTIVIDADES/actividad6/" + ruta);
            }
            if (!archivo.exists()) {
                archivo = new File("unidad3/src/ACTIVIDADES/actividad6/" + ruta);
            }

            // aqui hacemos esto porque creamos el Scanner pasandole el archivo
            // esto sirve para leer el fichero linea por linea
            sc = new Scanner(archivo);

            // aqui hacemos esto porque usamos un bucle while con hasNextLine
            // esto sirve para recorrer el fichero mientras sigan quedando lineas por leer
            while (sc.hasNextLine()) {
                linea = sc.nextLine();
                System.out.println("Línea leída: " + linea);

                // aqui hacemos esto porque creamos otro Scanner sobre la linea
                // esto sirve para descomponer la linea en partes y leer cada dato
                scLinea = new Scanner(linea);

                // aqui hacemos esto porque definimos el delimitador con signos igual, comas y espacios
                // esto sirve para separar los nombres de los jugadores y sus puntuaciones
                scLinea.useDelimiter("[=,\\s]+");

                // aqui hacemos esto porque recorremos la linea con hasNext
                // esto sirve para leer todos los pares de jugador y partidas que vengan en la fila
                while (scLinea.hasNext()) {
                    jugador = scLinea.next();
                    partidas = scLinea.nextInt();

                    // aqui hacemos esto porque comparamos el nombre con equalsIgnoreCase
                    // esto sirve para asignar las partidas al jugador correcto sin importar mayusculas o minusculas
                    if (jugador.equalsIgnoreCase("jugador1")) {
                        partidasJugador1 = partidas;
                    } else if (jugador.equalsIgnoreCase("jugador2")) {
                        partidasJugador2 = partidas;
                    } else if (jugador.equalsIgnoreCase("jugador3")) {
                        partidasJugador3 = partidas;
                    }
                }

                // aqui hacemos esto porque cerramos el Scanner de la linea
                // esto sirve para liberar recursos al terminar de procesar la fila
                scLinea.close();
            }

            // aqui hacemos esto porque imprimimos los resultados con guiones
            // esto sirve para mostrar el resultado final con el formato que pide el ejercicio
            System.out.println("Resultado final (jugador1-jugador2-jugador3):");
            System.out.println(partidasJugador1 + "-" + partidasJugador2 + "-" + partidasJugador3);

            // aqui hacemos esto porque cerramos el Scanner del fichero
            // esto sirve para cerrar el archivo al terminar de leer todo
            sc.close();

        } catch (FileNotFoundException e) {
            // aqui hacemos esto porque capturamos el fallo si no se encuentra el fichero
            // esto sirve para avisar al usuario de que no existe la ruta
            System.out.println("No se encuentra el fichero.");
        } catch (Exception e) {
            // aqui hacemos esto porque capturamos cualquier otro error inesperado
            // esto sirve para que el programa no se rompa y muestre el mensaje de error
            System.out.println("Error al procesar los datos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // aqui hacemos esto porque declaramos la variable de la ruta arriba
        // le pasamos el nombre del fichero a la funcion.
        String rutaArchivo;

        rutaArchivo = "partidas.txt";

        System.out.println("=== PROCESANDO FICHERO DE PARTIDAS (DIAPOSITIVA 28) ===");
        // aqui hacemos esto porque llamamos al metodo leerDatos pasandole la ruta
        // esto sirve para ejecutar la lectura y ver el resultado por pantalla
        leerDatos(rutaArchivo);
    }
}
