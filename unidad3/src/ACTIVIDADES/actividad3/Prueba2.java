package ACTIVIDADES.actividad3;

public class Prueba2 {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main probamos las clases Persona y Vehiculo
        System.out.println("=== 1. CREACIÓN CON CONSTRUCTOR POR DEFECTO Y LOS SET ===");

        // aqui hacemos esto porque creamos un vehiculo vacio y le metemos los datos con los set
        Vehiculo coche1 = new Vehiculo();
        coche1.setMarca("Seat");
        coche1.setReferencia("Ibiza");
        coche1.setModelo(2019);
        coche1.setPlaca("1234-XYZ");
        coche1.setColor("Rojo");
        coche1.setValor(12000);

        // esto sirve para crear la persona y asignarle el coche con setVehiculo
        Persona persona1 = new Persona();
        persona1.setDocId("12345678A");
        persona1.setNombre("Alba");
        persona1.setApellido("Navarro");
        persona1.setFechaNac("15/03/1997");
        persona1.setGenero('F');
        persona1.setVehiculo(coche1);

        // esto sirve para imprimir los datos de persona1 y su coche
        persona1.imprimePersona();

        System.out.println("=== 2. CREACIÓN CON CONSTRUCTOR POR PARÁMETROS ===");
        // esto sirve para crear el vehiculo y la persona directamente con sus datos
        Vehiculo coche2 = new Vehiculo("Toyota", "Corolla", 2023, "5678-ABC", "Blanco", 25000);
        Persona persona2 = new Persona("87654321B", "Marcos", "Sánchez", "22/07/1992", 'M', coche2);
        persona2.imprimePersona();

        System.out.println("=== 3. PRUEBA DE CAMBIAR VALOR Y CALCULAR IMPUESTO ===");
        // aqui hacemos esto para probar los metodos especificos del diagrama
        System.out.println("Impuesto del coche antes de cambiar el valor:");
        System.out.println("Impuesto de Toyota: " + coche2.calcularImpuesto() + "€");

        // esto sirve para cambiar el valor con cambiarValor()
        coche2.cambiarValor(20000);
        System.out.println("He cambiado el valor del coche a 20.000€ con cambiarValor().");
        System.out.println("Nuevo valor: " + coche2.getValor() + "€");
        System.out.println("Nuevo impuesto calculado: " + coche2.calcularImpuesto() + "€");

        System.out.println("=== 4. PRUEBA DE LOS MÉTODOS crearVehiculo Y crearPersona DEL DIAGRAMA ===");
        // aqui hacemos esto para probar los metodos crearVehiculo y crearPersona que pide el UML
        Vehiculo coche3 = new Vehiculo();
        coche3.crearVehiculo("Ford", "Focus", 2021, "9999-LMN", "Azul", 18000);

        Persona persona3 = new Persona();
        persona3.crearPersona("11223344C", "Elena", "Molina", "05/11/2000", 'F', coche3);
        persona3.imprimePersona();

        System.out.println("=== 5. DEMOSTRACIÓN DEL CONSTRUCTOR POR COPIA ===");
        // esto sirve para verificar que la copia no altera al objeto original
        Persona persona4 = new Persona(persona2);
        persona4.setNombre("Andrés");
        persona4.setApellido("Sánchez Cano");
        persona4.getVehiculo().setColor("Negro");

        System.out.println("Datos de persona4 (copia modificada):");
        persona4.imprimePersona();

        System.out.println("Comprobamos que persona2 sigue intacta con sus datos originales:");
        persona2.imprimePersona();
    }
}
