package actividades.actividad5;

import java.util.Scanner;

public class EstacionMeteorologica {

    // Solicita por teclado las temperaturas de cada localidad durante los 7 dias
    public static void pedirTemperaturas(double[][] temperaturas, String[] pueblos, String[] dias, Scanner sc) {
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println();
            System.out.println("--- Temperaturas de " + pueblos[i] + " ---");
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.print("Temperatura del " + dias[j] + ": ");
                temperaturas[i][j] = sc.nextDouble();
                sc.nextLine();
            }
        }
    }

    // Rellena un texto con espacios hasta el ancho indicado para cuadrar las columnas
    public static String rellenarEspacios(String texto, int ancho) {
        while (texto.length() < ancho) {
            texto = texto + " ";
        }
        return texto;
    }

    // Muestra la matriz de temperaturas organizada en forma de tabla por localidad y dia
    public static void mostrarTablaTemperaturas(double[][] temperaturas, String[] pueblos, String[] dias) {
        System.out.println();
        System.out.println("===================================================================================================");
        System.out.println("                                    TEMPERATURAS DE LA SEMANA                                      ");
        System.out.println("===================================================================================================");
        System.out.print("| " + rellenarEspacios("Localidad", 12));
        for (int j = 0; j < dias.length; j++) {
            System.out.print("| " + rellenarEspacios(dias[j], 10));
        }
        System.out.println("|");
        System.out.println("---------------------------------------------------------------------------------------------------");

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("| " + rellenarEspacios(pueblos[i], 12));
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.print("| " + rellenarEspacios("" + temperaturas[i][j], 10));
            }
            System.out.println("|");
        }
        System.out.println("---------------------------------------------------------------------------------------------------");
    }

    // Calcula la temperatura media de cada localidad e indica cual tiene la media mas alta
    public static void mostrarMediaPorLocalidad(double[][] temperaturas, String[] pueblos) {
        double mayorMedia = 0;
        String localidadMasCalida = "";

        System.out.println();
        System.out.println("--- TEMPERATURA MEDIA POR LOCALIDAD ---");
        for (int i = 0; i < temperaturas.length; i++) {
            double suma = 0;
            for (int j = 0; j < temperaturas[i].length; j++) {
                suma = suma + temperaturas[i][j];
            }
            double media = suma / temperaturas[i].length;
            System.out.println(pueblos[i] + ": " + media + " grados");

            // En la primera localidad guarda su media como referencia y compara las demas
            if (i == 0 || media > mayorMedia) {
                mayorMedia = media;
                localidadMasCalida = pueblos[i];
            }
        }

        System.out.println("La localidad con la temperatura media mas alta es " + localidadMasCalida + " (" + mayorMedia + " grados)");
    }

    // Recorre primero por columnas (dias) y luego por filas (localidades) para sacar la media diaria
    public static void mostrarMediaPorDia(double[][] temperaturas, String[] dias) {
        System.out.println();
        System.out.println("--- TEMPERATURA MEDIA POR DIA ---");
        for (int j = 0; j < dias.length; j++) {
            double suma = 0;
            for (int i = 0; i < temperaturas.length; i++) {
                suma = suma + temperaturas[i][j];
            }
            double media = suma / temperaturas.length;
            System.out.println(dias[j] + ": " + media + " grados");
        }
    }

    // Obtiene la temperatura maxima y minima de la semana y el dia en que se registro la maxima
    public static void mostrarMaxMinYDia(double[][] temperaturas, String[] pueblos, String[] dias) {
        double maxima = 0;
        double minima = 0;
        String diaMaxima = "";
        String localidadMaxima = "";

        for (int i = 0; i < temperaturas.length; i++) {
            for (int j = 0; j < temperaturas[i].length; j++) {
                // En la primera casilla inicializa el maximo y el minimo
                if (i == 0 && j == 0) {
                    maxima = temperaturas[i][j];
                    minima = temperaturas[i][j];
                    diaMaxima = dias[j];
                    localidadMaxima = pueblos[i];
                } else {
                    if (temperaturas[i][j] > maxima) {
                        maxima = temperaturas[i][j];
                        diaMaxima = dias[j];
                        localidadMaxima = pueblos[i];
                    }
                    if (temperaturas[i][j] < minima) {
                        minima = temperaturas[i][j];
                    }
                }
            }
        }

        System.out.println();
        System.out.println("--- EXTREMOS DE LA SEMANA ---");
        System.out.println("Temperatura maxima registrad " + maxima + " grados");
        System.out.println("Temperatura minima registrada " + minima + " grados");
        System.out.println("El dia con la temperatura mas alta fue el " + diaMaxima + " (en " + localidadMaxima + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays con los nombres de las 4 localidades y los 7 dias de la semana
        String[] pueblos = {"Almeria", "Vera", "Mojacar", "Roquetas"};
        String[] diasSemana = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

        // Matriz estatica de 4 filas (localidades) y 7 columnas (dias)
        double[][] temperaturas = {
            {0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0}
        };

        // Ejecuta la lectura de datos y muestra la tabla y los calculos
        pedirTemperaturas(temperaturas, pueblos, diasSemana, sc);
        mostrarTablaTemperaturas(temperaturas, pueblos, diasSemana);
        mostrarMediaPorLocalidad(temperaturas, pueblos);
        mostrarMediaPorDia(temperaturas, diasSemana);
        mostrarMaxMinYDia(temperaturas, pueblos, diasSemana);

        sc.close();
    }
}
