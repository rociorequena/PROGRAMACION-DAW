package ExUD3.ejercicio1;

public class Poliza {
    // creamos los atributos en privado para guardar los datos de la poliza
    private String codPoliza;
    private double precio;
    private String caracteristicas;

    // creamos los 3 tipos de constructores
    // constructor por defecto para crear una poliza vacia
    public Poliza() {
    }

    // constructor por parametros que se encarga de darle valor a los atributos al crear el objeto
    public Poliza(String codPoliza, double precio, String caracteristicas) {
        this.codPoliza = codPoliza;
        this.precio = precio;
        this.caracteristicas = caracteristicas;
    }

    // constructor por copia que se encarga de crear otra poliza con los mismos valores
    public Poliza(Poliza copia) {
        this.codPoliza = copia.getCodPoliza();
        this.precio = copia.getPrecio();
        this.caracteristicas = copia.getCaracteristicas();
    }

    // creamos los get y los set para consultar y modificar cada atributo
    public String getCodPoliza() {
        return this.codPoliza;
    }

    public void setCodPoliza(String codPoliza) {
        this.codPoliza = codPoliza;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCaracteristicas() {
        return this.caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    // esta funcion se encarga de mostrar los datos de la poliza sin imprimir campos vacios
    public void imprimePoliza() {
        System.out.println("--- Poliza ---");
        // hacemos un if para cada dato por si alguno es nulo o 0 no mostrarlo
        if (this.getCodPoliza() != null) {
            System.out.println("Codigo poliza: " + this.getCodPoliza());
        }
        if (this.getPrecio() != 0) {
            System.out.println("Precio: " + this.getPrecio() + " euros");
        }
        if (this.getCaracteristicas() != null) {
            System.out.println("Caracteristicas: " + this.getCaracteristicas());
        }
    }
}
