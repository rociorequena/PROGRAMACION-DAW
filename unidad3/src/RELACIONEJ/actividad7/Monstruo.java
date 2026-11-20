package RELACIONEJ.actividad7;

public class Monstruo {
    // aqui hacemos esto porque los atributos tienen que ser privados
    private String nombre;
    private int vida;
    private int ataque;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear un monstruo vacio
    public Monstruo() {
        this.nombre = "";
        this.vida = 100;
        this.ataque = 10;
    }

    // esto sirve para crear el monstruo con sus valores iniciales
    public Monstruo(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de otro monstruo
    public Monstruo(Monstruo copia) {
        this.nombre = copia.getNombre();
        this.vida = copia.getVida();
        this.ataque = copia.getAtaque();
    }

    // aqui creamos los set y los get correspondientes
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
        // aqui hacemos esto para que la vida no baje de cero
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

    // esto sirve para mostrar la informacion del monstruo
    public void mostrarInfo() {
        System.out.println("Monstruo: " + this.getNombre() + " | Vida: " + this.getVida() + " | Ataque: " + this.getAtaque());
    }

    // esto sirve para restarle vida al recibir dano
    public void recibirDano(int cantidad) {
        int nuevaVida = this.getVida() - cantidad;
        this.setVida(nuevaVida);
        System.out.println(this.getNombre() + " ha recibido " + cantidad + " de dano. Vida restante: " + this.getVida());
    }

    // esto sirve para comprobar si el monstruo sigue vivo
    public boolean estaVivo() {
        return this.getVida() > 0;
    }
}
