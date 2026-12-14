package tareaIndividual;

public class Personaje {
    // Atributos privados para encapsular los datos del personaje
    private String nombre;
    private int vida;
    private Tipo tipo;
    private int ataque;
    private int defensa;

    // Constructor por defecto que inicializa un personaje con valores base
    public Personaje() {
        this.nombre = "";
        this.vida = 100;
        this.tipo = Tipo.CABALLERO;
        this.ataque = 10;
        this.defensa = 5;
    }

    // Constructor por parametros que asigna todos los atributos iniciales
    public Personaje(String nombre, int vida, Tipo tipo, int ataque, int defensa) {
        this.nombre = nombre;
        this.setVida(vida);
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    // Constructor por copia que duplica un personaje existente
    public Personaje(Personaje copia) {
        this.nombre = copia.getNombre();
        this.vida = copia.getVida();
        this.tipo = copia.getTipo();
        this.ataque = copia.getAtaque();
        this.defensa = copia.getDefensa();
    }

    // Metodos get y set para consultar y modificar los atributos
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
        // Evita que la vida baje de cero
        if (vida < 0) {
            this.vida = 0;
        } else {
            this.vida = vida;
        }
    }

    public Tipo getTipo() {
        return this.tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public int getAtaque() {
        return this.ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return this.defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    // Calcula el daño del ataque (ataque del atacante menos defensa del enemigo) y lo resta a la vida del rival
    public void atacar(Personaje enemigo) {
        int dano = this.getAtaque() - enemigo.getDefensa();

        // Si la defensa supera al ataque el daño se queda en 0 para no sumar vida
        if (dano < 0) {
            dano = 0;
        }

        int nuevaVida = enemigo.getVida() - dano;
        enemigo.setVida(nuevaVida);

        System.out.println(">> " + this.getNombre() + " (" + this.getTipo() + ") ataca a "
                + enemigo.getNombre() + " (" + enemigo.getTipo() + ") y le hace " + dano
                + " de dano. Vida restante de " + enemigo.getNombre() + ": " + enemigo.getVida());
    }

    // Devuelve true si el personaje todavia tiene vida mayor que cero
    public boolean estaVivo() {
        return this.getVida() > 0;
    }

    // Muestra por consola los atributos actuales del personaje
    public void mostrarInfo() {
        System.out.println(this.getTipo() + " | Nombre: " + this.getNombre()
                + " | Vida: " + this.getVida()
                + " | Ataque: " + this.getAtaque()
                + " | Defensa: " + this.getDefensa());
    }
}
