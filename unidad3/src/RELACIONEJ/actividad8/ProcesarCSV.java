package RELACIONEJ.actividad8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProcesarCSV {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main leemos el CSV y mostramos las personas una a una
        // esto sirve para avisar por consola de que empieza la lectura
        System.out.println("Inicio, aqui empieza el archivo:");

        // aqui hacemos esto porque indicamos la ruta del fichero personas.csv
        // esto sirve para localizar el archivo en el proyecto
        File archivo = new File("./unidad3/src/RELACIONEJ/actividad8/personas.csv");
        if (!archivo.exists()) {
            archivo = new File("./personas.csv");
        }
        if (!archivo.exists()) {
            archivo = new File("src/RELACIONEJ/actividad8/personas.csv");
        }

        try {
            // aqui hacemos esto porque abrimos el fichero con Scanner
            // esto sirve para leer el archivo linea por linea
            Scanner lector = new Scanner(archivo);

            // aqui hacemos esto porque el enunciado pide crear una sola persona vacia en el main
            // esto sirve para ir reutilizando este mismo objeto en cada vuelta sin almacenar nada en listas
            Persona persona = new Persona();

            // aqui hacemos esto porque recorremos el fichero mientras queden lineas
            // esto sirve para leer una linea, mostrarla y pasar a la siguiente sin guardar nada en memoria
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();

                // aqui hacemos esto porque usamos un segundo Scanner sobre la linea con delimitador ';'
                // esto sirve para separar los 4 datos de la persona como vimos en la diapositiva 27
                Scanner scLinea = new Scanner(linea);
                scLinea.useDelimiter(";");

                // leemos los cuatro datos de la fila
                String nombre = scLinea.next();
                int edad = scLinea.nextInt();
                String telefono = scLinea.next();
                String poblacion = scLinea.next();

                // aqui hacemos esto porque le pasamos los datos a la persona usando los metodos set
                // esto sirve para actualizar los atributos del objeto con los valores leidos
                persona.setNombre(nombre);
                persona.setEdad(edad);
                persona.setTelefono(telefono);
                persona.setPoblacion(poblacion);

                // aqui hacemos esto porque imprimimos la persona directamente por pantalla
                // esto sirve para mostrar los datos de la fila actual antes de pasar a la siguiente linea
                persona.imprimePersona();

                // cerramos el scanner de la linea
                scLinea.close();
            }

            // cerramos el scanner del fichero al terminar
            lector.close();
            System.out.println("Fin: aquí ha terminado el archivo");

        } catch (FileNotFoundException e) {
            // aqui hacemos esto porque capturamos si el fichero no existe
            // esto sirve para avisar de que no se encuentra la ruta
            System.out.println("No se encuentra el fichero CSV.");
        } catch (Exception e) {
            // esto sirve para capturar cualquier otro fallo
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
}
