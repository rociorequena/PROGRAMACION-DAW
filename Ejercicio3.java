
import java.util.Scanner;

public class Ejercicio3 {

    public static void actividad3(){
    /*En este ejercicio primero he declarado las variables necesarias para calcular lo
    que se pide. Despues le pido al usuario que introduzca un numero, y la variable que he 
    creado (para calcular el menor de los negativos que se vayan a introducir ) le he dado 
    el valor inicial si el primer numero introducido es negativo, para que mas adelante se compruebe si es 
    el menor o no de todos los negativos que se introduzcan. */
        Scanner sc = new Scanner(System.in);
        int positivo=0;
        int negativo=0;
        int impares=0;
        int numero_par_mayor=0;
        int menor_negativo=0;
        int numero=0;
        System.out.println("Introduce un numero: ");
        numero=sc.nextInt(); sc.nextLine();
        System.out.println("");

        /*Si el primer numero es 0 el programa termina directamente porque el 0 
        indica el final de la introduccion de datos.*/
        if (numero==0) {
            System.out.println("No se ha introducido ningun numero");
            return;
        }

        /*Aqui comprobamos si el primer numero introducido es positivo, si es negativo, 
        si es impar o si es par positivo.*/
        if (numero>0) {
            positivo=positivo+1;
        }
        
        if (numero<0) {
            negativo=negativo+1;
            menor_negativo=numero;
        }

        // con != 0 entran impares positivos y negativos
        if (numero % 2 != 0) {
            impares=impares+numero;
        }

        // comprobamos que sea par y positivo
        if (numero % 2==0 && numero>0) {
            numero_par_mayor=numero;
        }

        /*En caso de que en el primer numero no se haya introducido 0, se 
        sigue calculando los valores que hemos calculado al principio y los datos van 
        incrementando en el bucle.*/
        while (numero!=0){
            System.out.println("Introduce un numero: ");
            numero=sc.nextInt(); sc.nextLine();
            System.out.println("");
        
            if (numero!=0) {
                if (numero>0) {
                    positivo=positivo+1;
                }

                if (numero<0) {
                    negativo=negativo+1;
                    if (negativo==1 || numero<menor_negativo) {
                        menor_negativo=numero;
                    }
                }

                if (numero % 2 != 0) {
                    impares=impares+numero;
                }

                if (numero % 2==0 && numero>0) {
                    if (numero_par_mayor==0 || numero>numero_par_mayor) {
                        numero_par_mayor=numero;
                    }
                }
            }
        }

        /*Cuando se introduzca el 0, se mostraran todos los datos que se piden
        en el ejercicio.*/
        System.out.println("La cantidad de numeros introducidos son: "+(positivo+negativo));
        System.out.println("La suma de los numeros impares son: "+impares);
        System.out.println("El mayor de los pares positivos es: "+numero_par_mayor);
        System.out.println("Y el menor de los negativos ha sido: "+menor_negativo);
    }

    public static void main(String[] args) {
        actividad3();
    }
}



