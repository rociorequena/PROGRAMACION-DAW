package RELACIONEJ.actividad3;

public class Prueba {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main probamos todas las clases del diagrama E-R
        System.out.println("=== PRUEBAS DIAGRAMA E-R (ACTIVIDAD 3) ===");

        // esto sirve para crear las entidades basicas
        Sucursal suc = new Sucursal(1, "Calle Recogidas 15", "Granada");
        Fabrica fab = new Fabrica("30-12345678-9", "Fábrica Central Sur", 150, "Laura Martínez", "Espana");
        Empleado emp = new Empleado("EMP001", "87654321B", "Carlos Pérez", "Calle Mesones", 4, "Granada", "654987321");

        // aqui hacemos esto porque en las relaciones 1:1 metemos el objeto en una de ellas (Fabrica en Producto)
        Producto prod = new Producto("PROD100", "Monitor 24 pulgadas", "Negro", 120.50, fab);

        // aqui hacemos esto porque en las relaciones N:1 la que tiene la N lleva el objeto de la que tiene el 1
        Cliente cli = new Cliente("CLI01", "Rocío Gómez", "Granada", "12345678A", "2000-05-15", suc, 10.0);

        // y aqui Tarjeta lleva Cliente porque Tarjeta es la que tiene la cardinalidad N
        Tarjeta tar = new Tarjeta("4500123456789012", "Rocío Gómez", "123", "12/28", cli);

        // esto sirve para mostrar todas las entidades creadas
        System.out.println("Se han creado las entidades");
        cli.imprimeCliente();
        System.out.println();
        tar.imprimeTarjeta();
        System.out.println();
        suc.imprimeSucursal();
        emp.imprimeEmpleado();
        prod.imprimeProducto();

        // aqui hacemos esto porque solo las relaciones N:M se convierten en clases propias (Vende y Trabaja)
        System.out.println(" Relaciones N:M ");

        // esto sirve para probar la relacion N:M Vende
        Vende venta = new Vende(suc, prod, 179.99);
        venta.imprimeVenta();

        System.out.println();

        // esto sirve para probar la relacion N:M Trabaja
        Trabaja turno = new Trabaja(emp, suc, "08:00 - 15:00", "Lunes a Viernes");
        turno.imprimeTrabajo();
    }
}
