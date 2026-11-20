package ACTIVIDADES.actividad2;

public class Prueba {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main probamos la clase Persona, Fecha y Ciudad
        System.out.println("=== 1. CREACIÓN CON CONSTRUCTOR POR DEFECTO Y MODIFICACIÓN CON LOS SET ===");

        // aqui hacemos esto porque creamos la persona vacia para rellenarla poco a poco con los set
        Persona persona1 = new Persona();

        // esto sirve para meterle los datos a persona1
        persona1.setCedula("12345678A");
        persona1.setNombre("Carlos");
        persona1.setApellido("Fernández");
        persona1.setGenero('M');

        // esto sirve para crear los objetos de fecha y ciudades y asignarselos
        Fecha fecha1 = new Fecha(14, 5, 1998);
        persona1.setFechaNacimiento(fecha1);

        Ciudad ciudadNac1 = new Ciudad(18001, "Granada", 958);
        Ciudad ciudadRes1 = new Ciudad(28001, "Madrid", 91);
        persona1.setCiudadNacimiento(ciudadNac1);
        persona1.setCiudadResidencia(ciudadRes1);

        // esto sirve para imprimir los datos de persona1
        persona1.imprimePersona();

        System.out.println("=== 2. CREACIÓN CON CONSTRUCTOR POR PARÁMETROS ===");

        // aqui hacemos esto porque creamos primero los objetos asociados para pasarselos directamente en el constructor
        Fecha fecha2 = new Fecha(23, 11, 2001);
        Ciudad ciudadNac2 = new Ciudad(41001, "Sevilla", 954);
        Ciudad ciudadRes2 = new Ciudad(29001, "Málaga", 952);

        Persona persona2 = new Persona("87654321B", "Lucía", "Gómez", 'F', fecha2, ciudadNac2, ciudadRes2);
        persona2.imprimePersona();

        System.out.println("=== 3. MODIFICACIÓN DE ATRIBUTOS MEDIANTE LOS SET ===");
        // aqui hacemos esto para probar que los metodos set modifican los valores correctamente
        persona2.setApellido("Gómez Ruiz");
        Ciudad nuevaResidencia = new Ciudad(18001, "Granada", 958);
        persona2.setCiudadResidencia(nuevaResidencia);

        System.out.println("Datos actualizados de persona2:");
        persona2.imprimePersona();

        System.out.println("=== 4. DEMOSTRACIÓN DE CONSTRUCTOR POR COPIA ===");
        // esto sirve para comprobar que al modificar una copia no se cambia la original
        Persona persona3 = new Persona(persona2);
        persona3.setNombre("María");
        persona3.setApellido("López");
        persona3.setCedula("99999999Z");

        System.out.println("Datos de persona3 (copia modificada):");
        persona3.imprimePersona();

        System.out.println("Comprobamos que persona2 sigue intacta sin modificarse:");
        persona2.imprimePersona();
    }
}
