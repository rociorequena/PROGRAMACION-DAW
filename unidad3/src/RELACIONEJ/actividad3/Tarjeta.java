package RELACIONEJ.actividad3;

public class Tarjeta {
    // aqui hacemos esto porque los atributos deben estar bien encapsulados
    private String numero;
    private String nombre;
    private String codigo;
    private String fechaVenc;
    // aqui hacemos esto porque la relacion Cliente (1,1) - utiliza - (1,n) Tarjeta es 1 a N
    // como Tarjeta tiene la N, lleva dentro el objeto de la entidad que tiene 1 (Cliente)
    private Cliente cliente;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una tarjeta vacia
    public Tarjeta() {
        this.numero = "";
        this.nombre = "";
        this.codigo = "";
        this.fechaVenc = "";
        this.cliente = null;
    }

    // esto sirve para crear la tarjeta vinculandola directamente con su titular (cliente)
    public Tarjeta(String numero, String nombre, String codigo, String fechaVenc, Cliente cliente) {
        this.numero = numero;
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaVenc = fechaVenc;
        this.cliente = cliente;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar los datos de una tarjeta sin alterar la original
    public Tarjeta(Tarjeta copia) {
        this.numero = copia.getNumero();
        this.nombre = copia.getNombre();
        this.codigo = copia.getCodigo();
        this.fechaVenc = copia.getFechaVenc();
        if (copia.getCliente() != null) {
            this.cliente = new Cliente(copia.getCliente());
        } else {
            this.cliente = null;
        }
    }

    // aqui creamos los set y los get para poder leer y modificar los datos
    public String getNumero() {
        return this.numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFechaVenc() {
        return this.fechaVenc;
    }

    public void setFechaVenc(String fechaVenc) {
        this.fechaVenc = fechaVenc;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // esto sirve para mostrar la tarjeta y el cliente al que pertenece
    public void imprimeTarjeta() {
        System.out.println("Tarjeta Numero: " + this.getNumero() + ", Titular: " + this.getNombre() + 
                           ", Codigo: " + this.getCodigo() + ", Vence: " + this.getFechaVenc());
        if (this.getCliente() != null) {
            System.out.print("  Pertenece a  ");
            this.getCliente().imprimeCliente();
        }
    }
}
