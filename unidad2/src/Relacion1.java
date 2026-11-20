import java.time.LocalDateTime;
import java.util.Scanner;

public class Relacion1 {

    public static void actividad1() {
        // cojo la fecha y hora actual del sistema con LocalDateTime
        LocalDateTime ahora = LocalDateTime.now();

        // de toda la fecha solo me quedo con la hora
        int hora = ahora.getHour();

        System.out.println("Hora actual: " + hora + "h");

        // según la hora que sea muestro el saludo que toca
        if (hora >= 6 && hora <= 12) {
            System.out.println("Buenos días");
        } else if (hora >= 13 && hora <= 20) {
            System.out.println("Buenas tardes");
        } else {
            // si no entra en ninguno de los dos anteriores es de noche (21 a 5)
            System.out.println("Buenas noches");
        }

    }

    public static void actividad2() {
        // variables para guardar las horas y el salario calculado
        int horas;
        int salario;

        // le pido al usuario que meta las horas que ha trabajado
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de horas trabajadas en la semana ➼ ");
        horas = sc.nextInt(); sc.nextLine();

        // si ha trabajado 40 o menos se paga todo a 12€, si no las que pasen de 40 van
        // a 16€
        if (horas <= 40) {
            salario = horas * 12;
        } else {
            int horasExtra = horas - 40;
            salario = (40 * 12) + (horasExtra * 16);
        }

        System.out.println("El sueldo semanal que te toca es de  " + salario + " euros");

    }

    public static void actividad3() {
        // variables para el día y el mes que meta el usuario
        int dia, mes;
        String signo = "";

        // le pido el día y el mes de nacimiento
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe tu día de nacimiento ");
        dia = sc.nextInt(); sc.nextLine();
        System.out.println("Escribe tu mes de nacimiento ");
        mes = sc.nextInt(); sc.nextLine();

        // voy comprobando mes por mes con if-else para ver qué signo le corresponde
        if (mes == 1 && dia <= 19) {
            signo = "CAPRICORNIO ♑";
        } else if (mes == 1 && dia > 19) {
            signo = "ACUARIO ♒";
        } else if (mes == 2 && dia <= 18) {
            signo = "ACUARIO ♒";
        } else if (mes == 2 && dia > 18) {
            signo = "PISCIS ♓";
        } else if (mes == 3 && dia <= 20) {
            signo = "PISCIS ♓";
        } else if (mes == 3 && dia > 20) {
            signo = "ARIES ♈";
        } else if (mes == 4 && dia <= 19) {
            signo = "ARIES ♈";
        } else if (mes == 4 && dia > 19) {
            signo = "TAURO ♉";
        } else if (mes == 5 && dia <= 20) {
            signo = "TAURO ♉";
        } else if (mes == 5 && dia > 20) {
            signo = "GÉMINIS ♊";
        } else if (mes == 6 && dia <= 20) {
            signo = "GÉMINIS ♊";
        } else if (mes == 6 && dia > 20) {
            signo = "CÁNCER ♋";
        } else if (mes == 7 && dia <= 22) {
            signo = "CÁNCER ♋";
        } else if (mes == 7 && dia > 22) {
            signo = "LEO ♌";
        } else if (mes == 8 && dia <= 22) {
            signo = "LEO ♌";
        } else if (mes == 8 && dia > 22) {
            signo = "VIRGO ♍";
        } else if (mes == 9 && dia <= 22) {
            signo = "VIRGO ♍";
        } else if (mes == 9 && dia > 22) {
            signo = "LIBRA ♎";
        } else if (mes == 10 && dia <= 22) {
            signo = "LIBRA ♎";
        } else if (mes == 10 && dia > 22) {
            signo = "ESCORPIO ♏";
        } else if (mes == 11 && dia <= 21) {
            signo = "ESCORPIO ♏";
        } else if (mes == 11 && dia > 21) {
            signo = "SAGITARIO ♐";
        } else if (mes == 12 && dia <= 21) {
            signo = "SAGITARIO ♐";
        } else if (mes == 12 && dia > 21) {
            signo = "CAPRICORNIO ♑";
        } else {
            signo = "Datos incorrectos";
        }

        // muestro el resultado
        System.out.println("Tu signo del zodiaco es " + signo);

    }

