package relacionEJ.actividad1;

public class PilaDinamica {
    // Atributos privados: vector dinamico que cambia de tamaño y atributo total informativo
    private int[] vector;
    private int total;

    // Constructor por defecto que inicia la pila con un vector vacio de longitud 0
    public PilaDinamica() {
        this.vector = new int[0];
        this.total = 0;
    }

    // Constructor por copia que duplica la pila dinamica sin compartir referencia
    public PilaDinamica(PilaDinamica copia) {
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
        this.total = vector.length;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    // Crea un vector con una posicion mas, copia los elementos actuales, inserta el nuevo al final y lo devuelve
    public int[] push(int numero) {
        int[] nuevoVector = new int[this.vector.length + 1];

        for (int i = 0; i < this.vector.length; i++) {
            nuevoVector[i] = this.vector[i];
        }

        nuevoVector[nuevoVector.length - 1] = numero;
        this.vector = nuevoVector;
        this.total = this.vector.length;

        return this.vector;
    }

    // Elimina el ultimo numero reduciendo el tamaño del vector en una posicion y lo devuelve
    public int pop() {
        if (this.vector.length == 0) {
            System.out.println("La pila dinamica esta vacia, no se puede sacar ningun numero.");
            return -1;
        }

        // Guarda el ultimo elemento antes de crear el nuevo vector reducido
        int eliminado = this.vector[this.vector.length - 1];
        int[] nuevoVector = new int[this.vector.length - 1];

        for (int i = 0; i < nuevoVector.length; i++) {
            nuevoVector[i] = this.vector[i];
        }

        this.vector = nuevoVector;
        this.total = this.vector.length;

        return eliminado;
    }

    // Muestra el contenido actual de la pila dinamica y el valor informativo de total
    public void mostrarPila() {
        System.out.print("Pila dinamica (total = " + this.getTotal() + "): { ");
        for (int i = 0; i < this.getVector().length; i++) {
            System.out.print(this.getVector()[i]);
            if (i < this.getVector().length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }
}
