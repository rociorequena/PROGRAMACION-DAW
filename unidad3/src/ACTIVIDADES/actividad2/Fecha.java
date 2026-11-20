package ACTIVIDADES.actividad2;

public class Fecha {
    // aqui hacemos esto porque los atributos tienen que ser privados para que no los toquen desde fuera
    private int dia;
    private int mes;
    private int anio;

    // esto sirve para crear una fecha vacia por defecto
    public Fecha() {
    }

    // esto sirve para crear una fecha pasandole directamente el dia, mes y anio
    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // esto sirve para duplicar un objeto fecha
    public Fecha(Fecha copia) {
        this.dia = copia.getDia();
        this.mes = copia.getMes();
        this.anio = copia.getAnio();
    }

    // aqui creamos los set y los get para acceder a los datos de forma controlada
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // esto sirve para imprimir la fecha en formato dia/mes/anio
    public void imprimeFecha() {
        System.out.println(this.getDia() + "/" + this.getMes() + "/" + this.getAnio());
    }
}
