package RELACIONEJ.actividad3;

public class Vende {
    // aqui hacemos esto porque 'vende' es una relacion N:M segun el diagrama E-R
    // contiene el atributo propio de la relacion ('precioVenta') y los objetos de Sucursal y Producto
    private Sucursal sucursal;
    private Producto producto;
    private double precioVenta;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una venta vacia
    public Vende() {
        this.sucursal = null;
        this.producto = null;
        this.precioVenta = 0.0;
    }

    // esto sirve para registrar la venta de un producto en una sucursal con su precio fijado
    public Vende(Sucursal sucursal, Producto producto, double precioVenta) {
        this.sucursal = sucursal;
        this.producto = producto;
        this.precioVenta = precioVenta;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para duplicar una venta realizada
    public Vende(Vende copia) {
        if (copia.getSucursal() != null) {
            this.sucursal = new Sucursal(copia.getSucursal());
        } else {
            this.sucursal = null;
        }
        if (copia.getProducto() != null) {
            this.producto = new Producto(copia.getProducto());
        } else {
            this.producto = null;
        }
        this.precioVenta = copia.getPrecioVenta();
    }

    // aqui creamos los set y los get para acceder a los datos de la venta de forma controlada
    public Sucursal getSucursal() {
        return this.sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public double getPrecioVenta() {
        return this.precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    // esto sirve para imprimir los detalles de la venta por consola
    public void imprimeVenta() {
        System.out.println("--- Relacion N:M Vende ---");
        System.out.println("Precio de venta fijado: " + this.getPrecioVenta() + " €");
        if (this.getSucursal() != null) {
            System.out.print("En sucursal: ");
            this.getSucursal().imprimeSucursal();
        }
        if (this.getProducto() != null) {
            System.out.print("Producto vendido: ");
            this.getProducto().imprimeProducto();
        }
    }
}
