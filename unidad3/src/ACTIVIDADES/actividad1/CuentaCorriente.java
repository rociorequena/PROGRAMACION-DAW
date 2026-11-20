package ACTIVIDADES.actividad1;

public class CuentaCorriente {
    // aqui hacemos esto porque el profesor nos pide que los atributos sean siempre privados para encapsular
    private String numeroCuenta;
    private double saldo;
    // aqui hacemos esto porque cada cuenta corriente tiene que tener asociada una persona como titular
    private Persona3 cliente;

    // esto sirve para crear una cuenta vacia por defecto
    public CuentaCorriente() {
    }

    // esto sirve para crear una cuenta pasandole el numero de cuenta y saldo
    public CuentaCorriente(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    // esto sirve para crear la cuenta asignandole directamente la persona titular
    public CuentaCorriente(String numeroCuenta, double saldo, Persona3 persona) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.cliente = persona;
    }

    // esto sirve para duplicar una cuenta existente copiando sus datos
    public CuentaCorriente(CuentaCorriente copia) {
        this.numeroCuenta = copia.getNumeroCuenta();
        this.saldo = copia.getSaldo();
        this.cliente = copia.getCliente();
    }

    // aqui creamos los set y los get para poder consultar y modificar los valores desde fuera
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona3 getCliente() {
        return cliente;
    }

    public void setCliente(Persona3 cliente) {
        this.cliente = cliente;
    }

    // esto sirve para mostrar por consola todos los datos de la cuenta de golpe
    public void imprimeCuenta() {
        // aqui hacemos esto llamando a this.get...() por buenas practicas de encapsulacion
        System.out.println("El número de cuenta es: " + this.getNumeroCuenta());
        System.out.println("El saldo actual es: " + this.getSaldo() + " €");
        // aqui hacemos esto para comprobar que el cliente no sea null y no dé error
        if (this.getCliente() != null) {
            System.out.println("Titular: " + this.getCliente().getNombre());
            System.out.println("DNI: " + this.getCliente().getDNI());
            System.out.println("Mi dirección es: " + this.getCliente().getDireccion());
        }
    }
}
