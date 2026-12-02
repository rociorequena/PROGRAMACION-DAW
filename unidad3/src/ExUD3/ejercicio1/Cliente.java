package ExUD3.ejercicio1;

public class Cliente {
    // creamos los atributos en privado para guardar los datos del cliente
    private String codCliente;
    private String dni;
    private String nombre;
    private String apellidos;
    private int edad;
    private String direccion;

    // creamos los 3 tipos de constructores
    // constructor por defecto para crear un cliente vacio
    public Cliente() {
    }

    // constructor por parametros que se encarga de rellenar todos los atributos de golpe
    public Cliente(String codCliente, String dni, String nombre, String apellidos, int edad, String direccion) {
        this.codCliente = codCliente;
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.direccion = direccion;
    }

    // constructor por copia que se encarga de copiar los datos de otro cliente
    public Cliente(Cliente copia) {
        this.codCliente = copia.getCodCliente();
        this.dni = copia.getDni();
        this.nombre = copia.getNombre();
        this.apellidos = copia.getApellidos();
        this.edad = copia.getEdad();
        this.direccion = copia.getDireccion();
    }

    // creamos los get y los set para leer y cambiar los datos del cliente
    public String getCodCliente() {
        return this.codCliente;
    }

    public void setCodCliente(String codCliente) {
        this.codCliente = codCliente;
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

    public String getApellidos() {
        return this.apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // esta funcion se encarga de mostrar por pantalla solo los datos del cliente que no son nulos
    public void imprimeCliente() {
        System.out.println("^^^ Cliente ^^^");
        // hacemos un if para cada atributo para que si esta vacio o es nulo no salga por pantalla
        if (this.getCodCliente() != null) {
            System.out.println("Código cliente: " + this.getCodCliente());
        }
        if (this.getDni() != null) {
            System.out.println("DNI: " + this.getDni());
        }
        if (this.getNombre() != null) {
            System.out.println("Nombre: " + this.getNombre());
        }
        if (this.getApellidos() != null) {
            System.out.println("Apellidos: " + this.getApellidos());
        }
        // en la edad comprobamos que no sea 0 porque los int no pueden ser null
        if (this.getEdad() != 0) {
            System.out.println("Edad: " + this.getEdad());
        }
        if (this.getDireccion() != null) {
            System.out.println("Dirección: " + this.getDireccion());
        }
    }
}
