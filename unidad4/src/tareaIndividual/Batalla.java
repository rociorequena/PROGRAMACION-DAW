package tareaIndividual;

public class Batalla {
    // Dos arrays de Personaje: uno para Caballeros/Magos y otro para Orcos
    private Personaje[] ejercitoHeroes;
    private Personaje[] ejercitoOrcos;

    // Constructor por defecto que inicializa la batalla con las dos listas vacias
    public Batalla() {
        this.ejercitoHeroes = new Personaje[0];
        this.ejercitoOrcos = new Personaje[0];
    }

    // Metodos get y set para consultar y modificar las listas de personajes
    public Personaje[] getEjercitoHeroes() {
        return this.ejercitoHeroes;
    }

    public void setEjercitoHeroes(Personaje[] ejercitoHeroes) {
        this.ejercitoHeroes = ejercitoHeroes;
    }

    public Personaje[] getEjercitoOrcos() {
        return this.ejercitoOrcos;
    }

    public void setEjercitoOrcos(Personaje[] ejercitoOrcos) {
        this.ejercitoOrcos = ejercitoOrcos;
    }

    // Genera un entero aleatorio entre min y max incluidos
    private int numeroAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    // Crea el vector de 15 heroes (Caballeros y Magos) y el vector de 12 Orcos con valores aleatorios equilibrados
    public void CrearListaPersonaje() {
        String[] nombresHeroes = {
            "Blancanieves 🍎", "Ariel 🧜‍♀️", "Hercules ⚡", "Simba 🦁", "Aladdin 🪔",
            "Mulan ⚔️", "Elsa ❄️", "Bella 🌹", "Peter Pan 🧚", "Vaiana 🌊",
            "Rapunzel 🏮", "Tarzan 🌴", "Cenicienta 👠", "Robin Hood 🏹", "Merida 🎯"
        };

        String[] nombresOrcos = {
            "Reina Malvada 👑", "Ursula 🐙", "Hades 🔥", "Scar 🐾",
            "Jafar 🐍", "Shan Yu 🦅", "Malefica 🐉", "Gaston 💪",
            "Capitan Garfio 🏴‍☠️", "Cruella 🖤", "Madre Gothel 🪞", "Doctor Facilier 🎩"
        };

        // Rellena el vector de 15 heroes asignando al azar si es Caballero o Mago y sus estadisticas
        this.ejercitoHeroes = new Personaje[15];
        for (int i = 0; i < this.ejercitoHeroes.length; i++) {
            int sorteoTipo = this.numeroAleatorio(0, 1);
            Tipo tipoHeroe;
            int vida;
            int ataque;
            int defensa;

            if (sorteoTipo == 0) {
                tipoHeroe = Tipo.CABALLERO;
                vida = this.numeroAleatorio(100, 130);
                ataque = this.numeroAleatorio(25, 32);
                defensa = this.numeroAleatorio(12, 18);
            } else {
                tipoHeroe = Tipo.MAGO;
                vida = this.numeroAleatorio(85, 110);
                ataque = this.numeroAleatorio(28, 36);
                defensa = this.numeroAleatorio(8, 14);
            }

            this.ejercitoHeroes[i] = new Personaje(nombresHeroes[i], vida, tipoHeroe, ataque, defensa);
        }

        // Rellena el vector de 12 orcos con sus estadisticas aleatorias
        this.ejercitoOrcos = new Personaje[12];
        for (int i = 0; i < this.ejercitoOrcos.length; i++) {
            int vida = this.numeroAleatorio(115, 145);
            int ataque = this.numeroAleatorio(28, 36);
            int defensa = this.numeroAleatorio(12, 18);

            this.ejercitoOrcos[i] = new Personaje(nombresOrcos[i], vida, Tipo.ORCO, ataque, defensa);
        }
    }

    // Muestra por pantalla la informacion de los personajes almacenados en ambas listas
    public void MuestraListas() {
        System.out.println("==============================================================");
        System.out.println("            LISTA DE CABALLEROS Y MAGOS (" + this.getEjercitoHeroes().length + ")            ");
        System.out.println("==============================================================");
        if (this.getEjercitoHeroes().length == 0) {
            System.out.println("(Lista vacia)");
        } else {
            for (int i = 0; i < this.getEjercitoHeroes().length; i++) {
                System.out.print((i + 1) + ". ");
                this.getEjercitoHeroes()[i].mostrarInfo();
            }
        }

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("                     LISTA DE ORCOS (" + this.getEjercitoOrcos().length + ")                     ");
        System.out.println("==============================================================");
        if (this.getEjercitoOrcos().length == 0) {
            System.out.println("(Lista vacia)");
        } else {
            for (int i = 0; i < this.getEjercitoOrcos().length; i++) {
                System.out.print((i + 1) + ". ");
                this.getEjercitoOrcos()[i].mostrarInfo();
            }
        }
        System.out.println("==============================================================");
        System.out.println();
    }

    // Decrementa el vector eliminando al personaje muerto: crea un array con una posicion menos y copia el resto
    private Personaje[] eliminarPersonaje(Personaje[] lista, int posicion) {
        Personaje[] nuevaLista = new Personaje[lista.length - 1];
        int j = 0;

        for (int i = 0; i < lista.length; i++) {
            if (i != posicion) {
                nuevaLista[j] = lista[i];
                j++;
            }
        }

        return nuevaLista;
    }

