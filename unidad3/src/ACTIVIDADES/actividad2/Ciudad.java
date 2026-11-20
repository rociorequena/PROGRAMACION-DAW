package ACTIVIDADES.actividad2;

public class Ciudad {
    // aqui hacemos esto porque los atributos deben ser privados por el encapsulamiento
    private int codigo;
    private String nombre;
    private int indicativo;

    // esto sirve para crear una ciudad vacia por defecto
    public Ciudad() {
    }

    // esto sirve para crear una ciudad pasandole todos sus datos directamente
    public Ciudad(int codigo, String nombre, int indicativo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.indicativo = indicativo;
    }

    // esto sirve para duplicar una ciudad existente sin compartir memoria
    public Ciudad(Ciudad copia) {
        this.codigo = copia.getCodigo();
        this.nombre = copia.getNombre();
        this.indicativo = copia.getIndicativo();
    }

    // aqui creamos los set y los get para poder leer y modificar los datos de forma segura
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

    public int getIndicativo() {
        return indicativo;
    }

    public void setIndicativo(int indicativo) {
        this.indicativo = indicativo;
    }

    // esto sirve para mostrar la informacion de la ciudad por pantalla
    public void imprimeCiudad() {
        System.out.println(this.getNombre() + " (Código: " + this.getCodigo() + ", Indicativo: " + this.getIndicativo() + ")");
    }
}
