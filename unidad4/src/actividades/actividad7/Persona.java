package actividades.actividad7;

public class Persona {
    // Atributos privados para encapsular los datos de la persona
    private String nombre;
    private int edad;
    private String telefono;
    private String poblacion;

    // Constructor por defecto que crea una persona vacia
    public Persona() {
        this.nombre = "";
        this.edad = 0;
        this.telefono = "";
        this.poblacion = "";
    }

    // Constructor por parametros con todos los datos
    public Persona(String nombre, int edad, String telefono, String poblacion) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.poblacion = poblacion;
    }

    // Constructor por copia que duplica una persona existente
    public Persona(Persona copia) {
        this.nombre = copia.getNombre();
        this.edad = copia.getEdad();
        this.telefono = copia.getTelefono();
        this.poblacion = copia.getPoblacion();
    }

    // Metodos get y set para consultar y modificar los atributos
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPoblacion() {
        return this.poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    // Rellena un texto con espacios hasta el ancho indicado para cuadrar la tabla
    private String rellenarEspacios(String texto, int ancho) {
        while (texto.length() < ancho) {
            texto = texto + " ";
        }
        return texto;
    }

    // Imprime los datos de la persona en una fila de la tabla
    public void mostrarFilaTabla() {
        System.out.println("| " + rellenarEspacios(this.getNombre(), 15)
                + " | " + rellenarEspacios("" + this.getEdad(), 6)
                + " | " + rellenarEspacios(this.getTelefono(), 15)
                + " | " + rellenarEspacios(this.getPoblacion(), 15) + " |");
    }
}
