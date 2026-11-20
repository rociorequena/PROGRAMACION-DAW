package RELACIONEJ.actividad3;

public class Trabaja {
    // aqui hacemos esto porque es una relacion N:M segun el diagrama E-R
    // el profesor dijo que solo las N:M se convierten en clase propia
    // y contiene los atributos de la relacion ('horario' y 'dia') junto a los dos objetos relacionados
    private Empleado empleado;
    private Sucursal sucursal;
    private String horario;
    private String dia;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una asignacion vacia
    public Trabaja() {
        this.empleado = null;
        this.sucursal = null;
        this.horario = "";
        this.dia = "";
    }

    // esto sirve para crear la asignacion de trabajo de un empleado en una sucursal concreta
    public Trabaja(Empleado empleado, Sucursal sucursal, String horario, String dia) {
        this.empleado = empleado;
        this.sucursal = sucursal;
        this.horario = horario;
        this.dia = dia;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar la relacion de trabajo
    public Trabaja(Trabaja copia) {
        if (copia.getEmpleado() != null) {
            this.empleado = new Empleado(copia.getEmpleado());
        } else {
            this.empleado = null;
        }
        if (copia.getSucursal() != null) {
            this.sucursal = new Sucursal(copia.getSucursal());
        } else {
            this.sucursal = null;
        }
        this.horario = copia.getHorario();
        this.dia = copia.getDia();
    }

    // aqui creamos los set y los get para acceder a los datos de la relacion
    public Empleado getEmpleado() {
        return this.empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Sucursal getSucursal() {
        return this.sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public String getHorario() {
        return this.horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getDia() {
        return this.dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    // esto sirve para mostrar por pantalla el turno de trabajo con el empleado y la sucursal
    public void imprimeTrabajo() {
        System.out.println("--- Relacion N:M Trabaja ---");
        System.out.println("Dia: " + this.getDia() + " | Horario: " + this.getHorario());
        if (this.getEmpleado() != null) {
            System.out.print("Empleado: ");
            this.getEmpleado().imprimeEmpleado();
        }
        if (this.getSucursal() != null) {
            System.out.print("Sucursal: ");
            this.getSucursal().imprimeSucursal();
        }
    }
}
