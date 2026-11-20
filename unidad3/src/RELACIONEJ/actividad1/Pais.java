package RELACIONEJ.actividad1;

public class Pais {
    // aqui hacemos esto porque el profesor nos pide que los atributos sean siempre
    // privados para encapsular
    private String nombre;
    private long poblacion;
    private double pib; // esto sirve para guardar el valor del PIB

    // aqui hacemos esto porque en el main necesitamos crear un pais vacio para
    // luego usar los set
    public Pais() {
        this.nombre = "";
        this.poblacion = 0;
        this.pib = 0.0;
    }

    // esto sirve para crear el pais pasandole directamente todos los datos de golpe
    public Pais(String nombre, long poblacion, double pib) {
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.pib = pib;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para crear una copia exacta de otro objeto pais
    public Pais(Pais copia) {
        this.nombre = copia.getNombre();
        this.poblacion = copia.getPoblacion();
        this.pib = copia.getPib();
    }

    // aqui hacemos los get y set porque acceder a los atributos directamente es
    // suspenso automatico
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getPoblacion() {
        return this.poblacion;
    }

    public void setPoblacion(long poblacion) {
        this.poblacion = poblacion;
    }

    public double getPib() {
        return this.pib;
    }

    public void setPib(double pib) {
        this.pib = pib;
    }

    // esto sirve para calcular el PIB per capita con la formula exacta que nos da
    // el profesor: PIB * 100000 / poblacion
    public double pibPerCapita() {
        // aqui hacemos esto porque si la poblacion fuera 0 daria error de division por
        // cero
        if (this.getPoblacion() == 0) {
            return 0.0;
        }
        // usamos this.getPib() y this.getPoblacion() para respetar las buenas practicas
        return (this.getPib() * 100000.0) / this.getPoblacion();
    }

    // esto sirve por si el profesor llama a la funcion como calcularPibPerCapita
    public double calcularPibPerCapita() {
        return this.pibPerCapita();
    }

    // esto sirve para mostrar por consola todos los datos del pais de forma bonita
    public void imprimePais() {
        System.out.println("Pais: " + this.getNombre());
        System.out.println("Poblacion: " + this.getPoblacion() + " habitantes");
        System.out.println("PIB: " + this.getPib() + " millones");
        System.out.printf("PIB per capita: %.2f%n", this.calcularPibPerCapita());
        System.out.println("----------------------------------------");
    }
}
