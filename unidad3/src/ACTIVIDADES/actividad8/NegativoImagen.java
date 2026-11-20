package ACTIVIDADES.actividad8;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class NegativoImagen {
    public static void main(String[] args) {
        // aqui hacemos esto porque definimos las rutas de la imagen original y de salida
        // esto sirve para saber que imagen leer y donde guardar el negativo
        String rutaEntrada = "unidad3/src/moto1.jpeg";
        String rutaSalida = "unidad3/src/ACTIVIDADES/actividad8/moto1_negativo.png";

        try {
            // aqui hacemos esto porque creamos el objeto File con la ruta de la imagen
            // esto sirve para localizar el fichero en las carpetas del proyecto
            File fichero = new File(rutaEntrada);
            if (!fichero.exists()) {
                fichero = new File("./moto1.jpeg");
            }

            // aqui hacemos esto porque usamos ImageIO.read para cargar la imagen en memoria
            // esto sirve para poder manipular sus pixeles desde Java
            BufferedImage imagenColor = ImageIO.read(fichero);
            if (imagenColor == null) {
                System.out.println("No se pudo leer la imagen. Verifica la ruta y el archivo.");
                return;
            }

            // aqui hacemos esto porque creamos un nuevo BufferedImage con las mismas dimensiones
            // esto sirve para tener un lienzo nuevo donde meteremos los pixeles en negativo
            BufferedImage imagenNegativo = new BufferedImage(
                imagenColor.getWidth(),
                imagenColor.getHeight(),
                BufferedImage.TYPE_3BYTE_BGR
            );

            // aqui hacemos esto porque recorremos la imagen con dos bucles for anidados
            // esto sirve para ir procesando cada pixel por filas y columnas (x, y)
            for (int y = 0; y < imagenColor.getHeight(); y++) {
                for (int x = 0; x < imagenColor.getWidth(); x++) {
                    // aqui hacemos esto porque obtenemos el color del pixel actual con getRGB
                    // esto sirve para sacar los componentes rojo, verde y azul del pixel
                    Color color = new Color(imagenColor.getRGB(x, y));

                    // aqui hacemos esto porque restamos a 255 cada componente RGB
                    // esto sirve para calcular el valor negativo de cada canal de color
                    int rojo = 255 - color.getRed();
                    int verde = 255 - color.getGreen();
                    int azul = 255 - color.getBlue();

                    // aqui hacemos esto porque creamos un nuevo Color con los valores invertidos
                    // esto sirve para obtener el valor RGB resultante
                    int nuevoColor = new Color(rojo, verde, azul).getRGB();

                    // aqui hacemos esto porque asignamos el color invertido con setRGB
                    // esto sirve para pintar el pixel negativo en la nueva imagen
                    imagenNegativo.setRGB(x, y, nuevoColor);
                }
            }

            // aqui hacemos esto porque llamamos a ImageIO.write especificando el formato PNG
            // esto sirve para guardar la imagen resultante del negativo en el archivo de salida
            boolean resultado = ImageIO.write(imagenNegativo, "png", new File(rutaSalida));
            if (resultado) {
                System.out.println("Conversión completada: imagen en negativo guardada como " + rutaSalida);
            } else {
                System.out.println("No fue posible guardar la imagen.");
            }

        } catch (IOException e) {
            // aqui hacemos esto porque capturamos la excepcion IOException
            // esto sirve para avisar si ocurre algun error al leer o escribir la imagen
            System.out.println("Error al leer o escribir la imagen: " + e.getMessage());
        }
    }
}
