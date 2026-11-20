package ACTIVIDADES.actividad4;

public class Categoria {
    // aqui hacemos esto porque los atributos deben ser privados por el encapsulamiento
    private int codigo;
    private String nombre;

    // esto sirve para crear una categoria vacia por defecto
    public Categoria() {
    }

    // esto sirve para crear la categoria con su codigo y nombre
    public Categoria(int codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    // esto sirve para duplicar una categoria
    public Categoria(Categoria copia) {
        this.codigo = copia.getCodigo();
        this.nombre = copia.getNombre();
    }

    // aqui creamos los set y los get correspondientes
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

    // esto sirve para imprimir por pantalla la categoria
    public void imprimeCategoria() {
        System.out.println("Categoría: " + this.getNombre() + " (Código: " + this.getCodigo() + ")");
    }
}
