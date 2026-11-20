package RELACIONEJ.actividad3;

public class Cliente {
    // aqui hacemos esto porque los atributos tienen que ser privados para proteger los datos
    private String codigo;
    private String nombre;
    private String ciudad;
    private String dni;
    private String fechaNac;
    // aqui hacemos esto porque Cliente tiene cardinalidad N en la relacion compra con Sucursal
    // y como Sucursal tiene 1, metemos aqui el objeto Sucursal y el atributo descuento
    private Sucursal sucursal;
    private double descuento;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear un cliente vacio
    public Cliente() {
        this.codigo = "";
        this.nombre = "";
        this.ciudad = "";
        this.dni = "";
        this.fechaNac = "";
        this.sucursal = null;
        this.descuento = 0.0;
    }

    // esto sirve para crear el cliente con todos sus datos y su sucursal de compra
    public Cliente(String codigo, String nombre, String ciudad, String dni, String fechaNac, Sucursal sucursal,
            double descuento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.dni = dni;
        this.fechaNac = fechaNac;
        this.sucursal = sucursal;
        this.descuento = descuento;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de otro cliente de forma segura
    public Cliente(Cliente copia) {
        this.codigo = copia.getCodigo();
        this.nombre = copia.getNombre();
        this.ciudad = copia.getCiudad();
        this.dni = copia.getDni();
        this.fechaNac = copia.getFechaNac();
        if (copia.getSucursal() != null) {
            this.sucursal = new Sucursal(copia.getSucursal());
        } else {
            this.sucursal = null;
        }
        this.descuento = copia.getDescuento();
    }

    // aqui creamos los set y los get porque el profesor pide que los accesos sean controlados
    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDni() {
        return this.dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getFechaNac() {
        return this.fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    public Sucursal getSucursal() {
        return this.sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public double getDescuento() {
        return this.descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    // esto sirve para imprimir por consola todos los datos del cliente
    public void imprimeCliente() {
        System.out.println("Cliente [Codigo: " + this.getCodigo() + ", Nombre: " + this.getNombre() + 
                           ", DNI: " + this.getDni() + ", Ciudad: " + this.getCiudad() + 
                           ", Fecha Nacimiento: " + this.getFechaNac() + "]");
        if (this.getSucursal() != null) {
            System.out.println("  Compra en sucursal nº " + this.getSucursal().getNumero() + 
                               " con descuento de " + this.getDescuento() + "%");
        }
    }
}
