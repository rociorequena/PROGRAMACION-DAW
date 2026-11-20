package ACTIVIDADES.actividad1;

public class PruebaCuenta {
    public static void main(String[] args) {
        // aqui hacemos esto porque en este fichero probamos las dos clases como pide el enunciado

        // esto sirve para crear una persona titular con sus datos
        Persona3 persona1 = new Persona3("Rocío", "15/05/2000", "Calle Mayor 12", 'M', false);
        persona1.setDNI("12345678A");

        // aqui hacemos esto porque creamos la cuenta vacia y le asignamos los datos con los set
        CuentaCorriente cuenta1 = new CuentaCorriente();
        cuenta1.setNumeroCuenta("ES12345678901234567890");
        cuenta1.setSaldo(1500.50);
        cuenta1.setCliente(persona1);

        // esto sirve para crear otra persona y cuenta usando el constructor con parametros
        Persona3 persona2 = new Persona3("Carlos", "20/10/1998", "Avenida de Madrid 45", 'H', true);
        persona2.setDNI("87654321B");
        CuentaCorriente cuenta2 = new CuentaCorriente("ES98765432109876543210", 3200.0, persona2);

        // esto sirve para mostrar la informacion de ambas cuentas por pantalla
        System.out.println("=== DATOS DE LA CUENTA 1 ===");
        cuenta1.imprimeCuenta();

        System.out.println("=== DATOS DE LA CUENTA 2 ===");
        cuenta2.imprimeCuenta();

        // aqui hacemos esto para probar que el metodo setSaldo modifica correctamente el valor
        cuenta1.setSaldo(2000.75);
        System.out.println("Nuevo saldo de la cuenta 1 modificado con setSaldo: " + cuenta1.getSaldo() + " €");
    }
}
