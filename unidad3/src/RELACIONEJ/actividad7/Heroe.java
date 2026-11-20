package RELACIONEJ.actividad7;

public class Heroe {
    // hacemos los atributos en privado
    private String nombre;
    private int vida;
    private int ataque;

    // aqui hacemos esto porque creamos el constructor por defecto  para crear un heroe vacio
    public Heroe() {
        this.nombre = "";
        this.vida = 100;
        this.ataque = 10;
    }

    // lo usamos para crear al heroe con los datos que se piden
    public Heroe(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    // constructore copia
    public Heroe(Heroe copia) {
        this.nombre = copia.getNombre();
        this.vida = copia.getVida();
        this.ataque = copia.getAtaque();
    }

    // aqui creamos los set y los get usando this
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return this.vida;
    }

    public void setVida(int vida) {
        // aqui hacemos esto para que la vida nunca quede en negativo
        if (vida < 0) {
            this.vida = 0;
        } else {
            this.vida = vida;
        }
    }

    public int getAtaque() {
        return this.ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    // esto sirve para mostrar la informacion del heroe por consola
    public void mostrarInfo() {
        System.out.println("Heroe: " + this.getNombre() + " | Vida: " + this.getVida() + " | Ataque: " + this.getAtaque());
    }

    // esto sirve para restarle dano a la vida cuando recibe un ataque
    public void recibirDano(int cantidad) {
        int nuevaVida = this.getVida() - cantidad;
        this.setVida(nuevaVida);
        System.out.println(this.getNombre() + " ha recibido " + cantidad + " de dano. Vida restante: " + this.getVida());
    }

    // esto sirve para comprobar facilmente si el heroe sigue con vida
    public boolean estaVivo() {
        return this.getVida() > 0;
    }
}
