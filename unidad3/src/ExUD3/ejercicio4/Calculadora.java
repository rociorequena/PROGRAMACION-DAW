package ExUD3.ejercicio4;

import java.util.Scanner;

public class Calculadora {
    // creamos los atributos en privado para guardar los dos numeros reales
    private double primerNumero;
    private double segundoNumero;

    // creamos el constructor por defecto que se encarga de iniciar los atributos a 0
    public Calculadora() {
        this.primerNumero = 0;
        this.segundoNumero = 0;
    }

    // creamos los get y los set para acceder y cambiar los dos numeros
    public double getPrimerNumero() {
        return this.primerNumero;
    }

    public void setPrimerNumero(double primerNumero) {
        this.primerNumero = primerNumero;
    }

    public double getSegundoNumero() {
        return this.segundoNumero;
    }

    public void setSegundoNumero(double segundoNumero) {
        this.segundoNumero = segundoNumero;
    }

    // esta funcion se encarga de mostrar el menu y hacer la operacion que elija el usuario
    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        // hacemos un bucle do-while para repetir el menu hasta que el usuario introduzca -1
        do {
            System.out.println();
            System.out.println("=== MENU CALCULADORA ===");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("-1. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            // hacemos un switch para ejecutar la operacion segun la opcion elegida
            switch (opcion) {
                case 1:
                    // aqui se encarga de crear el objeto, pedir los dos numeros y sumar con el jar
                    Calculadora calcSuma = new Calculadora();
                    System.out.print("Introduce el primer numero: ");
                    calcSuma.setPrimerNumero(sc.nextDouble());
                    System.out.print("Introduce el segundo numero: ");
                    calcSuma.setSegundoNumero(sc.nextDouble());
                    double resSuma = OperacionesMatematicas.sumar(calcSuma.getPrimerNumero(), calcSuma.getSegundoNumero());
                    System.out.println("Resultado de la suma: " + resSuma);
                    break;

                case 2:
                    // aqui se encarga de crear el objeto, pedir los dos numeros y restar
                    Calculadora calcResta = new Calculadora();
                    System.out.print("Introduce el primer numero: ");
                    calcResta.setPrimerNumero(sc.nextDouble());
                    System.out.print("Introduce el segundo numero: ");
                    calcResta.setSegundoNumero(sc.nextDouble());
                    double resResta = OperacionesMatematicas.restar(calcResta.getPrimerNumero(), calcResta.getSegundoNumero());
                    System.out.println("Resultado de la resta: " + resResta);
                    break;

                case 3:
                    // aqui se encarga de crear el objeto, pedir los dos numeros y multiplicar
                    Calculadora calcMult = new Calculadora();
                    System.out.print("Introduce el primer numero: ");
                    calcMult.setPrimerNumero(sc.nextDouble());
                    System.out.print("Introduce el segundo numero: ");
                    calcMult.setSegundoNumero(sc.nextDouble());
                    double resMult = OperacionesMatematicas.multiplicar(calcMult.getPrimerNumero(), calcMult.getSegundoNumero());
                    System.out.println("Resultado de la multiplicacion: " + resMult);
                    break;

                case 4:
                    // aqui se encarga de crear el objeto, pedir dividendo y divisor y dividir
                    Calculadora calcDiv = new Calculadora();
                    System.out.print("Introduce el dividendo: ");
                    calcDiv.setPrimerNumero(sc.nextDouble());
                    System.out.print("Introduce el divisor: ");
                    calcDiv.setSegundoNumero(sc.nextDouble());
                    double resDiv = OperacionesMatematicas.dividir(calcDiv.getPrimerNumero(), calcDiv.getSegundoNumero());
                    System.out.println("Resultado de la division: " + resDiv);
                    break;

                case 5:
                    // aqui se encarga de crear el objeto, pedir base y exponente y calcular la potencia
                    Calculadora calcPot = new Calculadora();
                    System.out.print("Introduce la base: ");
                    calcPot.setPrimerNumero(sc.nextDouble());
                    System.out.print("Introduce el exponente: ");
                    calcPot.setSegundoNumero(sc.nextDouble());
                    double resPot = OperacionesMatematicas.potencia(calcPot.getPrimerNumero(), calcPot.getSegundoNumero());
                    System.out.println("Resultado de la potencia: " + resPot);
                    break;

                case 6:
                    // aqui se encarga de crear el objeto, pedir un numero y sacar su raiz cuadrada
                    Calculadora calcRaiz = new Calculadora();
                    System.out.print("Introduce el numero: ");
                    calcRaiz.setPrimerNumero(sc.nextDouble());
                    double resRaiz = OperacionesMatematicas.raizCuadrada(calcRaiz.getPrimerNumero());
                    System.out.println("Resultado de la raiz cuadrada: " + resRaiz);
                    break;

                case -1:
                    // cuando el usuario mete -1 salimos del menu
                    System.out.println("Saliendo de la calculadora...");
                    break;

                default:
                    // si mete cualquier otro numero avisamos de que la opcion no vale
                    System.out.println("Opcion no valida, vuelve a intentarlo.");
                    break;
            }
        } while (opcion != -1);

        // cerramos el scanner al acabar el programa
        sc.close();
    }

    public static void main(String[] args) {
        // creamos un objeto de Calculadora y llamamos al metodo menu para iniciar el programa
        Calculadora miCalculadora = new Calculadora();
        miCalculadora.menu();
    }
}
