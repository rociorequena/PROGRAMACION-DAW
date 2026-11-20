package RELACIONEJ.actividad2;

public class Racional {
    // aqui hacemos esto porque los atributos tienen que ser privados para cumplir la encapsulacion
    private int numerador;
    private int denominador;

    // aqui hacemos esto porque necesitamos un constructor por defecto que inicie en 0/1 para evitar dividir por 0
    public Racional() {
        this.numerador = 0;
        this.denominador = 1;
    }

    // esto sirve para crear una fraccion con numerador y denominador pasados por parametro
    public Racional(int numerador, int denominador) {
        this.numerador = numerador;
        // aqui hacemos esto porque el denominador nunca puede ser cero en una fraccion
        if (denominador == 0) {
            System.out.println("Aviso: El denominador no puede ser 0, se le asigna 1 por defecto");
            this.denominador = 1;
        } else {
            this.denominador = denominador;
        }
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para crear una copia exacta de otro numero racional
    public Racional(Racional copia) {
        this.numerador = copia.getNumerador();
        this.denominador = copia.getDenominador();
    }

    // esto sirve para cambiar el numerador como pide el enunciado
    public void asignaNumerador(int x) {
        this.numerador = x;
    }

    // esto sirve para cambiar el denominador comprobando que no sea cero
    public void asignaDenominador(int y) {
        // aqui hacemos esto porque no podemos permitir denominador 0
        if (y == 0) {
            System.out.println("Error: No se puede poner denominador 0");
        } else {
            this.denominador = y;
        }
    }

    // aqui creamos los set y los get para acceder a los atributos de forma segura
    public int getNumerador() {
        return this.numerador;
    }

    public void setNumerador(int numerador) {
        this.numerador = numerador;
    }

    public int getDenominador() {
        return this.denominador;
    }

    public void setDenominador(int denominador) {
        if (denominador != 0) {
            this.denominador = denominador;
        } else {
            System.out.println("Error: El denominador no puede ser 0");
        }
    }

    // esto sirve para imprimir la fraccion por pantalla en formato a/b
    public void imprimirRacional() {
        System.out.println(this.getNumerador() + "/" + this.getDenominador());
    }

    // esto sirve para poder imprimir pasando un objeto Racional como parametro
    public static void imprimirRacional(Racional r) {
        if (r != null) {
            r.imprimirRacional();
        }
    }

    // =========================================================================
    // FUNCIONES ESTATICAS (LIBRERIA DE FUNCIONES):
    // aqui hacemos esto porque el profesor dijo en clase que no son metodos sino funciones
    // como vimos en la diapositiva 15 con la clase Matematicas
    // =========================================================================

    // esto sirve para sumar dos racionales con la formula: (a*d + b*c) / (b*d)
    public static Racional suma(Racional a, Racional b) {
        // aqui hacemos esto porque usamos los get para no tocar los atributos a lo bruto
        int num = (a.getNumerador() * b.getDenominador()) + (a.getDenominador() * b.getNumerador());
        int den = a.getDenominador() * b.getDenominador();
        return new Racional(num, den);
    }

    // esto sirve para restar dos racionales con la formula: (a*d - b*c) / (b*d)
    public static Racional resta(Racional a, Racional b) {
        int num = (a.getNumerador() * b.getDenominador()) - (a.getDenominador() * b.getNumerador());
        int den = a.getDenominador() * b.getDenominador();
        return new Racional(num, den);
    }

    // esto sirve para multiplicar dos racionales: (a*c) / (b*d)
    public static Racional producto(Racional a, Racional b) {
        int num = a.getNumerador() * b.getNumerador();
        int den = a.getDenominador() * b.getDenominador();
        return new Racional(num, den);
    }

    // esto sirve para dividir dos racionales multiplicando en cruz: (a*d) / (b*c)
    public static Racional division(Racional a, Racional b) {
        int num = a.getNumerador() * b.getDenominador();
        int den = a.getDenominador() * b.getNumerador();
        return new Racional(num, den);
    }

    // esto sirve para comprobar si dos fracciones son equivalentes multiplicando en cruz
    public static boolean esIgual(Racional a, Racional b) {
        return (a.getNumerador() * b.getDenominador()) == (a.getDenominador() * b.getNumerador());
    }

    // =========================================================================
    // dejo tambien las llamadas de instancia por si se usan sobre el objeto
    // =========================================================================
    public Racional suma(Racional b) {
        return Racional.suma(this, b);
    }

    public Racional resta(Racional b) {
        return Racional.resta(this, b);
    }

    public Racional producto(Racional b) {
        return Racional.producto(this, b);
    }

    public Racional division(Racional b) {
        return Racional.division(this, b);
    }

    public boolean esIgual(Racional b) {
        return Racional.esIgual(this, b);
    }
}
