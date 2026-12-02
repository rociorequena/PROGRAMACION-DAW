package ExUD3.ejercicio4;

public class OperacionesMatematicas {

    // esta funcion se encarga de sumar dos numeros reales y devolver el resultado
    public static double sumar(double a, double b) {
        return a + b;
    }

    // esta funcion se encarga de restar el segundo numero al primero
    public static double restar(double a, double b) {
        return a - b;
    }

    // esta funcion se encarga de multiplicar dos numeros reales
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    // esta funcion se encarga de dividir dos numeros reales
    public static double dividir(double a, double b) {
        return a / b;
    }

    // esta funcion se encarga de calcular la potencia usando Math.pow
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    // esta funcion se encarga de calcular la raiz cuadrada usando Math.sqrt
    public static double raizCuadrada(double numero) {
        return Math.sqrt(numero);
    }
}
