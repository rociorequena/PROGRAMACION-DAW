package ExUD3.ejercicio2;

public class Hechizo {
    // creamos los atributos en privado del hechizo
    private String nombre;
    private int potencia;

    // creamos el unico constructor con el nombre y el minimo y maximo para calcular la potencia
    public Hechizo(String nombre, int minimo, int maximo) {
        this.nombre = nombre;
        // aqui se encarga de sacar un numero aleatorio entre minimo y maximo para la potencia
        this.potencia = (int) (Math.random() * (maximo - minimo + 1)) + minimo;
    }

    // creamos los get y los set para consultar y cambiar los atributos
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPotencia() {
        return this.potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    // esta funcion se encarga de imprimir los datos del hechizo
    public void imprimeHechizo() {
        // hacemos un if para comprobar que el nombre no sea nulo antes de mostrarlo
        if (this.getNombre() != null) {
            System.out.println("Hechizo: " + this.getNombre() + " (Potencia: " + this.getPotencia() + ")");
        }
    }
}
