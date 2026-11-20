package ACTIVIDADES.actividad2;

public class Persona {
    // aqui hacemos esto porque el profesor dijo que acceder directo tipo persona.nombre=... es suspenso automatico
    private String cedula;
    private String nombre;
    private String apellido;
    private char genero;

    // aqui hacemos esto porque una persona tiene como atributos objetos de las clases Fecha y Ciudad
    private Fecha fechaNacimiento;
    private Ciudad ciudadNacimiento;
    private Ciudad ciudadResidencia;

    // esto sirve para crear una persona vacia y rellenarla con los set
    public Persona() {
    }

    // esto sirve para crear la persona solo con los datos de texto
    public Persona(String cedula, String nombre, String apellido, char genero) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
    }

    // esto sirve para crear la persona pasandole todos los datos y objetos de golpe
    public Persona(String cedula, String nombre, String apellido, char genero, 
                   Fecha fechaNacimiento, Ciudad ciudadNacimiento, Ciudad ciudadResidencia) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
        this.ciudadNacimiento = ciudadNacimiento;
        this.ciudadResidencia = ciudadResidencia;
    }

    // esto sirve para duplicar una persona creando copias independientes de su fecha y ciudades
    public Persona(Persona copia) {
        this.cedula = copia.getCedula();
        this.nombre = copia.getNombre();
        this.apellido = copia.getApellido();
        this.genero = copia.getGenero();
        if (copia.getFechaNacimiento() != null) {
            this.fechaNacimiento = new Fecha(copia.getFechaNacimiento());
        }
        if (copia.getCiudadNacimiento() != null) {
            this.ciudadNacimiento = new Ciudad(copia.getCiudadNacimiento());
        }
        if (copia.getCiudadResidencia() != null) {
            this.ciudadResidencia = new Ciudad(copia.getCiudadResidencia());
        }
    }

    // aqui creamos los set y los get correspondientes
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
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

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public Fecha getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Fecha fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Ciudad getCiudadNacimiento() {
        return ciudadNacimiento;
    }

    public void setCiudadNacimiento(Ciudad ciudadNacimiento) {
        this.ciudadNacimiento = ciudadNacimiento;
    }

    public Ciudad getCiudadResidencia() {
        return ciudadResidencia;
    }

    public void setCiudadResidencia(Ciudad ciudadResidencia) {
        this.ciudadResidencia = ciudadResidencia;
    }

    // esto sirve para imprimir por pantalla la persona con su fecha y ciudades
    public void imprimePersona() {
        System.out.println("----------------------------------------");
        System.out.println("Cédula: " + this.getCedula());
        System.out.println("Nombre: " + this.getNombre() + " " + this.getApellido());
        System.out.println("Género: " + this.getGenero());

        if (this.getFechaNacimiento() != null) {
            System.out.print("Fecha de nacimiento: ");
            this.getFechaNacimiento().imprimeFecha();
        }

        if (this.getCiudadNacimiento() != null) {
            System.out.print("Ciudad de nacimiento: ");
            this.getCiudadNacimiento().imprimeCiudad();
        }

        if (this.getCiudadResidencia() != null) {
            System.out.print("Ciudad de residencia: ");
            this.getCiudadResidencia().imprimeCiudad();
        }
        System.out.println("----------------------------------------");
    }
}
