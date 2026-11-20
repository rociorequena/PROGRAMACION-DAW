package ACTIVIDADES.actividad3;

public class Persona {
    // aqui hacemos esto porque los atributos tienen que ser privados para respetar la encapsulacion
    private String docId;
    private String nombre;
    private String apellido;
    private String fechaNac;
    private char genero;
    // aqui hacemos esto porque en el diagrama dice que la persona 'tiene 1 Vehiculo'
    private Vehiculo vehiculo;

    // esto sirve para crear una persona vacia por defecto
    public Persona() {
    }

    // esto sirve para crear una persona solo con sus datos personales
    public Persona(String docId, String nombre, String apellido, String fechaNac, char genero) {
        this.docId = docId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNac = fechaNac;
        this.genero = genero;
    }

    // esto sirve para crear una persona pasandole tambien su vehiculo asociado
    public Persona(String docId, String nombre, String apellido, String fechaNac, char genero, Vehiculo vehiculo) {
        this.docId = docId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNac = fechaNac;
        this.genero = genero;
        this.vehiculo = vehiculo;
    }

    // esto sirve para duplicar una persona creando tambien una copia de su vehiculo en RAM
    public Persona(Persona copia) {
        this.docId = copia.getDocId();
        this.nombre = copia.getNombre();
        this.apellido = copia.getApellido();
        this.fechaNac = copia.getFechaNac();
        this.genero = copia.getGenero();

        if (copia.getVehiculo() != null) {
            this.vehiculo = new Vehiculo(copia.getVehiculo());
        }
    }

    // esto sirve para inicializar o cambiar todos los datos de la persona y su vehiculo de golpe como pide el diagrama
    public void crearPersona(String docN, String nombreN, String apellidoN, String fechaNacN, char generoN, Vehiculo vehiculoN) {
        this.docId = docN;
        this.nombre = nombreN;
        this.apellido = apellidoN;
        this.fechaNac = fechaNacN;
        this.genero = generoN;
        this.vehiculo = vehiculoN;
    }

    // aqui creamos los set y los get correspondientes
    public String getDocId() {
        return docId;
    }

    public void setDocId(String docId) {
        this.docId = docId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    // esto sirve para imprimir por pantalla los datos de la persona y su vehiculo
    public void imprimePersona() {
        System.out.println("----------------------------------------");
        System.out.println("Doc. Identidad: " + this.getDocId());
        System.out.println("Nombre completo: " + this.getNombre() + " " + this.getApellido());
        System.out.println("Fecha Nacimiento: " + this.getFechaNac());
        System.out.println("Género: " + this.getGenero());

        if (this.getVehiculo() != null) {
            System.out.println(">> Vehículo asignado:");
            this.getVehiculo().imprimeVehiculo();
        } else {
            System.out.println(">> No tiene vehículo asignado actualmente.");
        }
        System.out.println("----------------------------------------");
    }
}
