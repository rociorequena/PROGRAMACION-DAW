package actividades.actividad1;

public class BuscarNumero {

    // Recorre el array entero buscando el numero; devuelve -1 si no existe o la ultima posicion si se repite
    public static int buscarPosicion(int[] datos, int numeroBuscado) {
        int posicion = -1;

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == numeroBuscado) {
                posicion = i;
            }
        }

        return posicion;
    }

    // Variante que detiene la busqueda en la primera aparicion usando un booleano en la condicion del bucle
    public static int buscarPrimeraPosicion(int[] datos, int numeroBuscado) {
        int posicion = -1;
        boolean encontrado = false;

        for (int i = 0; i < datos.length && !encontrado; i++) {
            if (datos[i] == numeroBuscado) {
                posicion = i;
                encontrado = true;
            }
        }

        return posicion;
    }

    public static void main(String[] args) {
        // Vector con los valores de prueba
        int[] listaNumeros = {4, 5, 3, 7, 5};

        // Muestra el contenido del vector
        System.out.print("Vector: ");
        for (int i = 0; i < listaNumeros.length; i++) {
            System.out.print(listaNumeros[i] + " ");
        }
        System.out.println();

        // Pruebas de la busqueda completa (numero existente, inexistente y repetido)
        System.out.println("Busqueda normal del 4 -> posicion: " + buscarPosicion(listaNumeros, 4));
        System.out.println("Busqueda normal del 9 -> posicion: " + buscarPosicion(listaNumeros, 9));
        System.out.println("Busqueda normal del 5 -> posicion: " + buscarPosicion(listaNumeros, 5));

        // Pruebas de la variante que devuelve solo la primera aparicion
        System.out.println("Primera aparicion del 5 -> posicion: " + buscarPrimeraPosicion(listaNumeros, 5));
        System.out.println("Primera aparicion del 9 -> posicion: " + buscarPrimeraPosicion(listaNumeros, 9));
    }
}
