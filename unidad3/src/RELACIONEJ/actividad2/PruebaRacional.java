package RELACIONEJ.actividad2;

public class PruebaRacional {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main probamos todas las operaciones de la clase Racional
        System.out.println("=== PRUEBAS DE LA CLASE RACIONAL (FUNCIONES) ===");

        // esto sirve para crear las dos fracciones de prueba usando el constructor
        Racional r1 = new Racional(1, 2); // fraccion 1/2
        Racional r2 = new Racional(3, 4); // fraccion 3/4

        System.out.print("Racional 1: ");
        r1.imprimirRacional();

        System.out.print("Racional 2: ");
        r2.imprimirRacional();

        System.out.println("--- Llamando a las operaciones como FUNCIONES (static) ---");

        // esto sirve para calcular la suma llamando a la funcion estatica
        Racional resSuma = Racional.suma(r1, r2);
        System.out.print("Suma (1/2 + 3/4): ");
        resSuma.imprimirRacional();

        // esto sirve para calcular la resta con la funcion estatica
        Racional resResta = Racional.resta(r1, r2);
        System.out.print("Resta (1/2 - 3/4): ");
        resResta.imprimirRacional();

        // esto sirve para calcular la multiplicacion
        Racional resProd = Racional.producto(r1, r2);
        System.out.print("Producto (1/2 * 3/4): ");
        resProd.imprimirRacional();

        // esto sirve para calcular la division
        Racional resDiv = Racional.division(r1, r2);
        System.out.print("Division (1/2 / 3/4): ");
        resDiv.imprimirRacional();

        // esto sirve para ver si dos fracciones son iguales
        System.out.println("¿Son iguales r1 (1/2) y r2 (3/4)?: " + Racional.esIgual(r1, r2));

        // aqui hacemos esto porque probamos los metodos asignaNumerador y asignaDenominador que pide el profesor
        System.out.println("Modificamos r1 con asignaNumerador y asignaDenominador:");
        r1.asignaNumerador(2);
        r1.asignaDenominador(4); // ahora vale 2/4 que equivale a 1/2
        System.out.print("Nuevo r1: ");
        r1.imprimirRacional();

        Racional r3 = new Racional(1, 2);
        System.out.println("¿Es r1 (2/4) igual a r3 (1/2)?: " + Racional.esIgual(r1, r3));
    }
}
