package RELACIONEJ.actividad7;

import java.util.Random;

public class Lucha {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main organizamos la batalla entre ambos objetos
        System.out.println("READY");
        System.out.println("SET");
        System.out.println("FIGHT!");

        // esto sirve para crear al heroe y al monstruo con sus estadisticas iniciales
        Heroe heroe = new Heroe("Sofía", 100, 20);
        Monstruo monstruo = new Monstruo("Rocío", 100, 28);

        System.out.println("Luchadores:");
        heroe.mostrarInfo();
        monstruo.mostrarInfo();
        System.out.println("****************************************");

        // Empieza el turno de manera aleatoria
        Random rand = new Random();
        boolean turnoHeroe = rand.nextBoolean();

        if (turnoHeroe) {
            System.out.println("¡La batalla empieza con " + heroe.getNombre() + "!");
        } else {
            System.out.println("¡La batalla empieza con " + monstruo.getNombre() + "!");
        }

        int turno = 1;

        // esto sirve para repetir el combate de almohadas mientras ambas sigan en pie
        while (heroe.estaVivo() && monstruo.estaVivo()) {
            System.out.println("--- ASALTO " + turno + " ---");

            if (turnoHeroe) {
                // aqui hacemos esto porque ataca la primera tirandole una almohada
                System.out.println(">> " + heroe.getNombre() + " le lanza una almohada a " + monstruo.getNombre());
                monstruo.recibirDano(heroe.getAtaque());

                // aqui hacemos esto porque comprobamos tras cada ataque si ya hay vencedora
                if (!monstruo.estaVivo()) {
                    System.out.println("¡" + monstruo.getNombre() + " ha caido derrotada!");
                    break;
                }
            } else {
                // aqui hacemos esto porque responde tirandole otra almohada
                System.out.println(">> " + monstruo.getNombre() + " le lanza una almohada a " + heroe.getNombre());
                heroe.recibirDano(monstruo.getAtaque());

                // comprobamos si hay vencedora
                if (!heroe.estaVivo()) {
                    System.out.println("¡" + heroe.getNombre() + " ha caido derrotada!");
                    break;
                }
            }

            // aqui hacemos esto para alternar el turno en cada asalto
            turnoHeroe = !turnoHeroe;
            turno++;
            System.out.println();
        }

        // esto sirve para mostrar el ganador y la vida restante como pide el final del enunciado
        System.out.println("==============================================");
        System.out.println("                 RESULTADO FINAL              ");
        System.out.println("==============================================");
        if (heroe.estaVivo()) {
            System.out.println("¡GANADOR: " + heroe.getNombre() + "!");
            System.out.println("Vida restante: " + heroe.getVida() + " puntos");
        } else {
            System.out.println("¡GANADOR: " + monstruo.getNombre() + "!");
            System.out.println("Vida restante: " + monstruo.getVida() + " puntos");
        }
        System.out.println("==============================================");
    }
}
