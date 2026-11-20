package RELACIONEJ.actividad6;

public class Jugador {
    // aqui hacemos esto porque guardamos el nombre del jugador y la carta que le toca en cada mano
    private String nombre;
    private Carta carta;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear un jugador vacio
    public Jugador() {
        this.nombre = "";
        this.carta = null;
    }

    // esto sirve para crear al jugador pasandole su nombre
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.carta = null;
    }

    // esto sirve para crear al jugador pasandole su nombre y su carta
    public Jugador(String nombre, Carta carta) {
        this.nombre = nombre;
        this.carta = carta;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de un jugador
    public Jugador(Jugador copia) {
        this.nombre = copia.getNombre();
        if (copia.getCarta() != null) {
            this.carta = new Carta(copia.getCarta());
        } else {
            this.carta = null;
        }
    }

    // aqui creamos los set y los get correspondientes
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Carta getCarta() {
        return this.carta;
    }

    public void setCarta(Carta carta) {
        this.carta = carta;
    }

    // esto sirve para mostrar la carta que tiene el jugador con imprimeJugador()
    public void imprimeJugador() {
        System.out.print("Jugador: " + this.getNombre() + " -> Carta: ");
        if (this.getCarta() != null) {
            this.getCarta().imprimeCarta();
        } else {
            System.out.println("Sin carta asignada");
        }
    }
}
