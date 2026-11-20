package ACTIVIDADES.actividad4;

public class Proveedor {
    // aqui hacemos esto porque los atributos tienen que ser privados para cumplir con la encapsulacion
    private int codigo;
    private String direccion;
    private String ciudad;
    private String provincia;

    // esto sirve para crear un proveedor vacio por defecto
    public Proveedor() {
    }

    // esto sirve para inicializar el proveedor con todos sus datos
    public Proveedor(int codigo, String direccion, String ciudad, String provincia) {
        this.codigo = codigo;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.provincia = provincia;
    }

    // esto sirve para duplicar un proveedor existente
    public Proveedor(Proveedor copia) {
        this.codigo = copia.getCodigo();
        this.direccion = copia.getDireccion();
        this.ciudad = copia.getCiudad();
        this.provincia = copia.getProvincia();
    }

    // aqui creamos los set y los get correspondientes
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    // esto sirve para imprimir los datos del proveedor por pantalla
    public void imprimeProveedor() {
        System.out.println("Proveedor [Código: " + this.getCodigo() + "] - Dirección: " + this.getDireccion() + " (" + this.getCiudad() + ", " + this.getProvincia() + ")");
    }
}
