import java.util.Scanner;

// Defino la excepción para el ejercicio 5
class NumeroNegativoException extends Exception {
    public NumeroNegativoException(String mensaje) {
        super(mensaje);
    }
}

public class Examen {

    // defino las constantes de los precios base del ejercicio 1
    final static double PRECIO_NORMAL = 8.0;
    final static double PRECIO_ESPECTADOR = 5.0; // miércoles
    final static double PRECIO_PAREJA = 11.0; // jueves pareja
    final static double DESCUENTO_TARJETA = 0.10; // 10%

    // He metido todos los ejercicios en una funncion con el numero del ejercicio
    // independeientemente de que
    // esté en funcionamiento en otra funcion, porque asi me aclaraba yo a la hora
    // de ejecutarlos.

    public static void ejercicio1() {
        Scanner sc = new Scanner(System.in);

        // declaro las variables para guardar lo que meta el usuario
        int personas;
        int dia;
        boolean conTarjeta = false;

        // variables que vamos a usar para hacer calculos
        int parejas = 0;
        int sueltas = 0;
        double precioTotal = 0;
        double descuento = 0;
        double aPagar = 0;

        System.out.println("Venta de entradas CineCampa");
        System.out.println("Introduce el número de entradas ");
        personas = sc.nextInt();
        sc.nextLine();

        // he usado meter por numero del 1 al 7 porque asi es mas corto que estar
        // escribiendo todos los dias de la semana
        System.out.println("Introduce el día de la semana con un número ");
        dia = sc.nextInt();
        sc.nextLine();

        // Ponemos el valor con true o false
        System.out.println("¿Tiene tarjeta CineCampa? Pon true o false ");
        conTarjeta = sc.nextBoolean();
        sc.nextLine();

        System.out.println("Aquí tienes las entradas. Gracias por comprar con nosotros");

        // he decidido usar un switch porque según el número de día hay una tarifa
        // distinta
        switch (dia) {
            case 3:
                // el 3 es miércoles (día del espectador)
                sueltas = personas;
                precioTotal = sueltas * PRECIO_ESPECTADOR;
                System.out.println("Entradas individuales " + sueltas);
                System.out.println("Precio por entrada individual " + PRECIO_ESPECTADOR + "0 €");
                break;

            case 4:
                // el 4 es jueves (día de pareja)
                // divido entre 2 para sacar las parejas completas
                parejas = personas / 2;
                // sacamos las sueltas que hay con el resto de la división que es 2
                sueltas = personas % 2;

                // calculo el precio sumando las parejas y los sueltos
                precioTotal = (parejas * PRECIO_PAREJA) + (sueltas * PRECIO_NORMAL);

                if (parejas > 0) {
                    System.out.println("Entradas grupales " + parejas);
                    System.out.println("Precio por entrada individual " + PRECIO_PAREJA + "0 €");
                }
                if (sueltas > 0) {
                    System.out.println("Entradas individuales " + sueltas);
                    System.out.println("Precio por entrada individual " + PRECIO_NORMAL + "0 €");
                }
                break;

            default:
                // precio normal si no cumple ninguno de los 2 casos anteriores
                sueltas = personas;
                precioTotal = sueltas * PRECIO_NORMAL;
                System.out.println("Entradas individuales " + sueltas);
                System.out.println("Precio por entrada individual " + PRECIO_NORMAL + "0 €");
                break;
        }

        // he decidido aplicar el 10% de descuento al final si tiene la tarjeta para que
        // quede limpio y
        // no tener que estar haciendo el descuento en cada caso del switch
        if (conTarjeta) {
            descuento = precioTotal * DESCUENTO_TARJETA;
        } else {
            descuento = 0.0;
        }

        aPagar = precioTotal - descuento;

        // le decimos al usuario el precio total, el descuento y lo que tiene que pagar
        // ya sea que tiene o no tienen descuento
        System.out.println("Total " + precioTotal + "0 €");
        System.out.println("Descuento " + descuento + "0 €");
        System.out.println("A pagar " + aPagar + "0 €");
    }

