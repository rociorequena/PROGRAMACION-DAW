package ExUD3.ejercicio2;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Juego {
    public static void main(String[] args) {
        // creamos el primer hechizo con potencia entre 10 y 30 y creamos el mago 1 con nombre fijo
        Hechizo hechizo1 = new Hechizo("Fuego", 10, 30);
        Mago mago1 = new Mago("Rocio", hechizo1);

        // creamos el mago 2 como copia del primero y luego le cambiamos el nombre y el hechizo (15 a 25)
        Mago mago2 = new Mago(mago1);
        mago2.setNombre("Miguel");
        Hechizo hechizo2 = new Hechizo("Rayo", 15, 25);
        mago2.setHechizo(hechizo2);

        // mostramos por pantalla los datos iniciales de los dos magos
        System.out.println();
        mago1.imprimeMago();
        mago2.imprimeMago();
        System.out.println();

        // aqui elegimos de forma aleatoria quien empieza usando un booleano
        boolean turnoMago1;
        int sorteo = (int) (Math.random() * 2) + 1;
        // hacemos un if: si sale 1 empieza mago1 (true), si sale 2 empieza mago2 (false)
        if (sorteo == 1) {
            turnoMago1 = true;
        } else {
            turnoMago1 = false;
        }

        // aqui usamos la carpeta del ejercicio 2 para que enfrentamientos.txt se guarde siempre ahi dentro
        String rutaArchivo = "./enfrentamientos.txt";
        if (new File("./unidad3/src/ExUD3/ejercicio2").exists()) {
            rutaArchivo = "./unidad3/src/ExUD3/ejercicio2/enfrentamientos.txt";
        } else if (new File("./src/ExUD3/ejercicio2").exists()) {
            rutaArchivo = "./src/ExUD3/ejercicio2/enfrentamientos.txt";
        } else if (new File("./ExUD3/ejercicio2").exists()) {
            rutaArchivo = "./ExUD3/ejercicio2/enfrentamientos.txt";
        } else if (new File("./ejercicio2").exists()) {
            rutaArchivo = "./ejercicio2/enfrentamientos.txt";
        }

        // metemos la escritura del fichero en un try-catch por si falla al abrir o escribir el archivo
        try {
            // aqui se encarga de abrir enfrentamientos.txt en modo append (true) para guardar todas las partidas
            FileWriter archivo = new FileWriter(rutaArchivo, true);
            PrintWriter escritor = new PrintWriter(archivo);

            // aqui escribimos el titulo del enfrentamiento y las vidas iniciales por pantalla y en el fichero
            String inicio = "========== NUEVO ENFRENTAMIENTO ==========";
            System.out.println(inicio);
            escritor.println(inicio);

            System.out.println("Mago 1: " + mago1.getNombre());
            escritor.println("Mago 1: " + mago1.getNombre());

            System.out.println("Mago 2: " + mago2.getNombre());
            escritor.println("Mago 2: " + mago2.getNombre());

            String estadoInicial = mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                    + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")";
            System.out.println(estadoInicial);
            escritor.println(estadoInicial);

            // hacemos un bucle while para ir haciendo los ataques hasta que uno de los dos se quede sin vida
            while (mago1.getVida() > 0 && mago2.getVida() > 0) {
                // hacemos un if para ver a quien le toca atacar segun el booleano turnoMago1
                if (turnoMago1) {
                    // aqui se encarga de restar al mago2 el dano del hechizo del mago1
                    mago2.recibirDano(mago1.getHechizo().getPotencia());
                    String linea = mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                            + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")";
                    System.out.println(linea);
                    escritor.println(linea);

                    // hacemos un if para comprobar si el mago2 sigue vivo y puede responder con represalia
                    if (mago2.getVida() > 0) {
                        // sacamos un numero aleatorio entre 1 y 5
                        int represalia = (int) (Math.random() * 5) + 1;
                        // hacemos un if por si sale mas de 4 (es decir 5), entonces ataca como respuesta
                        if (represalia > 4) {
                            mago1.recibirDano(mago2.getHechizo().getPotencia());
                            String lineaRep = mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                                    + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")";
                            System.out.println(lineaRep);
                            escritor.println(lineaRep);
                        }
                    }
                } else {
                    // si turnoMago1 es false, aqui se encarga de que ataque mago2 a mago1
                    mago1.recibirDano(mago2.getHechizo().getPotencia());
                    String linea = mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                            + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")";
                    System.out.println(linea);
                    escritor.println(linea);

                    // hacemos un if para ver si el mago1 sigue vivo antes de tirar la represalia
                    if (mago1.getVida() > 0) {
                        // sacamos un numero aleatorio entre 1 y 5
                        int represalia = (int) (Math.random() * 5) + 1;
                        // hacemos un if por si sale mas de 4 para que devuelva el golpe
                        if (represalia > 4) {
                            mago2.recibirDano(mago1.getHechizo().getPotencia());
                            String lineaRep = mago1.getNombre() + " (Vida: " + mago1.getVida() + ") | "
                                    + mago2.getNombre() + " (Vida: " + mago2.getVida() + ")";
                            System.out.println(lineaRep);
                            escritor.println(lineaRep);
                        }
                    }
                }

                // cambiamos el valor del booleano para que en la siguiente vuelta ataque el otro mago
                turnoMago1 = !turnoMago1;
            }

            // hacemos un if al salir del bucle para ver cual de los dos magos sigue con vida y ha ganado
            String ganador;
            if (mago1.getVida() > 0) {
                ganador = "GANADOR: " + mago1.getNombre();
            } else {
                ganador = "GANADOR: " + mago2.getNombre();
            }

            // mostramos el ganador y el cierre tanto por pantalla como en el fichero
            System.out.println(ganador);
            escritor.println(ganador);

            String fin = "========== FIN DEL ENFRENTAMIENTO ==========";
            System.out.println(fin);
            escritor.println(fin);

            // cerramos el escritor para que se guarde todo bien en el fichero
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al escribir el fichero: " + e.getMessage());
        }
    }
}
