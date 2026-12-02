package ExUD3.ejercicio2;

public class Mago {
    // creamos los atributos en privado del mago
    private String nombre;
    private int vida;
    // ponemos aqui la clase Hechizo porque accedemos a ella desde Mago
    private Hechizo hechizo;

    // creamos los 3 tipos de constructores
    // constructor por defecto que empieza la vida en 100
    public Mago() {
        this.vida = 100;
    }

    // constructor por parametros que se encarga de poner el nombre, el hechizo y la vida a 100
    public Mago(String nombre, Hechizo hechizo) {
        this.nombre = nombre;
        this.vida = 100;
        this.hechizo = hechizo;
    }

    // constructor por copia que se encarga de duplicar otro mago
    public Mago(Mago copia) {
        this.nombre = copia.getNombre();
        this.vida = copia.getVida();
        // hacemos un if para comprobar que el hechizo no es nulo antes de copiarlo
        if (copia.getHechizo() != null) {
            this.hechizo = new Hechizo(copia.getHechizo().getNombre(),
                    copia.getHechizo().getPotencia(), copia.getHechizo().getPotencia());
        }
    }

    // creamos los get y los set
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
        this.vida = vida;
    }

    public Hechizo getHechizo() {
        return this.hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    // esta funcion se encarga de restar el dano recibido a la vida del mago
    public void recibirDano(int dano) {
        this.vida = this.vida - dano;
    }

    // esta funcion se encarga de mostrar los datos del mago y su hechizo
    public void imprimeMago() {
        // hacemos un if para no mostrar el nombre si fuera nulo
        if (this.getNombre() != null) {
            System.out.println("Mago: " + this.getNombre() + " | Vida: " + this.getVida());
        }
        // hacemos un if para mostrar el hechizo solo si tiene uno asignado
        if (this.getHechizo() != null) {
            this.getHechizo().imprimeHechizo();
        }
    }
}