    // Creamos la funcion para cuando las personas hagan su eleccion
    public static int solicitarAccionHumano(Scanner sc) {
        int jugada;
        System.out.println("Introduce tu jugada (1 es piedra, 2 es papel, 3 es tijera y el -1 para salir) ");
        jugada = sc.nextInt();
        sc.nextLine();
        return jugada;
    }

    // Creamos otra funcion que va a ser la que aleatoriamente haga el programa
    public static int generarAccionOrdenador() {
        // hacemos la selecicion de manera aleatoria con Math.random() y
        // lo multiplicamos por 3 para que nos de un numero entre 0 y 2,
        int aleatorio = (int) (Math.random() * 3) + 1;
        return aleatorio;
    }

    // Aqui aplicamos las funciones que hemos creado antes y decimos que ocurre en
    // cada caso
    public static String nombreJugada(int valor) {
        if (valor == 1) {
            return "piedra";
        } else if (valor == 2) {
            return "papel";
        } else if (valor == 3) {
            return "tijera";
        } else {
            return "desconocido";
        }
    }

    // una vez creadas las funciones independientes de lo que va a hacer cada
    // elemento y su funcion,
    // aqui creamos la funcion principal que va a ser la que se ejecute y haga el
    // juego
    public static void juego() {
        Scanner sc = new Scanner(System.in);
        int victoriasOrdenador = 0;
        int jugadaUsuario = 0;
        int jugadaMaquina = 0;

        System.out.println(" JUEGO PIEDRA, PAPEL O TIJERA ");

        // he decidido usar un while porque se repite mientras no meta -1 y el ordenador
        // no llegue a 5
        while (jugadaUsuario != -1 && victoriasOrdenador < 5) {
            jugadaUsuario = solicitarAccionHumano(sc);

            // si mete -1 sale del juego
            if (jugadaUsuario == -1) {
                System.out.println("Te has salido del juego");
            } else if (jugadaUsuario >= 1 && jugadaUsuario <= 3) {
                jugadaMaquina = generarAccionOrdenador();
                System.out.println("Tú has sacado " + nombreJugada(jugadaUsuario) + "  El ordenador ha sacado "
                        + nombreJugada(jugadaMaquina));

                // compruebo quién gana con if-else
                if (jugadaUsuario == jugadaMaquina) {
                    System.out.println("¡Empate!");
                } else if ((jugadaUsuario == 1 && jugadaMaquina == 3) ||
                        (jugadaUsuario == 2 && jugadaMaquina == 1) ||
                        (jugadaUsuario == 3 && jugadaMaquina == 2)) {
                    // gana el usuario
                    System.out.println("Muyy bieen le has ganado a la máquina, sigue así!!!!");
                } else {
                    // gana el ordenador
                    System.out.println("Vayaa, te ha ganado un programa... Sigue jugando");
                    victoriasOrdenador++;
                    System.out.println("El ordenador te ha ganado  " + victoriasOrdenador + " de 5");
                }
            } else {
                System.out.println("Opción incorrecta. Tienes que meter 1, 2, 3 o -1.");
            }
        }

        if (victoriasOrdenador == 5) {
            System.out.println("Ya se ha acabado el juego, el ordenador te ha ganado 5 veces");
        }
    }

    public static void ejercicio2() {
        juego();
    }

