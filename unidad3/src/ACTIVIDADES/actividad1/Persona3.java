package ACTIVIDADES.actividad1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Persona3 {
    // aqui hacemos esto porque los atributos de la persona deben ser privados
    private String nombre;
    private String DNI;
    // aqui hacemos esto porque usamos LocalDate para las fechas como nos enseno Domingo
    private LocalDate fechaNacimiento;
    private String direccion;
    private char genero;
    private boolean soltero_casado;

    // esto sirve para crear una persona vacia por defecto
    public Persona3() {
    }

    // esto sirve para inicializar la persona con sus datos basicos
    public Persona3(String nombre, String fecha, String direccion, char genero, boolean estado) {
        // aqui hacemos esto porque la fecha viene como texto y hay que parsearla al patron dd/MM/yyyy
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.fechaNacimiento = LocalDate.parse(fecha, fmt);
        this.nombre = nombre;
        this.direccion = direccion;
        this.genero = genero;
        this.soltero_casado = estado;
    }

    // esto sirve para crear una copia de otra persona sin compartir memoria
    public Persona3(Persona3 objeto) {
        this.nombre = objeto.getNombre();
        this.DNI = objeto.getDNI();
        this.direccion = objeto.getDireccion();
        this.fechaNacimiento = objeto.getFechaNacimiento();
        this.genero = objeto.getGenero();
        this.soltero_casado = objeto.getSoltero_casado();
    }

    // aqui creamos los set y los get para acceder a los atributos privados
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public boolean getSoltero_casado() {
        return soltero_casado;
    }

    public void setSoltero_casado(boolean soltero_casado) {
        this.soltero_casado = soltero_casado;
    }
}
