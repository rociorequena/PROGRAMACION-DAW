package ACTIVIDADES.actividad3;

public class Vehiculo {
    // aqui hacemos esto porque los atributos van en private por encapsulamiento
    private String marca;
    private String referencia;
    private int modelo; // esto sirve para el anio del modelo
    private String placa;  // matricula
    private String color;
    private int valor;     // precio del coche

    // esto sirve para crear un vehiculo vacio por defecto
    public Vehiculo() {
    }

    // esto sirve para inicializar el vehiculo con todos sus datos directamente
    public Vehiculo(String marca, String referencia, int modelo, String placa, String color, int valor) {
        this.marca = marca;
        this.referencia = referencia;
        this.modelo = modelo;
        this.placa = placa;
        this.color = color;
        this.valor = valor;
    }

    // esto sirve para sacar una copia exacta del vehiculo
    public Vehiculo(Vehiculo copia) {
        this.marca = copia.getMarca();
        this.referencia = copia.getReferencia();
        this.modelo = copia.getModelo();
        this.placa = copia.getPlaca();
        this.color = copia.getColor();
        this.valor = copia.getValor();
    }

    // esto sirve para inicializar o cambiar todos los datos del vehiculo a la vez como pide el diagrama
    public void crearVehiculo(String marcaN, String referenciaN, int modeloN, String placaN, String colorN, int valorN) {
        this.marca = marcaN;
        this.referencia = referenciaN;
        this.modelo = modeloN;
        this.placa = placaN;
        this.color = colorN;
        this.valor = valorN;
    }

    // esto sirve para cambiar el valor del coche como pide el diagrama
    public void cambiarValor(int valorNuevo) {
        this.valor = valorNuevo;
    }

    // esto sirve para calcular el 2% de impuesto sobre el valor del coche
    public double calcularImpuesto() {
        return this.getValor() * 0.02;
    }

    // aqui creamos los set y los get correspondientes
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    // esto sirve para mostrar la ficha del vehiculo por pantalla
    public void imprimeVehiculo() {
        System.out.println("Vehículo: " + this.getMarca() + " " + this.getReferencia());
        System.out.println("Modelo: " + this.getModelo() + " | Placa/Matrícula: " + this.getPlaca() + " | Color: " + this.getColor());
        System.out.println("Valor: " + this.getValor() + "€ | Impuesto: " + this.calcularImpuesto() + "€");
    }
}