    public static void actividad4() {
        // variables para las dos notas, la media y el resultado de la recuperación
        double nota1, nota2, media;
        String recuperacion;

        // pido las dos notas al usuario
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota del primer examen ");
        nota1 = sc.nextDouble(); sc.nextLine();
        System.out.print("Nota del segundo examen ");
        nota2 = sc.nextDouble(); sc.nextLine();

        // calculo la media de los dos examenes
        media = (nota1 + nota2) / 2;

        // si la media es 5 o más está aprobado, si no pregunto por la recuperación
        if (media >= 5) {
            System.out.println("Tu nota de Programación es " + media);
        } else {
            System.out.print("¿Cuanto has sacado en la recuperación? (apto/no apto): ");
            recuperacion = sc.nextLine();

            // si la recuperación es apto la nota pasa a ser un 5, si no se queda la media.
            // segun internet para poder hacer la comparacion de si es o no si tienes un
            // string es usando equlsIgnoreCase porque el == es pa numerillos
            if (recuperacion.equalsIgnoreCase("apto")) {
                media = 5;
            }

            System.out.println("Tu nota de Programación es " + media);
        }
    }

    public static void actividad5() {
        // variable para guardar lo que elija el usuario en el menú
        int opcion;
        Scanner sc = new Scanner(System.in);
        // hacemos el horario de 8 a 15 para que salgan horas redondas sino se descuadra
        // el diseño del horario y no queda bonito
        // el do-while hace que el menú se repita hasta que el usuario elija 7 para
        // salir
        do {
            System.out.println("//////////////////////////////////////////////////");
            System.out.println("//              HORARIO DE CLASE                //");
            System.out.println("//              Introduce una opción:           //");
            System.out.println("//           1 a 5: Ver materias de ese día     //");
            System.out.println("//           6: Ver horario completo             //");
            System.out.println("//           7: Salir del programa              //");
            System.out.println("//////////////////////////////////////////////////");
            System.out.print("Has elegido la opción ");
            opcion = sc.nextInt(); sc.nextLine();

            // según lo que haya elegido muestro el horario de ese día o el completo
            switch (opcion) {
                case 1:
                    System.out.println(" HORARIO LUNES ");
                    System.out.println("08 - 09: Entornos de Desarrollo");
                    System.out.println("09 - 10: Lenguaje de Marcas");
                    System.out.println("10 - 11: Base de Datos");
                    System.out.println("11 - 12: RECREO");
                    System.out.println("12 - 13: Sistemas Informáticos");
                    System.out.println("13 - 14: Sistemas Informáticos");
                    System.out.println("14 - 15: Programación");
                    break;
                case 2:
                    System.out.println(" HORARIO MARTES ");
                    System.out.println("08 - 09: Sistemas Informáticos");
                    System.out.println("09 - 10: Digitalización");
                    System.out.println("10 - 11: IPPE");
                    System.out.println("11 - 12: RECREO");
                    System.out.println("12 - 13: Sostenibilidad");
                    System.out.println("13 - 14: Programación");
                    System.out.println("14 - 15: Programación");
                    break;
                case 3:
                    System.out.println(" HORARIO MIÉRCOLES ");
                    System.out.println("08 - 09: Programación");
                    System.out.println("09 - 10: Programación");
                    System.out.println("10 - 11: IPPE");
                    System.out.println("11 - 12: RECREO");
                    System.out.println("12 - 13: Base de Datos");
                    System.out.println("13 - 14: Base de Datos");
                    System.out.println("14 - 15: Programación");
                    break;
                case 4:
                    System.out.println(" HORARIO JUEVES ");
                    System.out.println("08 - 09: Lenguaje de Marcas");
                    System.out.println("09 - 10: Lenguaje de Marcas");
                    System.out.println("10 - 11: Base de Datos");
                    System.out.println("11 - 12: RECREO");
                    System.out.println("12 - 13: Base de Datos");
           
                    System.out.println("13 - 14: Programación");
                    System.out.println("14 - 15: Programación");
                    break;
                case 5:
                    System.out.println(" HORARIO VIERNES ");
                    System.out.println("08 - 09: Sistemas Informáticos");
                    System.out.println("09 - 10: Sistemas Informáticos");
                    System.out.println("10 - 11: Base de Datos");
                    System.out.println("11 - 12: RECREO");
                    System.out.println("12 - 13: Entornos de Desarrollo");
                    System.out.println("13 - 14: Entornos de Desarrollo");
                    System.out.println("14 - 15: IPPE");
                    break;
                case 6:
                    // muestro la tabla con todo el horario de la semana
                    System.out.println(
                            "                                                           ꧁𓊈𒆜HORARIO COMPLETO𒆜𓊉꧂                                                                  ");
                    System.out.println(
                            "------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(
                            "| HORA  | LUNES                 | MARTES                | MIÉRCOLES      | JUEVES             | VIERNES                |");
                    System.out.println(
                            "----------------------------------------------------------------------------------------------------------------------- ");
                    System.out.println(
                            "| 08-09 | Entornos de Desarrollo | Sistemas Informáticos | Programación   | Lenguaje de Marcas | Sistemas Informáticos  |");
                    System.out.println(
                            "| 09-10 | Lenguaje de Marcas    | Digitalización        | Programación   | Lenguaje de Marcas | Sistemas Informáticos  |");
                    System.out.println(
                            "| 10-11 | Base de Datos         | IPPE                  | IPPE           | Base de Datos      | Base de Datos          |");
                    System.out.println(
                            "| 11-12 | RECREO                | RECREO                | RECREO         | RECREO             | RECREO                 |");
                    System.out.println(
                            "| 12-13 | Sistemas Informáticos | Sostenibilidad        | Base de Datos  | Base de Datos      | Entornos de Desarrollo |");
                    System.out.println(
                            "| 13-14 | Sistemas Informáticos | Programación          | Base de Datos  | Programación       | Entornos de Desarrollo |");
                    System.out.println(
                            "| 14-15 | Programación          | Programación          | Programación   | Programación       | IPPE                   |");
                    System.out.println(
                            " ------------------------------------------------------------------------------------------------------------------------");
                    break;
                case 7:
                    System.out.println("¡¡¡HOY NO HAY CLASEEEEE!!!");
                    break;
                default:
                    System.out.println("Ese numero no vale, pon del 1 al 7 el que quieras jeje :D");
                    break;
            }

        } while (opcion != 7);

    }

