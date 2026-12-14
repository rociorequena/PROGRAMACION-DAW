package relacionEJ.actividad1;

public class PilaEstatica {
    // Atributos privados: vector de tamaño fijo y contador total que marca el tope actual
    private int[] vector;
    private int total;

    // Constructor por defecto que inicializa una pila estatica de 5 posiciones vacias
    public PilaEstatica() {
        int[] inicial = {0, 0, 0, 0, 0};
        this.vector = inicial;
        this.total = 0;
    }

    // Constructor por parametros para indicar la capacidad fija de la pila
    public PilaEstatica(int capacidad) {
        this.vector = new int[capacidad];
        this.total = 0;
    }

    // Constructor por copia que duplica la pila estatica sin compartir la referencia del vector
    public PilaEstatica(PilaEstatica copia) {
        this.total = copia.getTotal();
        this.vector = new int[copia.getVector().length];
        for (int i = 0; i < copia.getVector().length; i++) {
            this.vector[i] = copia.getVector()[i];
        }
    }

    // Metodos get y set para consultar y modificar los atributos
    public int[] getVector() {
        return this.vector;
    }

    public void setVector(int[] vector) {
        this.vector = vector;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    // Inserta un numero en la posicion total controlando no superar el tope del vector y devuelve el array
    public int[] push(int numero) {
        if (this.total < this.vector.length) {
            this.vector[this.total] = numero;
            this.total++;
        } else {
            System.out.println("La pila estatica esta llena, no se puede insertar el " + numero);
        }
        return this.vector;
    }

    // Elimina el ultimo numero introducido y lo devuelve; controla que la pila no este vacia
    public int pop() {
        if (this.total > 0) {
            this.total--;
            int eliminado = this.vector[this.total];
            this.vector[this.total] = 0;
            return eliminado;
        } else {
            System.out.println("La pila estatica esta vacia, no se puede sacar ningun numero.");
            return -1;
        }
    }

    // Muestra los elementos almacenados actualmente en la pila desde 0 hasta total
    public void mostrarPila() {
        System.out.print("Pila estatica (total = " + this.getTotal() + "/" + this.getVector().length + "): { ");
        for (int i = 0; i < this.getTotal(); i++) {
            System.out.print(this.getVector()[i]);
            if (i < this.getTotal() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }
}
