package ACTIVIDADES.actividad7;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Scanner;

public class ActividadesLecturaEscritura {

    // aqui hacemos esto porque creamos el procedimiento para buscar una palabra dentro del archivo
    // esto sirve para contar cuantas veces aparece la palabra introducida por el usuario
    public static void ActividadesLecturaEscritura() {
        try {
            // aqui hacemos esto porque indicamos la ruta del fichero texto.txt
            // esto sirve para localizar el archivo en la carpeta del ejercicio
            File fichero = new File("unidad3/src/ACTIVIDADES/actividad7/texto.txt");

            // aqui hacemos esto porque comprobamos si el fichero existe y es un archivo
            // esto sirve para evitar errores si no se encuentra el archivo
            if (!fichero.exists() && !fichero.isFile()) {
                System.out.println("El fichero no existe O no es un fichero");
            } else {

                // aqui hacemos esto porque creamos un scanner de teclado
                // esto sirve para pedirle por consola la palabra que quiere buscar al usuario
                Scanner teclado = new Scanner(System.in);
                System.out.print("Introduce la palabra que quieres buscar: ");
                String palabraBuscada = teclado.next();

                // aqui hacemos esto porque inicializamos la variable contador a cero
                // esto sirve para ir sumando cada vez que encontremos la palabra buscada
                int contador = 0;

                // aqui hacemos esto porque creamos el Scanner pasandole el fichero directamente
                // esto sirve para poder leer el archivo linea por linea
                Scanner sc = new Scanner(fichero);

                // aqui hacemos esto porque usamos un bucle while con hasNextLine
                // esto sirve para recorrer el fichero mientras sigan quedando lineas por leer
                while (sc.hasNextLine()) {
                    String linea = sc.nextLine();
                    System.out.println(linea);

                    // aqui hacemos esto porque creamos otro Scanner sobre la linea
                    // esto sirve para poder separar y leer las palabras que hay dentro
                    Scanner scLinea = new Scanner(linea);

                    // aqui hacemos esto porque definimos las excepciones del delimitador con regex
                    // esto sirve para separar por comas, espacios o por la letra 'y'
                    scLinea.useDelimiter("(?i)[,\\s]+|y");

                    // aqui hacemos esto porque recorremos las palabras con hasNext
                    // esto sirve para extraer todas las palabras de la linea una a una
                    while (scLinea.hasNext()) {
                        String palabra = scLinea.next();

                        // aqui hacemos esto porque comparamos con equalsIgnoreCase
                        // esto sirve para que no distinga entre mayusculas y minusculas y cuente igual 'Hola' que 'hola'
                        if (palabra.equalsIgnoreCase(palabraBuscada)) {
                            contador++;
                        }
                    }

                    // aqui hacemos esto porque cerramos el scanner de la linea
                    // esto sirve para liberar recursos una vez procesada la linea
                    scLinea.close();
                }

                // aqui hacemos esto porque cerramos el scanner del fichero
                // esto sirve para cerrar el archivo al terminar de leer todo
                sc.close();

                System.out.println("La palabra '" + palabraBuscada +
                        "' aparece " + contador + " veces.");

            }
        } catch (Exception e) {
            // aqui hacemos esto porque capturamos cualquier excepcion que ocurra
            // esto sirve para avisar si ha habido un error al leer el fichero
            System.out.println("Error al leer el fichero.");
        }
    }

    // aqui hacemos esto porque creamos la funcion copiarArchivo pasandole la ruta original
    // esto sirve para copiar un archivo anadiendo al nombre la palabra copia y la fecha de hoy
    public static void copiarArchivo(String ruta) {
        try {
            // aqui hacemos esto porque creamos el objeto File con la ruta dada
            // esto sirve para comprobar si el archivo existe antes de intentar copiarlo
            File fichero = new File(ruta);

            if (!fichero.exists() && !fichero.isFile()) {
                System.out.println("El fichero no existe");
                return;
            }

            // aqui hacemos esto porque obtenemos el nombre del fichero con getName
            // esto sirve para sacar el nombre del archivo sin toda la ruta
            String nombre = fichero.getName();

            // aqui hacemos esto porque buscamos la posicion del punto con lastIndexOf
            // esto sirve para separar el nombre del archivo de su extension
            int posicionPunto = nombre.lastIndexOf('.');

            String nombreSinExtension;
            String extension;

            // aqui hacemos esto porque comprobamos si el nombre tiene extension
            // esto sirve para separar el nombre base de la extension '.txt'
            if (posicionPunto > 0) {
                nombreSinExtension = nombre.substring(0, posicionPunto);
                extension = nombre.substring(posicionPunto);
            } else {
                nombreSinExtension = nombre;
                extension = "";
            }

            // aqui hacemos esto porque obtenemos la fecha actual con LocalDate.now
            // esto sirve para sacar el anio, mes y dia de hoy
            LocalDate fecha = LocalDate.now();

            // aqui hacemos esto porque concatenamos el nombre con la palabra copia y la fecha
            // esto sirve para montar el nuevo nombre del archivo de copia
            String nuevoNombre = nombreSinExtension + "_copia_" +
                    fecha.getYear() + "_" +
                    fecha.getMonthValue() + "_" +
                    fecha.getDayOfMonth() + ".txt";

            // aqui hacemos esto porque usamos fichero.getParent()
            // esto sirve para que la copia se guarde en la misma carpeta que el original
            File copia = new File(fichero.getParent(), nuevoNombre);

            // aqui hacemos esto porque usamos Scanner para leer y PrintWriter para escribir
            // esto sirve para leer del fichero original y escribir en el nuevo archivo
            Scanner lector = new Scanner(fichero);
            PrintWriter escritor = new PrintWriter(copia);

            // aqui hacemos esto porque usamos un bucle while con hasNextLine
            // esto sirve para ir leyendo linea a linea y escribiendola tal cual en la copia
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                escritor.println(linea);
            }

            // aqui hacemos esto porque cerramos el lector y el escritor
            // esto sirve para que se guarden bien todos los cambios en el archivo
            lector.close();
            escritor.close();

            System.out.println("Copia creada: " + copia.getName());

        } catch (FileNotFoundException e) {
            // aqui hacemos esto porque capturamos la excepcion FileNotFoundException
            // esto sirve para avisar si ha habido un error al intentar copiar el fichero
            System.out.println("Error al copiar el fichero.");
        }
    }

    public static void main(String[] args) {
        // aqui hacemos esto porque llamamos al metodo para buscar palabras
        // esto sirve para probar la busqueda de palabras en el fichero texto.txt
        ActividadesLecturaEscritura();

        // aqui hacemos esto porque dejamos comentado el ejemplo de la copia
        // esto sirve para probar la funcion de copiar si le pasamos una ruta
        // String ruta = "unidad3/src/ACTIVIDADES/actividad7/texto.txt";
        // copiarArchivo(ruta);
    }
}
