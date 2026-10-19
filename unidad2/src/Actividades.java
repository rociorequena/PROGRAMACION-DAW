import java.util.Scanner;

public class Actividades {
    @SuppressWarnings("resource")

        //DEFINIR FUNCIONES ACTIVIDADES DE CLASE DIAPOSITIVA 24

        
            final static double PI = 3.15;

            public static void calcularCilindro(double radio, double altura) {
                //double area = 2 * PI * (altura + radio); OTRA FORMA DE HACERLO
                System.out.println("El area del cilindro es: " + (2 * PI * (altura + radio)));
                
                
            }

            public static void calcularVolumen(double radio, double altura) {
                 double volumen = PI * (radio*radio) * (altura + radio); 
                System.out.println("El volumen del cilindro es: " + volumen);
                
                
            }
            
            public static void imprimir (String cadena, int variable){
        System.out.println(cadena + variable);

     }

            public static int sumar (int a, int b){
        return a + b;
     }





/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
         //DEFINIR LAS FUNCIONES EJERCICIOS
         //Practica pagina 19
         public static int maximo(int valor1, int valor2) {
           int maximo;
           if (valor1 > valor2) {
               maximo = valor1;
            }
            else {
               maximo = valor2;
            }
            return maximo;
        }

         public static void actividadia9() {
        // Realiza un programa que genera 2 números y nos diga el cociente, la
        // media, la potencia y la raíz cuadrada. Usa tipos adecuados
        //Genera dos números de manera aleatoria
        int min = 1;
        int max = 15;
        double num1 = (int) (Math.random() * (max - min + 1)) + min;
        double num2 = (int) (Math.random() * (max - min + 1)) + min;

        //Realizar las operaciones
        System.out.println("El número 1 es  " + num1);
        System.out.println("El número 2 es  " + num2);

        double cociente = num1 / num2;
        System.out.println("El cociente es  " + cociente);
        

        double media = (num1 + num2) / 2;
        System.out.println("La media es " + media);
        

        double potencia = Math.pow(num1, num2);
        System.out.println("La potencia es " + potencia);
        
        double raizCuadrada = Math.sqrt(num1);
        System.out.println("La raiz cuadrada es " + raizCuadrada);
        double raizCuadrada2 = Math.sqrt(num2);
        System.out.println("La raiz cuadrada es " + raizCuadrada2);}

        public static void actividadia12() {
            //ACTIVIDAD DIAPOSITIVA 12
        // ¿Cómo sabemos si un número es divisible por 2 y por 3?

        int num=5;
        if (num % 2 == 0 && num % 3 == 0) {
            System.out.println("El número " + num + " es divisible por 2 y por 3");
        } else {
            System.out.println("El número " + num + " no es divisible por 2 y por 3");
        }
    }

        public static void activida1dia14() {
            //Actividad 1 Página 14 

        //Declaro las variables a,b,c
            int a,b,c;

        //Declaro las variables de las soluciones
            double x1, x2;

        //Definir la lectura de las variables
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el valor de a: ");
            a=Integer.parseInt(sc.nextLine());
        System.out.println("Introduce el valor de b: ");
            b=Integer.parseInt(sc.nextLine());
        System.out.println("Introduce el valor de c: ");
            c=Integer.parseInt(sc.nextLine());

        int variable=b*b-4*a*c; //Definimos la variable con la operación
        if (variable < 0) {
            
            System.out.println("No hay soluciones");

        } else if (variable == 0) {
            x1= -b/(2.0*a);
            System.out.println("La unica solución es " + x1);
        } else {
            x1 = (-b + Math.sqrt(variable)) / (2.0 * a);
            x2 = (-b - Math.sqrt(variable)) / (2.0 * a);
            System.out.println("La primera solucion es " + x1 );
            System.out.println("La segunda solucion es " + x2 );
        }
        }

        public static void actividad2dia14() {
            //Actividad 2 página 14
        // Haz un programa que nos pide una nota y nos indica la calificación
        // (sobresaliente, notable, bien, aprobado, suspenso, nota incorrecta). 
        // Haz el programa con ifelse y luego con switch


        //Declarar las variables de tareas y examenes
        double tar1, tar2, tar3, examen;

        //Declaro la lectura por teclado
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la nota de la tarea 1: ");
            tar1=Double.parseDouble(sc.nextLine());
        System.out.println("Introduce la nota de la tarea 2: ");
            tar2=Double.parseDouble(sc.nextLine());
        System.out.println("Introduce la nota de la tarea 3: ");
            tar3=Double.parseDouble(sc.nextLine());
        System.out.println("Introduce la nota del examen: ");
            examen=Double.parseDouble(sc.nextLine());

        // //Definimos la variable de la nota media de la tarea
        double mediaTarea=(tar1+tar2+tar3)/3;
        // //Definimos la nota final con la media de la tarea y el examen.
        double notaFinal=(examen*0.6)+(mediaTarea*0.4);

        System.out.println("Tu nota final es " + notaFinal);
            if (notaFinal<5) {
                System.out.println("Suspenso");
            } else if (notaFinal<7) {
                System.out.println("Aprobado");
            } else if (notaFinal<9) {
                System.out.println ("Tienes un notable");
            }else {
                System.out.println("Tienes un sobresaliente");
            }

        }

