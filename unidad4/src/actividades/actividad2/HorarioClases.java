package actividades.actividad2;

import java.time.LocalDateTime;

public class HorarioClases {

    // Rellena un texto con espacios hasta el ancho indicado para cuadrar las columnas de la tabla
    public static String rellenarEspacios(String texto, int ancho) {
        while (texto.length() < ancho) {
            texto = texto + " ";
        }
        return texto;
    }

    // Muestra la matriz completa del horario semanal en formato tabla
    public static void mostrarHorarioCompleto(String[][] horario, String[] horas, String[] dias) {
        System.out.println("==================================================================================================================================");
        System.out.println("                                                     HORARIO DE CLASE DAW                                                         ");
        System.out.println("==================================================================================================================================");

        // Cabecera con las horas y los dias de la semana
        System.out.print("| " + rellenarEspacios("HORA", 7));
        for (int j = 0; j < dias.length; j++) {
            System.out.print("| " + rellenarEspacios(dias[j], 22));
        }
        System.out.println("|");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------");

        // Recorre las filas (horas) y columnas (dias) para imprimir cada asignatura
        for (int i = 0; i < horario.length; i++) {
            System.out.print("| " + rellenarEspacios(horas[i], 7));
            for (int j = 0; j < horario[i].length; j++) {
                System.out.print("| " + rellenarEspacios(horario[i][j], 22));
            }
            System.out.println("|");
        }
        System.out.println("==================================================================================================================================");
    }

    // Muestra todas las asignaturas de un dia concreto fijando su columna
    public static void mostrarClasesDelDia(String[][] horario, String[] horas, int columnaDia, String nombreDia) {
        System.out.println();
        System.out.println("--- CLASES DE HOY (" + nombreDia + ") ---");
        for (int i = 0; i < horario.length; i++) {
            System.out.println(horas[i] + " -> " + horario[i][columnaDia]);
        }
    }

    public static void main(String[] args) {
        // Vectores con los nombres de los dias y las franjas horarias
        String[] diasSemana = {"LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES"};
        String[] tramosHorarios = {"08-09", "09-10", "10-11", "11-12", "12-13", "13-14", "14-15"};

        // Matriz del horario semanal (cada fila es una hora y cada columna un dia)
        String[][] miHorario = {
            {"Entornos Desarrollo", "Sistemas Informaticos", "Programacion", "Lenguaje de Marcas", "Sistemas Informaticos"},
            {"Lenguaje de Marcas", "Digitalizacion", "Programacion", "Lenguaje de Marcas", "Sistemas Informaticos"},
            {"Base de Datos", "IPPE", "IPPE", "Base de Datos", "Base de Datos"},
            {"RECREO", "RECREO", "RECREO", "RECREO", "RECREO"},
            {"Sistemas Informaticos", "Sostenibilidad", "Base de Datos", "Base de Datos", "Entornos Desarrollo"},
            {"Sistemas Informaticos", "Programacion", "Base de Datos", "Programacion", "Entornos Desarrollo"},
            {"Programacion", "Programacion", "Programacion", "Programacion", "IPPE"}
        };

        // Imprime primero el horario completo
        mostrarHorarioCompleto(miHorario, tramosHorarios, diasSemana);

        // Obtiene el dia actual del sistema con LocalDateTime
        LocalDateTime hoy = LocalDateTime.now();
        String diaActual = "" + hoy.getDayOfWeek();

        // Asocia el dia de la semana con su columna en la matriz (0 lunes a 4 viernes)
        int columnaHoy = -1;
        switch (diaActual) {
            case "MONDAY":
                columnaHoy = 0;
                break;
            case "TUESDAY":
                columnaHoy = 1;
                break;
            case "WEDNESDAY":
                columnaHoy = 2;
                break;
            case "THURSDAY":
                columnaHoy = 3;
                break;
            case "FRIDAY":
                columnaHoy = 4;
                break;
            default:
                columnaHoy = -1;
                break;
        }

        // Muestra las clases del dia si es laborable o avisa si es fin de semana
        if (columnaHoy != -1) {
            mostrarClasesDelDia(miHorario, tramosHorarios, columnaHoy, diasSemana[columnaHoy]);
        } else {
            System.out.println();
            System.out.println("Hoy es fin de semana (" + diaActual + "), no hay clase!");
        }
    }
}
