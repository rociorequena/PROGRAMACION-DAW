package ACTIVIDADES.actividad4;

public class Pieza {
    // aqui hacemos esto porque los atributos van en private por encapsulacion
    private int codigo;
    private String nombre;
    private String color;
    private double precio;
    // aqui hacemos esto porque en el diagrama E-R la pieza 'Pertenece' a una categoria (N a 1)
    private Categoria categoria;

    // esto sirve para crear una pieza vacia por defecto
    public Pieza() {
    }

    // esto sirve para crear la pieza con sus datos basicos
    public Pieza(int codigo, String nombre, String color, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.color = color;
        this.precio = precio;
    }

    // esto sirve para crear la pieza asignandole directamente su categoria asociada
    public Pieza(int codigo, String nombre, String color, double precio, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.color = color;
        this.precio = precio;
        this.categoria = categoria;
    }

    // esto sirve para duplicar una pieza creando una copia independiente de su categoria
    public Pieza(Pieza copia) {
        this.codigo = copia.getCodigo();
        this.nombre = copia.getNombre();
        this.color = copia.getColor();
        this.precio = copia.getPrecio();
        if (copia.getCategoria() != null) {
            this.categoria = new Categoria(copia.getCategoria());
        }
    }

    // aqui creamos los set y los get para acceder a los datos de forma segura
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // esto sirve para mostrar la ficha de la pieza y la categoria a la que pertenece
    public void imprimePieza() {
        System.out.println("Pieza [Código: " + this.getCodigo() + "] " + this.getNombre() + " - Color: " + this.getColor() + " - Precio: " + this.getPrecio() + "€");
        if (this.getCategoria() != null) {
            System.out.print("  Pertenece a: ");
            this.getCategoria().imprimeCategoria();
        }
    }
}
