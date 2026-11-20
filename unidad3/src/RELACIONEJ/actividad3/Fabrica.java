package RELACIONEJ.actividad3;

public class Fabrica {
    // aqui hacemos esto porque los atributos tienen que ser privados para proteger la clase
    private String cuit;
    private String nombre;
    private int cantEmp;
    private String gerente;
    private String pais;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una fabrica vacia
    public Fabrica() {
        this.cuit = "";
        this.nombre = "";
        this.cantEmp = 0;
        this.gerente = "";
        this.pais = "";
    }

    // esto sirve para crear una fabrica con los datos del diagrama E-R
    public Fabrica(String cuit, String nombre, int cantEmp, String gerente, String pais) {
        this.cuit = cuit;
        this.nombre = nombre;
        this.cantEmp = cantEmp;
        this.gerente = gerente;
        this.pais = pais;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para copiar los datos de otra fabrica
    public Fabrica(Fabrica copia) {
        this.cuit = copia.getCuit();
        this.nombre = copia.getNombre();
        this.cantEmp = copia.getCantEmp();
        this.gerente = copia.getGerente();
        this.pais = copia.getPais();
    }

    // aqui creamos los set y los get para acceder a los datos sin tocarlos a saco
    public String getCuit() {
        return this.cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantEmp() {
        return this.cantEmp;
    }

    public void setCantEmp(int cantEmp) {
        this.cantEmp = cantEmp;
    }

    public String getGerente() {
        return this.gerente;
    }

    public void setGerente(String gerente) {
        this.gerente = gerente;
    }

    public String getPais() {
        return this.pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    // esto sirve para imprimir los datos de la fabrica
    public void imprimeFabrica() {
        System.out.println("Fabrica [CUIT: " + this.getCuit() + ", Nombre: " + this.getNombre() + 
                           ", Cantidad Empleados: " + this.getCantEmp() + ", Gerente: " + this.getGerente() + 
                           ", Pais: " + this.getPais() + "]");
    }
}
