package actividades.actividad7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GestionPersonasCSV {

    // Imprime el vector completo de personas en formato tabla cuadrada
    public static void mostrarTablaPersonas(Persona[] listaPersonas) {
        System.out.println("----------------------------------------------------------------");
        System.out.println("| NOMBRE          | EDAD   | TELEFONO        | POBLACION       |");
        System.out.println("----------------------------------------------------------------");

        // Recorre el vector y muestra solo las posiciones ocupadas (distintas de null)
        for (int i = 0; i < listaPersonas.length; i++) {
            if (listaPersonas[i] != null) {
                listaPersonas[i].mostrarFilaTabla();
            }
        }
        System.out.println("----------------------------------------------------------------");
    }

    public static void main(String[] args) {
        // Vector dinamico de 10 objetos Persona
        Persona[] listaPersonas = new Persona[10];

        // Localiza el archivo personas.csv segun la carpeta desde la que se ejecute el proyecto
        File archivo = new File("./unidad4/src/actividades/actividad7/personas.csv");
        if (!archivo.exists()) {
            archivo = new File("./src/actividades/actividad7/personas.csv");
        }
        if (!archivo.exists()) {
            archivo = new File("./personas.csv");
        }

        try {
            // Abre el fichero con Scanner separando los campos por ';' o salto de linea
            Scanner lector = new Scanner(archivo);
            lector.useDelimiter(";|\\r?\\n");

            int i = 0;
            // Lee cada persona mientras queden datos en el fichero y haya hueco en el vector
            while (lector.hasNext() && i < listaPersonas.length) {
                // Crea un objeto Persona nuevo en cada iteracion para no sobreescribir los anteriores
                Persona p = new Persona();

                p.setNombre(lector.next());
                p.setEdad(Integer.parseInt(lector.next()));
                p.setTelefono(lector.next());
                p.setPoblacion(lector.next());

                // Asigna la persona creada a la posicion i del vector
                listaPersonas[i] = p;
                i++;
            }

            // Cierra el Scanner del fichero al terminar la lectura
            lector.close();

            // Muestra las personas almacenadas en formato tabla
            System.out.println("Contenido del fichero personas.csv:");
            mostrarTablaPersonas(listaPersonas);

        } catch (FileNotFoundException e) {
            System.out.println("No se encuentra el fichero personas.csv.");
        } catch (Exception e) {
            System.out.println("Error al procesar el fichero CSV: " + e.getMessage());
        }
    }
}
