package RELACIONEJ.actividad3;

public class Empleado {
    // aqui hacemos esto porque los atributos van en private segun las normas de clase
    private String legajo;
    private String dni;
    private String nombre;
    private String calle;
    private int numeroCalle;
    private String ciudad;
    private String telefonos;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear un empleado vacio
    public Empleado() {
        this.legajo = "";
        this.dni = "";
        this.nombre = "";
        this.calle = "";
        this.numeroCalle = 0;
        this.ciudad = "";
        this.telefonos = "";
    }

    // esto sirve para crear un empleado con todos sus datos personales y de contacto
    public Empleado(String legajo, String dni, String nombre, String calle, int numeroCalle, String ciudad,
            String telefonos) {
        this.legajo = legajo;
        this.dni = dni;
        this.nombre = nombre;
        this.calle = calle;
        this.numeroCalle = numeroCalle;
        this.ciudad = ciudad;
        this.telefonos = telefonos;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de otro empleado
    public Empleado(Empleado copia) {
        this.legajo = copia.getLegajo();
        this.dni = copia.getDni();
        this.nombre = copia.getNombre();
        this.calle = copia.getCalle();
        this.numeroCalle = copia.getNumeroCalle();
        this.ciudad = copia.getCiudad();
        this.telefonos = copia.getTelefonos();
    }

    // aqui creamos los set y los get para acceder y modificar cada campo de forma segura
    public String getLegajo() {
        return this.legajo;
    }

    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }

    public String getDni() {
        return this.dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCalle() {
        return this.calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumeroCalle() {
        return this.numeroCalle;
    }

    public void setNumeroCalle(int numeroCalle) {
        this.numeroCalle = numeroCalle;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getTelefonos() {
        return this.telefonos;
    }

    public void setTelefonos(String telefonos) {
        this.telefonos = telefonos;
    }

    // esto sirve para mostrar la ficha del empleado por pantalla
    public void imprimeEmpleado() {
        System.out.println("Empleado [Legajo: " + this.getLegajo() + ", DNI: " + this.getDni() + 
                           ", Nombre: " + this.getNombre() + ", Domicilio: " + this.getCalle() + " nº " + 
                           this.getNumeroCalle() + " (" + this.getCiudad() + "), Tel: " + this.getTelefonos() + "]");
    }
}