    // Ejecuta la batalla completa hasta que una de las dos listas se quede vacia
    public void IniciaBatalla() {
        // Comprueba que las dos listas tengan al menos un personaje antes de empezar
        if (this.getEjercitoHeroes().length == 0 || this.getEjercitoOrcos().length == 0) {
            System.out.println("No se puede iniciar la batalla porque alguna lista esta vacia.");
            return;
        }

        System.out.println("READY");
        System.out.println("SET");
        System.out.println("FIGHT!");
        System.out.println();

        // Selecciona un personaje inicial al azar de cada lista
        int posHeroe = (int) (Math.random() * this.getEjercitoHeroes().length);
        int posOrco = (int) (Math.random() * this.getEjercitoOrcos().length);
        int numCombate = 1;

        // Mantiene combates mientras queden personajes vivos en ambas listas
        while (this.getEjercitoHeroes().length > 0 && this.getEjercitoOrcos().length > 0) {
            Personaje heroe = this.getEjercitoHeroes()[posHeroe];
            Personaje orco = this.getEjercitoOrcos()[posOrco];

            System.out.println("--------------------------------------------------------------");
            System.out.println("COMBATE " + numCombate + ": " + heroe.getNombre() + " (" + heroe.getTipo()
                    + ", Vida: " + heroe.getVida() + ") VS "
                    + orco.getNombre() + " (" + orco.getTipo() + ", Vida: " + orco.getVida() + ")");
            System.out.println("--------------------------------------------------------------");

            int asalto = 1;

            // Combate entre los dos personajes mediante turnos aleatorios hasta que uno cae
            while (heroe.estaVivo() && orco.estaVivo()) {
                System.out.println("--- Asalto " + asalto + " ---");

                // Genera 0 o 1 al azar para decidir que personaje ataca en el turno
                int sorteo = (int) (Math.random() * 2);
                if (sorteo == 0) {
                    heroe.atacar(orco);
                } else {
                    orco.atacar(heroe);
                }

                asalto++;
            }

            // Elimina al perdedor decrementando su vector y el ganador continua con su vida actual frente a un nuevo rival
            if (heroe.estaVivo()) {
                System.out.println();
                System.out.println("--> Gana el combate " + heroe.getNombre()
                        + " con " + heroe.getVida() + " puntos de vida. "
                        + orco.getNombre() + " queda eliminado de la lista de Orcos.");

                this.setEjercitoOrcos(this.eliminarPersonaje(this.getEjercitoOrcos(), posOrco));
                System.out.println("Quedan " + this.getEjercitoHeroes().length + " Caballeros/Magos y "
                        + this.getEjercitoOrcos().length + " Orcos.");
                System.out.println();

                // Si todavia quedan orcos selecciona otro adversario al azar
                if (this.getEjercitoOrcos().length > 0) {
                    posOrco = (int) (Math.random() * this.getEjercitoOrcos().length);
                }
            } else {
                System.out.println();
                System.out.println("--> Gana el combate " + orco.getNombre()
                        + " con " + orco.getVida() + " puntos de vida. "
                        + heroe.getNombre() + " queda eliminado de la lista de Caballeros y Magos.");

                this.setEjercitoHeroes(this.eliminarPersonaje(this.getEjercitoHeroes(), posHeroe));
                System.out.println("Quedan " + this.getEjercitoHeroes().length + " Caballeros/Magos y "
                        + this.getEjercitoOrcos().length + " Orcos.");
                System.out.println();

                // Si todavia quedan caballeros o magos selecciona otro adversario al azar
                if (this.getEjercitoHeroes().length > 0) {
                    posHeroe = (int) (Math.random() * this.getEjercitoHeroes().length);
                }
            }

            numCombate++;
        }

        // Al vaciarse una lista muestra el bando vencedor y recorre el vector con los supervivientes
        System.out.println("==============================================================");
        System.out.println("                      FIN DE LA BATALLA                       ");
        System.out.println("==============================================================");

        if (this.getEjercitoHeroes().length > 0) {
            System.out.println("¡GANAN LOS CABALLEROS Y MAGOS!");
            System.out.println("Estado final de los " + this.getEjercitoHeroes().length + " personajes supervivientes:");
            for (int i = 0; i < this.getEjercitoHeroes().length; i++) {
                System.out.print((i + 1) + ". ");
                this.getEjercitoHeroes()[i].mostrarInfo();
            }
        } else {
            System.out.println("¡GANAN LOS ORCOS!");
            System.out.println("Estado final de los " + this.getEjercitoOrcos().length + " personajes supervivientes:");
            for (int i = 0; i < this.getEjercitoOrcos().length; i++) {
                System.out.print((i + 1) + ". ");
                this.getEjercitoOrcos()[i].mostrarInfo();
            }
        }
        System.out.println("==============================================================");
    }

    public static void main(String[] args) {
        // Crea el objeto Batalla vacio y ejecuta los tres metodos en orden
        Batalla batalla = new Batalla();
        batalla.CrearListaPersonaje();
        batalla.MuestraListas();
        batalla.IniciaBatalla();
    }
}
