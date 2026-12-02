package ExUD3.ejercicio1;

public class Siniestro {
    // creamos los atributos en privado del siniestro
    // los motivos del accidente los pongo como boolean (true o false)
    private String codSiniestro;
    private boolean colisionMultiple;
    private boolean adelantamientoIndebido;
    private boolean excesoVelocidad;

    // ponemos aqui la fecha de la relacion ocurre y la clase Vehiculo porque accedemos a ella (relacion 1:1)
    private String fecha;
    private Vehiculo vehiculo;

    // creamos los 3 tipos de constructores
    // constructor por defecto para crear un siniestro vacio
    public Siniestro() {
    }

    // constructor por parametros que se encarga de inicializar todos los datos del siniestro
    public Siniestro(String codSiniestro, boolean colisionMultiple, boolean adelantamientoIndebido,
            boolean excesoVelocidad, String fecha, Vehiculo vehiculo) {
        this.codSiniestro = codSiniestro;
        this.colisionMultiple = colisionMultiple;
        this.adelantamientoIndebido = adelantamientoIndebido;
        this.excesoVelocidad = excesoVelocidad;
        this.fecha = fecha;
        this.vehiculo = vehiculo;
    }

    // constructor por copia que se encarga de copiar otro siniestro
    public Siniestro(Siniestro copia) {
        this.codSiniestro = copia.getCodSiniestro();
        this.colisionMultiple = copia.getColisionMultiple();
        this.adelantamientoIndebido = copia.getAdelantamientoIndebido();
        this.excesoVelocidad = copia.getExcesoVelocidad();
        this.fecha = copia.getFecha();
        // hacemos un if para comprobar que el vehiculo no sea nulo antes de hacer la copia
        if (copia.getVehiculo() != null) {
            this.vehiculo = new Vehiculo(copia.getVehiculo());
        }
    }

    // creamos los get y los set
    public String getCodSiniestro() {
        return this.codSiniestro;
    }

    public void setCodSiniestro(String codSiniestro) {
        this.codSiniestro = codSiniestro;
    }

    public boolean getColisionMultiple() {
        return this.colisionMultiple;
    }

    public void setColisionMultiple(boolean colisionMultiple) {
        this.colisionMultiple = colisionMultiple;
    }

    public boolean getAdelantamientoIndebido() {
        return this.adelantamientoIndebido;
    }

    public void setAdelantamientoIndebido(boolean adelantamientoIndebido) {
        this.adelantamientoIndebido = adelantamientoIndebido;
    }

    public boolean getExcesoVelocidad() {
        return this.excesoVelocidad;
    }

    public void setExcesoVelocidad(boolean excesoVelocidad) {
        this.excesoVelocidad = excesoVelocidad;
    }

    public String getFecha() {
        return this.fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Vehiculo getVehiculo() {
        return this.vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    // esta funcion se encarga de mostrar los datos del siniestro que tienen valor y su vehiculo
    public void imprimeSiniestro() {
        System.out.println("--- Siniestro ---");
        // hacemos un if para cada campo para no sacar nada si esta nulo
        if (this.getCodSiniestro() != null) {
            System.out.println("Codigo siniestro: " + this.getCodSiniestro());
        }
        if (this.getFecha() != null) {
            System.out.println("Fecha: " + this.getFecha());
        }
        // hacemos un if para cada motivo para mostrar solo los que sean true
        if (this.getColisionMultiple()) {
            System.out.println("Colision multiple: Si");
        }
        if (this.getAdelantamientoIndebido()) {
            System.out.println("Adelantamiento indebido: Si");
        }
        if (this.getExcesoVelocidad()) {
            System.out.println("Exceso de velocidad: Si");
        }
        // hacemos un if para comprobar si tiene un vehiculo asociado y asi imprimir tambien sus datos
        if (this.getVehiculo() != null) {
            this.getVehiculo().imprimeVehiculo();
        }
    }
}
