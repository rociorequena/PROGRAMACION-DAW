package RELACIONEJ.actividad8;

public class Persona {
    // atributos privados
    private String nombre;
    private int edad;
    private String telefono;
    private String poblacion;

    // creamos una persona vacía sin nada
    public Persona() {
        this.nombre = "";
        this.edad = 0;
        this.telefono = "";
        this.poblacion = "";
    }

    // esto sirve para crear una persona con todos sus datos directamente
    public Persona(String nombre, int edad, String telefono, String poblacion) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.poblacion = poblacion;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de una persona de forma independiente
    public Persona(Persona copia) {
        this.nombre = copia.getNombre();
        this.edad = copia.getEdad();
        this.telefono = copia.getTelefono();
        this.poblacion = copia.getPoblacion();
    }

    // aqui creamos los set y los get usando this para no acceder directo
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

    // esto sirve para mostrar la ficha de la persona por consola
    public void imprimePersona() {
        System.out.println("Persona [Nombre: " + this.getNombre() + ", Edad: " + this.getEdad() + 
                           ", Telefono: " + this.getTelefono() + ", Poblacion: " + this.getPoblacion() + "]");
    }
}
