package relacionEJ.actividad1;

public class PruebaPilas {
    public static void main(String[] args) {
        // Prueba de la version estatica (a)
        System.out.println("=== VERSION A: PILA ESTATICA ===");
        PilaEstatica pila1 = new PilaEstatica();

        // Inserta 5 numeros hasta alcanzar el tope de la pila
        pila1.push(10);
        pila1.push(20);
        pila1.push(30);
        pila1.push(40);
        pila1.push(50);
        pila1.mostrarPila();

        // Intenta insertar un sexto numero para comprobar el control de pila llena
        pila1.push(60);

        // Saca dos elementos con pop (el ultimo en entrar es el primero en salir)
        System.out.println("Elemento sacado con pop: " + pila1.pop());
        System.out.println("Elemento sacado con pop: " + pila1.pop());
        pila1.mostrarPila();

        // Vacia el resto de la pila y prueba un pop con la pila vacia
        pila1.pop();
        pila1.pop();
        pila1.pop();
        pila1.mostrarPila();
        pila1.pop();

        // Prueba de la version dinamica (b)
        System.out.println();
        System.out.println("=== VERSION B: PILA DINAMICA ===");
        PilaDinamica pila2 = new PilaDinamica();
        pila2.mostrarPila();

        // El vector aumenta su tamaño en cada insercion
        pila2.push(5);
        pila2.push(15);
        pila2.push(25);
        pila2.push(35);
        pila2.mostrarPila();

        // Extrae elementos reduciendo el tamaño del vector
        System.out.println("Elemento sacado con pop: " + pila2.pop());
        pila2.mostrarPila();

        System.out.println("Elemento sacado con pop: " + pila2.pop());
        System.out.println("Elemento sacado con pop: " + pila2.pop());
        System.out.println("Elemento sacado con pop: " + pila2.pop());
        pila2.mostrarPila();

        // Comprueba el control de error cuando la pila dinamica esta vacia
        pila2.pop();
    }
}