        public static void actividad2switchdia14() {
//EJERCICIO 2 CON SWITCH
            int numero;
            Scanner sc = new Scanner(System.in);
            numero = sc.nextInt();
             switch((int)numero){//Tiene que comprobar un valor. Verás que no siempre se podrá usar switch
        case 0: 
        case 1:
        case 2:
        case 3:
        case 4: System.out.println("SUSPENSO"); break;
        case 5: System.out.println("APROBADO"); break;
        case 6: System.out.println("BIEN"); break;
        case 7:
        case 8: System.out.println("NOTABLE"); break;
        case 9:
        case 10: System.out.println("SOBRESALIENTE"); break;
        default: System.out.println("Valor incorrecto"); break;}

        }
            
        public static void actividad3dia14() {
            //Ejercicio 3 página 14
            // Haz un programa que solicita el día, mes y año y comprueba si es válido. Para el
            // año hay que ver si el 29 es válido por ser bisiesto. Un año es bisiesto si: (anio % 4 == 0 &&
            // anio % 100 != 0) || (anio % 400 == 0)

            //Declarar las variables de dia, mes y año
            int dia, mes, anio;
            //Declaro la lectura por teclado
           Scanner sc = new Scanner(System.in);

            System.out.println("Introduce un día, mes y año ");
            dia=sc.nextInt();
            mes=sc.nextInt();
            anio=sc.nextInt(); sc.nextLine();

            if((dia>0 && dia<=31) && (mes>0 && mes<=12)){
                if(dia==29 && mes==2){ //comprobar que el año es bisiesto
                    if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                        System.out.println("La fecha es correcta");
                    } else {
                        System.out.println("La fecha es incorrecta");
                    }
                System.out.println("La fecha es correcta");
            }
            else{
                System.out.println("La fecha es incorrecta");
            }
        }

        }

        public static void actividad1dia16() {
            // 1)Desarrolla un programa que muestre los números entre 50 y 200 que son múltiplos de 2 y 3

        for (int i=50; i<=200; i++){
            if (i % 2 == 0 && i % 3 == 0) {
                System.out.println(i);
            }
        }
        }

        public static void actividad2dia16() {
            // 2)Desarrolla un programa que calcule el factorial del número introducido. Ej: 4!= 4*3*2*1

            // Declarar variables
            int numero;
            int resultado=1;
            int contador=1;
           
            //Entrada por teclado
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduce un numero mayor que 0");
            numero = sc.nextInt();

            
            while (contador <= numero) {
                resultado = resultado * contador;
                contador++;
            }
            System.out.println("El factorial del " + numero + " es: " + resultado);

        }

        public static void actividad3dia16() {
             // 3)Desarrolla un programa que muestre la edad máxima y mínima de un grupo de alumnos que se
        // introduzca hasta escribir -1. ¿Cómo guardo el primer caso? Usa un contador

        //Declaramos las variables 
        int contador=0;
        int minimo=0;
        int maximo=0;
        int numero;
        int mayoredad=0;
        int suma=0;
        int total=0;

        // //Entrada por teclado//Leemos por teclado
                Scanner sc = new Scanner(System.in);
            do {    //mientras no se cumpla la condicion de while se ejecuta el bloque de codigo
                System.out.println("Introduce la edad ");
                numero = sc.nextInt();sc.nextLine();//Leemos numero entero que hemos metido por teclado (sc.nextInt), quita el salto de linea de despues sc.nextLine()
                if (contador == 0) { //si .... entonces
                    maximo = numero;
                    minimo = numero;
                    
                     contador++;
                }  
                    if (numero > maximo) { //si ... entonces
                            maximo = numero;
                        }
                        if ((numero < minimo) && (numero != -1) ){ //si ... entonces
                            minimo = numero;
                        }   
                                    // Ejercicio 4
                     if (numero != -1) {
                         suma = suma + numero;
                         total++;
                     }
                     if (numero >= 18) {
                         mayoredad++;
                     }
                    
                   
                } while (numero != -1); //Hasta que el numero sea distinto de -1, se ejecuta el bloque de codigo
        System.out.println("La edad mínima es: " + minimo);
        System.out.println("La edad máxima es: " + maximo);
        System.out.println("La media de alumnos es " +  total);
        System.out.println("El número de mayores de edad es " + mayoredad);
        System.out.println("La suma de las edades es " + suma);
        System.out.println("El promedio de edad es " +  suma / (double) total);
        

        }

        public static void actividad5dia16() {
             //Actividad 5 diapositiva 17
            //Desarrolla un programa que trate de adivinar el número
            // aleatorio entre 1 y 100, de manera que vaya indicando si
            // has introducido un número mayor o menor al correcto y
            // cuente el número de intentos.

            // //Declaramos las variables
            int numero, aleatorio, intentos=0;
            // //Generamos el número aleatorio
            aleatorio = (int) (Math.random() * 100) + 1;
            // //Entrada por teclado
            Scanner sc = new Scanner(System.in);
            System.out.println("Dime un numero entre 1 y 100");
            do {
                numero = sc.nextInt();sc.nextLine();
                intentos++;
                if (numero < aleatorio) {
                    System.out.println("El número aleatorio es mayor");
                } else if (numero > aleatorio) {
                    System.out.println("El número aleatorio es menor");
                } else {
                    System.out.println("Has acertado el número " + aleatorio + " en " + intentos + " intentos");
                }
            } while (numero != aleatorio);

        }

        public static void actividad6dia16() {

            //Ejercicio 6 diapositiva 17
        // Desarrolla un programa que simule una calculadora
        // según la opción introducida a modo de menú: (sumar,
        // restar, multiplicar, dividir o -1). Si no se introduce -1 pedirá
        // los operandos, mostrará el resultado
        System.out.println("/////////////////////////////////////");
        System.out.println("//      Calculadora                //");
        System.out.println("//      Pulsa 1 Sumar              //");
        System.out.println("//      Pulsa 2 Restar             //");
        System.out.println("//    Pulsa 3 Multiplicar          //");
        System.out.println("//        Pulsa 4 Dividir          //");
        System.out.println("//      Pulsa -1 para salir        //");
        System.out.println("/////////////////////////////////////");


        double num1, num2, resultado;
        int eleccion;
        do {
            Scanner sc = new Scanner(System.in);
            eleccion = sc.nextInt();sc.nextLine();
            if (eleccion != -1) {
                System.out.println("Introduce un número ");
                num1 = sc.nextDouble();sc.nextLine();
                System.out.println("Introduce otro número ");
                num2 = sc.nextDouble();sc.nextLine();
                switch (eleccion) {
                    case 1:
                        resultado = num1 + num2;
                        System.out.println("La suma da " + resultado);
                        break;
                    case 2:
                        resultado = num1 - num2;
                        System.out.println("La resta da " + resultado);
                        break;
                    case 3:
                        resultado = num1 * num2;
                        System.out.println("La multiplicación da " + resultado);
                        break;
                    case 4:
                        if (num2 != 0) {
                            resultado = num1 / num2;
                            System.out.println("La división da " + resultado);
                        } else {
                            System.out.println("No se puede dividir entre cero");
                        }
                        break;
                    default:
                        System.out.println("Respuesta incorrecta");




                        
                }
            }
        } while (eleccion != -1);
        }
           
        public static void actividadMCD() {
             //Ejercicio 7
//     Algoritmo MCD
//  Leer a, b
//  a valor absoluto de a ←
//  b valor absoluto de b ←
//  Mientras b ≠ 0 hacer
//  resto a mod b ←
//  a b ←
//  b resto ←
//  FinMientras
//  Escribir "El MCD es: ", a
// FinAlgoritmo
    
        // Declaramos las variables
        int a, b, resto;

        // // leemos datos por teclado
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer número  ");
        a = sc.nextInt(); sc.nextLine();
        System.out.println("Introduce el segundo número  ");
        b = sc.nextInt(); sc.nextLine();

        // // Pasamos a y b a valor absoluto para que solo se cojan positivos
        a = Math.abs(a);
        b = Math.abs(b);

        // // Bucle mientras b no sea 0
        while (b != 0) {
            resto = a % b; 
            a = b;         
            b = resto;     
        // }

        System.out.println("El MCD es " + a);
        }
        
         
            
        }
        
        public static void actividadMCM() {
            // Algoritmo MCM
//  Leer a, b
//  a valor absoluto de a ←
//  b valor absoluto de b ←
//  mayor máximo(a, b) ←
//  mcm mayor ←
//  Mientras (mcm mod a != 0) o (mcm mod b != 0) hacer
//  mcm mcm + mayor ←
//  FinMientras
//  Escribir "El mcm es: ", mcm
// FinAlgoritmo


// Declaramos las variables
        int num1, num2, mayor, mcm;
            Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer número para el MCM: ");
        num1 = sc.nextInt(); sc.nextLine();

        System.out.println("Introduce el segundo número para el MCM: ");
        num2 = sc.nextInt(); sc.nextLine();


        // // Hacemos el valor absoluto para que solo se puedan poner positivos
        num1 = Math.abs(num1);
        num2 = Math.abs(num2);

        // // Sacamos el mayor de los dos números con expresion matematica (PRUEBAS)
        mayor = Math.max(num1, num2);
        mcm = mayor;

        // // Hacemos que mientras el mcm no sea divisible entre a o entre b a la vez 
        // se va sumando el mayor de los dos números (PRUEBAS DE ACORTAR LA EXPRESION COMO EN LAS DIAPOSITIVAS)
        while ((mcm % num1 != 0) || (mcm % num2 != 0)) {
            mcm = mcm + mayor; 
        }

        System.out.println("El mcm es " + mcm);
        }
        
        public static void actividaddia19() {
            //Desarrolla el programa que
            //muestra las tablas de multiplicar del 1 al 10
            for (int i=1; i<=10; i++){
                System.out.println("Tabla del " + i);
                for (int j=1; j<=10; j++){
                    System.out.println(i + " x " + j + " = " + (i*j));
                }
            }
        
            System.out.println();
        
        }
     
       public static void actividaddia24(){

        // Crear las funciones esPar, esDivisible2y3 y un procedimiento
        // para imprimir los números pares divisibles por 2 y 3 que hay entre 1 y 20
        
// Imprimir los numeros pares divisibles por 2 y 3 que hay entre 1 y 20
            
            System.out.println("Numeros pares divisibles por 2 y 3 entre 1 y 20:");

            // Recorremos los numeros del 1 al 20
            for (int i = 1; i <= 20; i++) {
                // Comprobamos si el numero es par y divisible entre 2 y 3 a la vez
                if (i % 2 == 0 && i % 3 == 0) {
                    System.out.println(i);
                }
            }

       }

          public static int digitosNumero(int n){ //actividades recursivas

                    //Caso base
                    if (n>=0 && n<=9)
                        {return 1;
                        }
                    else{
                        return 1+digitosNumero(n/10);}
                 }

        
        public static int funcionSuma(int n) {
            // Función que devuelve la suma de los números naturales desde 1
            // hasta N. Compara el código con el que se obtendría iterativo.

            //Enfoque iterativo
            // int suma = 0;
            // for (int i = 1; i <= n; i++) {
            //     suma += i;
            // }
            // return suma;

            //Enfoque recursivo
            //Caso base
            if(n==1){
                return 1;
            } else {
                //Paso recursivo
                return n + funcionSuma(n - 1);}
            }

        public static int potencia(int a, int b) {
                // Función que devuelve la potencia de un número a elevado a b. 
                // Compara el código con el que se obtendría iterativo.

                //Enfoque iterativo
                // int potencia = 1;
                // for (int i = 1; i <= b; i++) {
                //     potencia = potencia * a;
                // }
                // return potencia;

                //Enfoque recursivo
                //Caso base
                if(b==1){
                    return a;
                } else {
                    //Paso recursivo
                    return a * potencia(a, b - 1);
                }
            }
        
        private static String convertirABinario(int num) {
            // Función que convierte un número entero en su representación binaria.
            if (num == 0) {
              return "";
            } else {
              return convertirABinario(num / 2) + (num % 2);
            }
        }


    public static void main (String[] args) {


        double radio=3, altura=5;
        // calcularCilindro(radio, altura);
        // calcularVolumen(radio, altura);
        // actividadia9();
        // actividadia12();
        // activida1dia14();
        // actividad2dia14();
        // actividad2switchdia14();
        // actividad3dia14();
        // actividad1dia16();
        // actividad2dia16();
        // actividad3dia16();
        // actividad5dia16();
        // actividad6dia16();
        // actividadMCD();
        // actividadMCM();
        // actividaddia19();
        // actividaddia24();
        // System.out.println(digitosNumero(37));
        // System.out.println(funcionSuma(3));
        // System.out.println(potencia(3,2));
        // System.out.println(convertirABinario(10));




        // imprimir("ethswyjwsyhjwsy ", 9);
        // imprimir("La suma de 3+5 es ", 1+sumar(3,5));

        
     }

        }
    
    
    







    

    

