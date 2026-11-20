package RELACIONEJ.actividad3;

public class Producto {
    // aqui hacemos esto porque los atributos deben estar bien encapsulados
    private String codigo;
    private String descripcion;
    private String color;
    private double costo;
    // aqui hacemos esto porque la relacion entre Producto y Fabrica es 1 a 1
    // y como dijo el profesor, en las 1:1 metemos el objeto en una de las dos entidades
    private Fabrica fabrica;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear un producto vacio
    public Producto() {
        this.codigo = "";
        this.descripcion = "";
        this.color = "";
        this.costo = 0.0;
        this.fabrica = null;
    }

    // esto sirve para crear el producto asignandole su fabrica asociada
    public Producto(String codigo, String descripcion, String color, double costo, Fabrica fabrica) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.color = color;
        this.costo = costo;
        this.fabrica = fabrica;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para clonar un producto manteniendo su fabrica vinculada
    public Producto(Producto copia) {
        this.codigo = copia.getCodigo();
        this.descripcion = copia.getDescripcion();
        this.color = copia.getColor();
        this.costo = copia.getCosto();
        if (copia.getFabrica() != null) {
            this.fabrica = new Fabrica(copia.getFabrica());
        } else {
            this.fabrica = null;
        }
    }

    // aqui creamos los set y los get correspondientes
    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getCosto() {
        return this.costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Fabrica getFabrica() {
        return this.fabrica;
    }

    public void setFabrica(Fabrica fabrica) {
        this.fabrica = fabrica;
    }

    // esto sirve para mostrar el producto junto con la fabrica que lo hace
    public void imprimeProducto() {
        System.out.println("Producto {Codigo: " + this.getCodigo() + ", Descripcion: " + this.getDescripcion() + 
                           ", Color: " + this.getColor() + ", Costo: " + this.getCosto() + "}");
        if (this.getFabrica() != null) {
            System.out.print("  Fabricado por: ");
            this.getFabrica().imprimeFabrica();
        }
    }
}