    public static void actividad6() {
        // variables para guardar el puesto, los días de viaje, el estado civil y todo
        // lo del sueldo
        int puesto;
        int diasVisita;//(Al cliente)
        int estado;//(si es casao o no)
        double salarioBase = 0; //(lo vamos aumentando tipo contador)
        double totalDietas;//(lo que cubre la comida)
        double bruto;//(antes de los impuestos)
        double porcIrpf = 0;//(porcentaje de retencion segun si estas o no casado)
        double descuentoIrpf;//(irpf que le descuentan a los trabajadores)
        double salarioFinal;

        Scanner sc = new Scanner(System.in);

        // pido los datos del empleado: puesto, días de viaje y estado civil
        System.out.println("*** DATOS DEL EMPLEADO ***");
        System.out.println("1 - Programador junior");
        System.out.println("2 - Programador senior");
        System.out.println("3 - Jefe de proyecto  ");
        System.out.print("Introduce el cargo que tengas tu o el empleado: ");
        puesto = sc.nextInt(); sc.nextLine();

        System.out.print("¿Cuántos días has estado de viaje ? ");
        diasVisita = sc.nextInt(); sc.nextLine();

        System.out.println("1 - Soltero");
        System.out.println("2 - Casado");
        System.out.print("Introduce el estado civil (1 - 2): ");
        estado = sc.nextInt(); sc.nextLine();

        // asigno el sueldo base según el puesto que haya elegido
        switch (puesto) {
            case 1:
                salarioBase = 950;
                break;
            case 2:
                salarioBase = 1200;
                break;
            case 3:
                salarioBase = 1600;
                break;
            default:
                System.out.println("Puesto no válido.");
                return;
        }

        // calculo las dietas (30€ por cada día de viaje) y sumo al sueldo base para
        // tener el bruto
        totalDietas = diasVisita * 30;
        bruto = salarioBase + totalDietas;

        // el IRPF es distinto según si está soltero (25%) o casado (20%)
        if (estado == 1) {
            porcIrpf = 25;
        } else if (estado == 2) {
            porcIrpf = 20;
        } else {
            System.out.println("Estado civil no válido.");
            return;
        }

        // calculo el descuento del IRPF y el sueldo neto que le queda
        descuentoIrpf = bruto * (porcIrpf / 100);
        salarioFinal = bruto - descuentoIrpf;

        // muestro la nómina desglosada con todo
        System.out.println("----------------------------------------------");
        System.out.println("             NÓMINA DESGLOSADA                ");
        System.out.println("----------------------------------------------");
        System.out.println("Sueldo base:                      " + salarioBase);
        System.out.println("Dietas (" + diasVisita + " días de visita):      " + totalDietas);
        System.out.println("----------------------------------------------");
        System.out.println("Sueldo bruto:                     " + bruto + " €");
        System.out.println("Retención IRPF (" + (int) porcIrpf + "%):            " + descuentoIrpf); //he puesto int para que me salga el numero en entero sin decimales
        System.out.println("----------------------------------------------");
        System.out.println("Sueldo neto a cobrar:             " + salarioFinal);
        System.out.println("----------------------------------------------");

    }

