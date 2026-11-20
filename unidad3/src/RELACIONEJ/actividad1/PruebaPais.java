package RELACIONEJ.actividad1;

public class PruebaPais {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main tenemos que probar el funcionamiento de la clase
        System.out.println("=== PRUEBAS DE LA CLASE PAIS ===");

        // aqui hacemos esto porque probamos primero a crear el objeto vacio y rellenar con los set
        Pais espana = new Pais();
        espana.setNombre("Espana");
        espana.setPoblacion(47420000);
        espana.setPib(1426000.0);

        // esto sirve para probar el constructor con parametros pasandole los datos del tiron
        Pais francia = new Pais("Francia", 67750000, 2778000.0);

        // esto sirve para imprimir los datos llamando a nuestra funcion imprimePais
        System.out.println("--- Datos de Espana ---");
        espana.imprimePais();

        System.out.println("--- Datos de Francia ---");
        francia.imprimePais();

        // aqui hacemos esto porque quiero comprobar que el calculo suelto del pib per capita coincide
        System.out.println("Calculo suelto para verificar:");
        System.out.println("El PIB per capita de " + espana.getNombre() + " es: " + espana.pibPerCapita());
    }
}
