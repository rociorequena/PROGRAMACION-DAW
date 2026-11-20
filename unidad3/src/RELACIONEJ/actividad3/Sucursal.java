package RELACIONEJ.actividad3;

public class Sucursal {
    // aqui hacemos esto porque los atributos tienen que ser privados para respetar
    // la encapsulacion
    private int numero;
    private String domicilio;
    private String ciudad;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una sucursal vacia
    public Sucursal() {
        this.numero = 0;
        this.domicilio = "";
        this.ciudad = "";
    }

    // esto sirve para crear una sucursal pasandole su numero, domicilio y ciudad
    public Sucursal(int numero, String domicilio, String ciudad) {
        this.numero = numero;
        this.domicilio = domicilio;
        this.ciudad = ciudad;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para crear una copia exacta de otra sucursal
    public Sucursal(Sucursal copia) {
        this.numero = copia.getNumero();
        this.domicilio = copia.getDomicilio();
        this.ciudad = copia.getCiudad();
    }

    // aqui creamos los set y los get para acceder a los datos
    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDomicilio() {
        return this.domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    // esto sirve para imprimir los datos de la sucursal por consola
    public void imprimeSucursal() {
        System.out.println("Sucursal [Numero: " + this.getNumero() + ", Domicilio: " + this.getDomicilio() +
                ", Ciudad: " + this.getCiudad() + "]");
    }
}