    public static void actividad7() {
        // variables para contar positivos, negativos, sietes y para hacer la media
        int num;
        int positivos = 0;
        int negativos = 0;
        int cuantosSietes = 0;
        int sumaValores = 0;
        int totalValores = 0;
        double media = 0;

        Scanner sc = new Scanner(System.in);

        // voy pidiendo números hasta que el usuario ponga un 0 para parar
        System.out.println("Introduce números enteros (pon 0 para terminar): ");

        do {
            System.out.print("Introduce un número ➼ ");
            num = sc.nextInt(); sc.nextLine();

            // el 0 es solo para salir, no lo proceso
            if (num != 0) {
                // compruebo si es positivo o negativo y sumo al contador correspondiente
                if (num > 0) {
                    positivos++;
                } else {
                    negativos++;
                }

                // si el número es 7 o -7 lo cuento aparte
                if (num == 7 || num == -7) {
                    cuantosSietes++;
                }

                // voy acumulando la suma y cuántos números llevo para luego calcular la media
                sumaValores = sumaValores + num;
                totalValores++;
            }

        } while (num != 0);

        // muestro todos los resultados cuando el usuario para
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Cantidad de números positivos: " + positivos);
        System.out.println("Cantidad de números negativos: " + negativos);
        System.out.println("Veces que se ha repetido el 7 o el -7: " + cuantosSietes);

        // solo calculo la media si se ha introducido al menos un número
        if (totalValores > 0) {
            media = (double) sumaValores / totalValores;
            System.out.println("La media de los números introducidos es: " + media);
        } else {
            System.out.println("No se introdujo ningún número para hacer la media.");
        }

    }

    public static void actividad8() {
        // variables para los dos primeros términos de la serie y el siguiente que voy
        // calculando
        int cuantosTerminos;
        int primero = 0;
        int segundo = 1;
        int siguiente;

        Scanner sc = new Scanner(System.in);

        // pido cuántos términos quiere ver, tiene que ser mínimo 1
        System.out.print("Introduce un número entero para la serie (n >= 1) ➼ ");
        cuantosTerminos = sc.nextInt(); sc.nextLine();

        while (cuantosTerminos < 1) {
            System.out.println("El número debe ser como mínimo 1.");
            System.out.print("Introduce un valor correcto ➼ ");
            cuantosTerminos = sc.nextInt();
            sc.nextLine();
        }

        // siempre empiezo mostrando el 0 y el 1 que son los dos primeros de la serie
        System.out.print("Secuencia de Fibonacci: ");
        System.out.print(primero + ", " + segundo);

        // a partir de ahí cada término es la suma de los dos anteriores
        for (int i = 2; i <= cuantosTerminos; i++) {
            siguiente = primero + segundo;
            System.out.print(", " + siguiente);
            primero = segundo;
            segundo = siguiente;
        }

        System.out.println();

    }