    public static void ejercicio3() {
        Scanner sc = new Scanner(System.in);

        // Declaramos las variables que vamos a usar y las ponemos a 0 para que no den
        // error al hacer las operaciones, por si acaso
        int numero;
        int contador = 0;
        int sumaImpares = 0;
        int mayorPar = 0;
        int menorNegativo = 0;

        // averiguamos si se ha metido alguno de estos casos
        boolean hayParesPositivos = false;
        boolean hayNegativos = false;
        boolean hayImpares = false;

        System.out.println("Introduce números positivos o negativos (mete 0 para terminar) ");
        numero = sc.nextInt();
        sc.nextLine();

        // he decidido usar un while porque se repite hasta que el usuario meta 0
        while (numero != 0) {
            contador++;

            // si el resto entre 2 es distinto de 0 es impar
            if (numero % 2 != 0) {
                sumaImpares = sumaImpares + numero;
                hayImpares = true;
            }

            // compruebo si es par y a la vez positivo
            if (numero % 2 == 0 && numero > 0) {
                if (!hayParesPositivos) {
                    mayorPar = numero;
                    hayParesPositivos = true;
                } else if (numero > mayorPar) {
                    mayorPar = numero;
                }
            }

            // compruebo si es negativo
            if (numero < 0) {
                if (!hayNegativos) {
                    menorNegativo = numero;
                    hayNegativos = true;
                } else if (numero < menorNegativo) {
                    menorNegativo = numero;
                }
            }

            System.out.println("Introduce otro número (mete 0 si quieres terminar) ");
            numero = sc.nextInt();
            sc.nextLine();
        }

        // muestro los resultados
        System.out.println(" ***RESULTADOS***");
        System.out.println("Cantidad de números introducido " + contador);

        // si no hay impares mostramos 0
        if (hayImpares) {
            System.out.println("Suma de los impares " + sumaImpares);
        } else {
            System.out.println("Suma de los impares 0");
        }

        // si no hay pares positivos mostramos 0
        if (hayParesPositivos) {
            System.out.println("Mayor de los números pares positivos " + mayorPar);
        } else {
            System.out.println("Mayor de los números pares positivos 0");
        }

        // si no hay negativos mostramos 0
        if (hayNegativos) {
            System.out.println("Menor de los números negativos " + menorNegativo);
        } else {
            System.out.println("Menor de los números negativos 0");
        }
    }

    public static void imprimeTablero(boolean valor) {
        // he decidido usar un if-else si es true saca el 4 en raya y si es false el 3
        // en raya
        if (valor) {
            // Tablero 4 en raya con 7 columnas
            System.out.println(" |   |   |   |   |   |   |   |");
            System.out.println(" |   |   |   |   |   |   |   |");
            System.out.println(" |   |   | X |   |   |   |   |");
            System.out.println(" |   |   | O | X |   |   |   |");
            System.out.println(" |   | X | O | O |   |   |   |");
            System.out.println(" | X | O | X | O | X |   |   |");
            System.out.println("------------------------------");
            System.out.println("  0   1    2   3   4   5   6");
        } else {
            // Tablero 3 en raya con 3 columnas
            System.out.println("| X | O | X |");
            System.out.println("-------------");
            System.out.println("|   | O |   |");
            System.out.println("-------------");
            System.out.println("|   | X |   |");
            System.out.println("-------------");
            System.out.println("  0   1   2  ");
        }
    }

    public static void ejercicio4() {
        System.out.println("Tablero 4 en raya (true):");
        imprimeTablero(true);

        System.out.println();

        System.out.println("Tablero 3 en raya (false):");
        imprimeTablero(false);
    }

    public static void contarPositivos() {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        int numero = 0;
        boolean seguir = true;

        System.out.println("Introduce números positivos (mete 0 si quieres terminar) ");

        // usamos try catch para recoger la excepcion que anteriormente hemos creado y
        // que se lanza cuando el usuario mete un número negativo
        try {
            while (seguir) {
                System.out.println("Introduce un número entero ");
                numero = sc.nextInt();
                sc.nextLine();

                // si es negativo usamos la excepcion que hemos creado y el mensaje de error
                if (numero < 0) {
                    throw new NumeroNegativoException("Has introducido un número negativo");
                }

                // si es 0 termina de forma normal
                if (numero == 0) {
                    seguir = false;
                } else {
                    contador++;
                }
            }
            System.out.println("Has introducido " + contador + " números positivos.");

        } catch (NumeroNegativoException e) {
            // Decimos que el programa se detiene porque el usuario ha introducido un número
            // negativo
            // y mostramos el mensaje de la excepción
            System.out.println("El programa ha finalizado porque has introducido un número negativo.");
        }
    }

    public static void ejercicio5() {
        contarPositivos();
    }

    public static void main(String[] args) {

        ejercicio1();
        // ejercicio2();
        // ejercicio3();
        // ejercicio4();
        // ejercicio5();
    }
}
