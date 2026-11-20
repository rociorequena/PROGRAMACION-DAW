package RELACIONEJ.actividad6;

public class Carta {
    // aqui hacemos esto porque los atributos deben estar protegidos con private
    private int valor; // valor entre 1 y 12
    private Palo palo;

    // aqui hacemos esto porque creamos el constructor por defecto
    // esto sirve para crear una carta por defecto
    public Carta() {
        this.valor = 1;
        this.palo = Palo.OROS;
    }

    // esto sirve para crear la carta asignandole directamente su valor y su palo
    public Carta(int valor, Palo palo) {
        // aqui hacemos esto porque una baraja espanola va del 1 al 12
        if (valor >= 1 && valor <= 12) {
            this.valor = valor;
        } else {
            this.valor = 1;
        }
        this.palo = palo;
    }

    // aqui hacemos esto porque creamos el constructor por copia
    // esto sirve para crear una carta exactamente igual a otra
    public Carta(Carta copia) {
        this.valor = copia.getValor();
        this.palo = copia.getPalo();
    }

    // aqui creamos los set y los get para acceder a los datos
    public int getValor() {
        return this.valor;
    }

    public void setValor(int valor) {
        if (valor >= 1 && valor <= 12) {
            this.valor = valor;
        }
    }

    public Palo getPalo() {
        return this.palo;
    }

    public void setPalo(Palo palo) {
        this.palo = palo;
    }

    // esto sirve para mostrar la carta por consola como pide el enunciado: imprimeCarta()
    public void imprimeCarta() {
        System.out.println(this.getValor() + " de " + this.getPalo());
    }
}
