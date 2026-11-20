package ACTIVIDADES.actividad4;

public class ProveedorSuministraPieza {
    // aqui hacemos esto porque en una relacion N:M como Suministra guardamos los dos objetos relacionados
    private Proveedor proveedor;
    private Pieza pieza;

    // aqui hacemos esto porque son los atributos propios de la relacion N:M segun el diagrama
    private String fechaHora;
    private int cantidad;

    // esto sirve para crear un suministro vacio por defecto
    public ProveedorSuministraPieza() {
    }

    // esto sirve para crear el suministro con el proveedor, la pieza, la fecha y la cantidad
    public ProveedorSuministraPieza(Proveedor proveedor, Pieza pieza, String fechaHora, int cantidad) {
        this.proveedor = proveedor;
        this.pieza = pieza;
        this.fechaHora = fechaHora;
        this.cantidad = cantidad;
    }

    // esto sirve para duplicar un registro de suministro sin compartir memoria
    public ProveedorSuministraPieza(ProveedorSuministraPieza copia) {
        this.fechaHora = copia.getFechaHora();
        this.cantidad = copia.getCantidad();
        if (copia.getProveedor() != null) {
            this.proveedor = new Proveedor(copia.getProveedor());
        }
        if (copia.getPieza() != null) {
            this.pieza = new Pieza(copia.getPieza());
        }
    }

    // aqui creamos los set y los get para acceder a los atributos de forma controlada
    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Pieza getPieza() {
        return pieza;
    }

    public void setPieza(Pieza pieza) {
        this.pieza = pieza;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // esto sirve para imprimir por pantalla el registro de suministro completo
    public void imprimeSuministro() {
        System.out.println("================ REGISTRO DE SUMINISTRO ================");
        System.out.println("Fecha y Hora: " + this.getFechaHora());
        System.out.println("Cantidad suministrada: " + this.getCantidad() + " unidades");
        if (this.getProveedor() != null) {
            System.out.print("Proveedor: ");
            this.getProveedor().imprimeProveedor();
        }
        if (this.getPieza() != null) {
            System.out.println("Pieza suministrada:");
            this.getPieza().imprimePieza();
        }
        System.out.println("========================================================");
    }
}
