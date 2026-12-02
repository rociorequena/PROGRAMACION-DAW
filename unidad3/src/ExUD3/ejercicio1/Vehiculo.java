package ExUD3.ejercicio1;

public class Vehiculo {
    // creamos los atributos en privado del vehiculo
    private String codVehiculo;
    private String matricula;
    private String modelo;

    // ponemos aqui la clase Cliente porque accedemos a ella desde Vehiculo (relacion 1:N)
    private Cliente cliente;

    // ponemos aqui la clase Poliza porque accedemos a ella desde Vehiculo (relacion 1:N)
    private Poliza poliza;

    // creamos los 3 tipos de constructores
    // constructor por defecto para crear un vehiculo vacio
    public Vehiculo() {
    }

    // constructor por parametros que se encarga de guardar todos los datos y los objetos relacionados
    public Vehiculo(String codVehiculo, String matricula, String modelo, Cliente cliente, Poliza poliza) {
        this.codVehiculo = codVehiculo;
        this.matricula = matricula;
        this.modelo = modelo;
        this.cliente = cliente;
        this.poliza = poliza;
    }

    // constructor por copia que se encarga de duplicar el vehiculo
    public Vehiculo(Vehiculo copia) {
        this.codVehiculo = copia.getCodVehiculo();
        this.matricula = copia.getMatricula();
        this.modelo = copia.getModelo();
        // hacemos un if para comprobar que cliente no sea nulo antes de copiarlo y que no de error
        if (copia.getCliente() != null) {
            this.cliente = new Cliente(copia.getCliente());
        }
        // hacemos otro if para comprobar que poliza no sea nula antes de copiarla
        if (copia.getPoliza() != null) {
            this.poliza = new Poliza(copia.getPoliza());
        }
    }

    // creamos los get y los set
    public String getCodVehiculo() {
        return this.codVehiculo;
    }

    public void setCodVehiculo(String codVehiculo) {
        this.codVehiculo = codVehiculo;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Poliza getPoliza() {
        return this.poliza;
    }

    public void setPoliza(Poliza poliza) {
        this.poliza = poliza;
    }

    // esta funcion se encarga de mostrar los datos del vehiculo y tambien su cliente y poliza si tiene
    public void imprimeVehiculo() {
        System.out.println("--- Vehiculo ---");
        // hacemos un if para cada dato para que si es nulo no se imprima
        if (this.getCodVehiculo() != null) {
            System.out.println("Codigo vehiculo: " + this.getCodVehiculo());
        }
        if (this.getMatricula() != null) {
            System.out.println("Matricula: " + this.getMatricula());
        }
        if (this.getModelo() != null) {
            System.out.println("Modelo: " + this.getModelo());
        }
        // hacemos un if por si el vehiculo tiene un cliente asignado, llamamos a imprimeCliente
        if (this.getCliente() != null) {
            this.getCliente().imprimeCliente();
        }
        // hacemos un if por si el vehiculo tiene una poliza asignada, llamamos a imprimePoliza
        if (this.getPoliza() != null) {
            this.getPoliza().imprimePoliza();
        }
    }
}
