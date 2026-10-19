import java.time.LocalDateTime;
import java.util.Scanner;

import utilidades.Matematicas;

/**
 * @author Rocio
 * @version 1.0
 * App: Fundamento de la programación
 */
public class App {

    /**
     * Funcion main para ejecutar el programa
     * @param args Argumentos de la linea de comandosS
     */
    
    public static void main(String[] args) {
        // double edad;
        // edad = 18;
        // boolean logico = (7<5);
        // String caracter="Rocio";

        // // System.out.println("Hola Mundo");
        // // System.out.println(edad);
        // // System.out.println(logico);

        // // System.out.println("Hola Mundo" + edad+ ", " + logico);

        // int numerador = (1+2+3+1);
        // double denominador = 3;
        // System.out.println((1+2+3+1)/3);
        // System.out.println((1+2+3+1)/3.0);
        // System.out.println(numerador/denominador);

        // int a='a';
        // System.out.println(a);

        //  int[]b={4,0,-1};
        //  System.out.println(b);
        //  System.out.println(b[2]);

        //  final int VALOR;
        //  VALOR=5;
        // //Declaración de variables en linea
        //  int uno=1,dos=2,tres=3;

        //  /* Parrafo comentario de prueba
        // x lkwccmw   
        // q   erfg2q4gqwg*/


        //CLASE 2
        // Ejemplo introducir un valor por teclado
        // Scanner sc = new Scanner(System.in);
        // int numero;
        // //Ejemplo de pedir un numero por teclado y mostrarlo por pantalla
        // System.out.println("Introduce un número entre 5 y 25: ");//Pedir un número por teclado
        // numero=Integer.parseInt(sc.nextLine());
        // System.out.println("Introduce un nombre: ");
        // String nombre = sc.nextLine();
        // numero=sc.nextInt();//Escribes el numero y lo lee
        // System.out.println("El número introducido es: " + numero+ "y tu nombre es: " + nombre); 

        // System.out.println("Introduce tu apellido ");
        // String apellido = sc.nextLine();
        // System.out.println("Tu apellido es: " + apellido);

    // LocalDateTime hoy = LocalDateTime.now();
    //     System.out.println("Hoy es: " + hoy.getDayOfWeek()); // nombre del día
    //     System.out.println("El día es: " + hoy.getDayOfMonth());
    //     System.out.println("El mes es: " + hoy.getMonth()); // nombre del mes
    //     System.out.println("El año es: " + hoy.getYear());
    //     System.out.println("Hora: " + hoy.getHour() + " Minutos: " + hoy.getMinute());

    
    //     System.out.println(Math.pow(2, 5));

        // int min = 1;
        // int max = 15;
        // double aleatorio = (int) (Math.random() * (max - min + 1)) + min;
        // System.out.println("Número aleatorio entre " + min + " y " + max + ": " + aleatorio);


        //CLASE 3
        //Utiliozar la clase Matematicas para realizar operaciones
        // int num1=3;
        // int num2=5;
        // System.out.println("La suma es: " +Matematicas.sumar(num1, num2));
        // System.out.println("La multiplicación es: " +Matematicas.multiplicar(num1, num2));

        // System.out.println("El resto de la division 5/2 es: " + (5%2));

        // int variable=2;
        // System.out.println("El valor de la variable es: " + variable);
        // variable++; //Variable=variable+1
        // System.out.println("El valor de la variable es: " + variable);

        // int valor1=5;
        // int valor2=10;
        // valor1+=valor2; //valor1=valor1+valor2
        // valor1-=valor2; //valor1=valor1-valor2

        //Condiciones if-else
        // int numero=3;
        // int numero2=5;
        // int resultado;

        // if(numero>numero2){
        //     //Si se cumple hara esto
        //     // System.out.println("Numero > numero2");
        //     resultado=numero+numero2;
        // }

        // else{
        //     //Si no se cumple hara esto
        //     // System.out.println("Numero < numero2");
        //     resultado=numero-numero2;
        //  }
        //  System.out.println(numero+" "+numero2+" "+resultado);
        //  //USANDO EL OPERADOR TERNARIO
        //  resultado=(numero>numero2) ? numero+numero2:numero-numero2;
        //  System.out.println( "POR AQUI VOY");

            //IF-ELSE ENCADENADO
        // int dia=9;

        // if (dia == 1) {
        //     System.out.println("Lunes");
        // } 
        //     else if (dia == 2) {
        //     System.out.println("Martes");
        // } 
        //     else if (dia == 3) {
        //     System.out.println("Miércoles");
        // } 
        //     else if (dia == 4) {
        //     System.out.println("Jueves");
        // } 
        //     else if (dia == 5) {
        //     System.out.println("Viernes");
        // } 
        //     else if (dia == 6) {
        //     System.out.println("Sábado");
        // } 
        //     else if (dia == 7) {
        //     System.out.println("Domingo");
        // } 
        //     else {
        //     System.out.println("Ese dia no existe");
        // }

        // //SWITCH
        // int valor=3;
        // switch (valor) {
        //     case 1:
        //         System.out.println("Lunes");
        //         break;
        //     case 2:
        //         System.out.println("Martes");
        //         break;
        //     case 3:
        //         System.out.println("Miércoles");
        //         System.out.println("Hola que tal");
        //         break;
        //     case 4:
        //         System.out.println("Jueves");
        //         break;
        //     case 5:
        //         System.out.println("Viernes");
        //         break;
        //     case 6:
        //         System.out.println("Sábado");
        //         break;
        //     case 7:
        //         System.out.println("Domingo");
        //         break;
        //     default:
        //         System.out.println("Ese dia no existe");
        // }

        // System.out.println("Por aqui voy");

        

    //CLASE 4: BUCLES
    //ESTRCTURAS FOR (PARA)
    // for (int i=0; i<=5; i++){
    //     System.out.println(i);


    // }

        // ESTRUCTURA WHILE (MIENTRAS)

    //     int i=0;
    //     while(i<0) {
    //         System.out.println(i);
    //         i++;
    //     }

    //     //ESTRUCTURA DO-WHILE (HACER-MIENTRAS)

    //     i=0;
    //  do {
    //     System.out.println(i);
    //     i++;
    //    } while(i<0);



    //CLASE 5: Bucles anidados y funciones
    // for (int i=1; i<=4; i++){
    //     if(i%2==0){
    //         System.out.print("Par: ");
    //      for (int j=i; j<=4; j++){
    //          System.out.print("*");
    //      }
        
    //         System.out.println();
        
    //     }
    //  }

    //FUNCIONES RECURSIVAS
    // int n=5;
    // System.out.println("El factorial de " + n + " es: " + calcularFactorial(n));
    // int n=5;
    // System.out.println("El factorial de " + n + " es: " + calcularFactorial(n));
    
        // int a = 254;
        // System.out.println(funcion(a, 2));
        // System.out.println(funcionSuma(3, 5));
        // System.out.println(potencia(2, 3));
        // System.out.println(convertirABinario(10));
        // System.out.println(funcionpotencia(3, 2));   
        // // incre(4);
    
    //     int edad = -5;
    // assert edad >= 0 : "Edad incorrecta";
    // System.out.println("FIN");

    // Ejemplo 1: Error de índice fuera de rango
 int[] numeros = {10, 20, 30, 40, 50};
 System.out.println("Elemento en posición 2: " + numeros[2]);
 System.out.println("Elemento en posición 5: " + numeros[5]); // Error intencional
 // Ejemplo 2: NullPointerException
 String texto = null;
 System.out.println("Longitud del texto: " + texto.length()); // Error intencional
 // Ejemplo 3: Error lógico - debería imprimir solo números pares
 System.out.println("Números pares del 1 al 10:");
 for (int i = 1; i <= 10; i++) {
 if (i % 2 != 0) { // Error intencional: debería ser == 0
 System.out.println(i);
 }
 }
 // Ejemplo 4: Error en cálculo de promedio
 int[] calificaciones = {85, 90, 78, 92, 88};
 int suma = 0;
 for (int i = 0; i <= calificaciones.length; i++) { // Error intencional: debería ser <
 suma += calificaciones[i];
 }
 double promedio = suma / calificaciones.length;
 System.out.println("Promedio: " + promedio);
 // Ejemplo 5: Bucle infinito intencional
 int contador = 0;
 while (contador < 5) {
 System.out.println("Contador: " + contador);
 // Falta incrementar el contador - error intencional
 }
    



    }
    
        // //FUNCIONES RECURSIVAS.
        // public static long  calcularFactorial(int n) {
        //     // Caso base: el factorial de 0 es 1
        //     if (n == 0) {
        //         return 1;
        //     } else {
        //     // Paso recursivo: n * factorial(n-1)
        //     return n * calcularFactorial(n - 1);

        //  }
        // }


        // public static int funcion(int num, int pos){
        //     if(num < 10){
        //         return num;
        //     }else{
        //         return   (funcion(num/10, pos-1)) + (num % 10) * (int) Math.pow(10, pos) ;
        //     }


            
 
        // public static void incre(int n){
        //      if(n>0){
        //     System.out.print(n);
        //     incre(n-1);

        //  }
        //     else
        //         System.out.println();
        //         }

        public void imprimirdivision(){
            try{
                int resultado=dividir(10,3);
                System.out.println(resultado);
            }catch(Exception e){
                System.out.println("Error1 " + e.getMessage());
            }
        }
        public static int dividir(int numerador, int denominador) throws Exception {
            
            return numerador / denominador;}
           


        
    }
        