    // función que comprueba si un número es primo siguiendo el pseudocódigo del enunciado
    public static boolean esPrimo(int n) {
        boolean primo = true;

        // el 1 y menores no son primos
        if (n <= 1) {
            primo = false;
        } else {
            // compruebo si tiene divisores hasta la raíz cuadrada
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    primo = false;
                    break; // rompo el bucle porque ya no es primo
                }
            }
        }
        return primo;
    }

    public static void actividad9() {
        System.out.println("--- NÚMEROS PRIMOS DEL 1 AL 100 ---");

        // recorro del 1 al 100 llamando a la función esPrimo()
        for (int n = 1; n <= 100; n++) {
            if (esPrimo(n)) {
                System.out.print(n + " ");
            }
        }

        System.out.println();
    }

    // función que cuenta los dígitos pares que tiene un número
    public static int contarPares(int numero) {
        int pares = 0;
        // paso el número a positivo con Math.abs por si meten un número negativo
        int copia = Math.abs(numero);

        // si el número es 0 directamente tiene 1 dígito par
        if (copia == 0) {
            return 1;
        }

        // voy sacando cifras de derecha a izquierda mientras queden dígitos
        while (copia > 0) {
            int digito = copia % 10; // con el resto de 10 me quedo con la última cifra
            // si el resto entre 2 es cero es que es par y lo cuento
            if (digito % 2 == 0) {
                pares++;
            }
            copia = copia / 10; // quito la última cifra dividiendo entre 10
        }

        return pares; // devuelvo el total de pares encontrados
    }

    // función que cuenta los dígitos impares que tiene un número
    public static int contarImpares(int numero) {
        int impares = 0;
        // paso el número a positivo con Math.abs por si meten un número negativo
        int copia = Math.abs(numero);

        // si el número es 0 no tiene ningún dígito impar
        if (copia == 0) {
            return 0;
        }

        // voy sacando cifras de derecha a izquierda mientras queden dígitos
        while (copia > 0) {
            int digito = copia % 10; // con el resto de 10 me quedo con la última cifra
            // si el resto entre 2 no es cero es que es impar y lo cuento
            if (digito % 2 != 0) {
                impares++;
            }
            copia = copia / 10; // quito la última cifra dividiendo entre 10
        }

        return impares; // devuelvo el total de impares encontrados
    }

    public static void actividad10() {
        int numero;
        Scanner sc = new Scanner(System.in);

        // pido el número al usuario
        System.out.print("Introduce un número entero ➼ ");
        numero = sc.nextInt(); sc.nextLine();

        // llamo a las dos funciones para contar pares e impares
        int pares = contarPares(numero);
        int impares = contarImpares(numero);

        // muestro el resultado exactamente con el formato del enunciado
        System.out.println("El " + numero + " contiene " + pares + " dígitos pares y " + impares + " dígitos impares");

    }

    // función recursiva que calcula el término n de la serie de Fibonacci
    public static int fibonacci(int n) {
        // caso base: si llega a 0 devuelve 0, si llega a 1 devuelve 1
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            // si no ha llegado al caso base se llama a sí misma sumando los dos anteriores
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void ampliacion() {
        // variable para guardar cuántos términos quiere ver el usuario
        int cuantosTerminos;
        Scanner sc = new Scanner(System.in);

        // pido el número, tiene que ser mínimo 1
        System.out.print("Introduce un número entero para la serie recursiva (n >= 1) ➼ ");
        cuantosTerminos = sc.nextInt(); sc.nextLine();

        while (cuantosTerminos < 1) {
            System.out.println("El número debe ser como mínimo 1.");
            System.out.print("Introduce un valor correcto ➼ ");
            cuantosTerminos = sc.nextInt();
            sc.nextLine();
        }

        // llamo a la función fibonacci() para cada posición de la serie
        System.out.print("Secuencia de Fibonacci (recursiva): ");
        for (int i = 0; i <= cuantosTerminos; i++) {
            if (i == 0) {
                System.out.print(fibonacci(i));
            } else {
                System.out.print(", " + fibonacci(i));
            }
        }

        System.out.println();

    }

    public static void main(String[] args) {

        // actividad1();
        // actividad2();
        // actividad3();
        // actividad4();
        // actividad5();
        // actividad6();
        // actividad7();
        // actividad8();
        // actividad9();
        actividad10();
        // ampliacion();

    }

}
