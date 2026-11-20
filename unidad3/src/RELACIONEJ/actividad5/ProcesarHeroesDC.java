package RELACIONEJ.actividad5;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ProcesarHeroesDC {

    // esto sirve para procesar el fichero JSON recibiendo la ruta y la letra por parametro
    public static void procesarHeroes(String rutaFichero, String letra) {
        JSONParser parser = new JSONParser();

        try {
            // aqui hacemos esto porque si la ruta no existe donde se ejecuta, buscamos las rutas habituales
            File archivo = new File(rutaFichero);
            if (!archivo.exists()) {
                if (new File("./unidad3/heroes.json").exists()) {
                    archivo = new File("./unidad3/heroes.json");
                } else if (new File("./heroes.json").exists()) {
                    archivo = new File("./heroes.json");
                }
            }

            // esto sirve para parsear el fichero JSON con FileReader igual que en la diapositiva 40
            Object obj = parser.parse(new FileReader(archivo));
            JSONArray heroes = (JSONArray) obj;

            // esto sirve para imprimir la cabecera alineada en formato tabla con printf
            System.out.println("=== HEROES DE DC COMICS QUE EMPIEZAN POR '" + letra + "' ===");
            System.out.printf("%-25s %-30s %-20s%n", "SUPERHEROE", "ALTER EGO", "PRIMERA APARICION");
            System.out.println("--------------------------------------------------------------------------------");

            // aqui hacemos esto porque recorremos el array JSON elemento por elemento
            for (Object elemento : heroes) {
                JSONObject heroe = (JSONObject) elemento;

                // esto sirve para extraer los campos del objeto JSON
                String superhero = (String) heroe.get("superhero");
                String publisher = (String) heroe.get("publisher");
                String alterEgo = (String) heroe.get("alter_ego");
                String firstAppearance = (String) heroe.get("first_appearance");

                // aqui hacemos esto porque el enunciado pide solo los de DC Comics cuyo nombre empiece por la letra
                if (publisher != null && publisher.equals("DC Comics") && superhero != null && superhero.startsWith(letra)) {
                    System.out.printf("%-25s %-30s %-20s%n", superhero, alterEgo, firstAppearance);
                }
            }
            System.out.println("--------------------------------------------------------------------------------");

        } catch (IOException e) {
            System.out.println("Error de lectura del fichero JSON: " + e.getMessage());
        } catch (org.json.simple.parser.ParseException e) {
            System.out.println("Error al parsear el contenido JSON");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // aqui hacemos esto porque llamamos al procedimiento pasandole la ruta y la letra 'G'
        String ruta = "./unidad3/src/RELACIONEJ/actividad5/heroes.json";
        String letra = "G";

        procesarHeroes(ruta, letra);
    }
}
