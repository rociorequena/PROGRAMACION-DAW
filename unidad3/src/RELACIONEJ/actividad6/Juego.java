package RELACIONEJ.actividad6;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Random;

public class Juego {
    // aqui hacemos esto porque el enunciado pide que la clase Juego tenga ganadas1 y ganadas2
    // y guardamos tambien a los dos jugadores de la partida
    private int ganadas1;
    private int ganadas2;
    private Jugador jugador1;
    private Jugador jugador2;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para iniciar las victorias a cero y crear los dos jugadores
    public Juego() {
        this.ganadas1 = 0;
        this.ganadas2 = 0;
        this.jugador1 = new Jugador("Rocío");
        this.jugador2 = new Jugador("Carlos");
    }

    // esto sirve para crear el juego pasandole los nombres que queramos
    public Juego(String nombreJ1, String nombreJ2) {
        this.ganadas1 = 0;
        this.ganadas2 = 0;
        this.jugador1 = new Jugador(nombreJ1);
        this.jugador2 = new Jugador(nombreJ2);
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar una partida existente
    public Juego(Juego copia) {
        this.ganadas1 = copia.getGanadas1();
        this.ganadas2 = copia.getGanadas2();
        if (copia.getJugador1() != null) {
            this.jugador1 = new Jugador(copia.getJugador1());
        } else {
            this.jugador1 = null;
        }
        if (copia.getJugador2() != null) {
            this.jugador2 = new Jugador(copia.getJugador2());
        } else {
            this.jugador2 = null;
        }
    }

    // aqui creamos los set y los get usando this
    public int getGanadas1() {
        return this.ganadas1;
    }

    public void setGanadas1(int ganadas1) {
        this.ganadas1 = ganadas1;
    }

    public int getGanadas2() {
        return this.ganadas2;
    }

    public void setGanadas2(int ganadas2) {
        this.ganadas2 = ganadas2;
    }

    public Jugador getJugador1() {
        return this.jugador1;
    }

    public void setJugador1(Jugador jugador1) {
        this.jugador1 = jugador1;
    }

    public Jugador getJugador2() {
        return this.jugador2;
    }

    public void setJugador2(Jugador jugador2) {
        this.jugador2 = jugador2;
    }

    // aqui hacemos esto porque creamos una funcion privada de ayuda
    // esto sirve para generar y devolver una carta aleatoria sin tener que repetir codigo dos veces
    private Carta generarCartaAleatoria() {
        Random azar = new Random();
        int valor = azar.nextInt(12) + 1;
        Palo[] palosDisponibles = Palo.values();
        Palo palo = palosDisponibles[azar.nextInt(palosDisponibles.length)];
        return new Carta(valor, palo);
    }

    // aqui hacemos esto porque creamos el metodo cartaAlta como pide el ejercicio
    // esto sirve para jugar las rondas hasta que uno gane 3 veces y guardar el resultado
    public void cartaAlta() {
        int numRonda = 1;

        System.out.println("=== INICIO DEL JUEGO DE LA CARTA MAS ALTA ===");
        System.out.println(this.getJugador1().getNombre() + " contra " + this.getJugador2().getNombre());
        System.out.println("Gana la partida quien consiga 3 rondas.");

        // aqui hacemos esto porque repetimos las rondas mientras ninguno haya llegado a 3 victorias
        // esto sirve para controlar el bucle del juego
        while (this.getGanadas1() < 3 && this.getGanadas2() < 3) {
            System.out.println("--- RONDA " + numRonda + " ---");

            // aqui hacemos esto porque usamos la funcion privada para darle una carta al azar a cada jugador
            // esto sirve para asignar la mano de la ronda en una sola linea
            this.getJugador1().setCarta(this.generarCartaAleatoria());
            this.getJugador2().setCarta(this.generarCartaAleatoria());

            // esto sirve para mostrar la carta que le ha salido a cada uno
            this.getJugador1().imprimeJugador();
            this.getJugador2().imprimeJugador();

            int v1 = this.getJugador1().getCarta().getValor();
            int v2 = this.getJugador2().getCarta().getValor();

            // aqui hacemos esto porque comparamos los valores de las cartas
            // esto sirve para sumar la victoria al jugador que saque la carta mas alta
            if (v1 > v2) {
                this.setGanadas1(this.getGanadas1() + 1);
                System.out.println("Punto de la ronda para: " + this.getJugador1().getNombre());
            } else if (v2 > v1) {
                this.setGanadas2(this.getGanadas2() + 1);
                System.out.println("Punto de la ronda para: " + this.getJugador2().getNombre());
            } else {
                System.out.println("Empate en esta ronda, nadie se lleva punto.");
            }

            System.out.println("Marcador actual: " + this.getJugador1().getNombre() + " " + this.getGanadas1() + 
                               " - " + this.getJugador2().getNombre() + " " + this.getGanadas2());
            numRonda++;
        }

        // aqui hacemos esto porque comprobamos cual de los dos jugadores ha conseguido las 3 victorias
        // esto sirve para saber quien es el ganador definitivo
        String ganadorFinal;
        if (this.getGanadas1() == 3) {
            ganadorFinal = this.getJugador1().getNombre();
        } else {
            ganadorFinal = this.getJugador2().getNombre();
        }

        System.out.println("==================================================");
        System.out.println("FIN DE LA PARTIDA. Ganador final: " + ganadorFinal);
        System.out.println("==================================================");

        // aqui hacemos esto porque guardamos el resultado con LocalDate y FileWriter en append (true)
        // esto sirve para anadir la fecha actual y el resultado al fichero sin borrar lo anterior
        try {
            LocalDate fechaActual = LocalDate.now();
            FileWriter archivoHist = new FileWriter("./unidad3/src/RELACIONEJ/actividad6/historico.txt", true);
            PrintWriter escritor = new PrintWriter(archivoHist);

            escritor.println("Fecha: " + fechaActual + " | Partida -> " + this.getJugador1().getNombre() + ": " + 
                             this.getGanadas1() + " | " + this.getJugador2().getNombre() + ": " + 
                             this.getGanadas2() + " | Ganador: " + ganadorFinal);

            escritor.close();
            System.out.println("Resultado anadido correctamente a historico.txt");
        } catch (Exception e) {
            // esto sirve para mostrar el mensaje si falla la escritura del fichero
            System.out.println("Error al escribir en historico: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // aqui hacemos esto porque creamos el objeto juego e iniciamos la partida
        // esto sirve para arrancar el juego como dice el enunciado
        Juego miPartida = new Juego("Rocío", "Carlos");
        miPartida.cartaAlta();
    }
}
