package ACTIVIDADES.actividad4;

public class Prueba3 {
    public static void main(String[] args) {
        // aqui hacemos esto porque en el main probamos todas las clases del diagrama E-R
        System.out.println("=== 1. CREACIÓN CON CONSTRUCTORES POR DEFECTO Y LOS SET ===");

        // aqui hacemos esto porque creamos los objetos vacios y les asignamos los datos con los set
        Categoria cat1 = new Categoria();
        cat1.setCodigo(1);
        cat1.setNombre("Frenos y Suspensión");

        Pieza pieza1 = new Pieza();
        pieza1.setCodigo(101);
        pieza1.setNombre("Pastilla de freno delantera");
        pieza1.setColor("Negro");
        pieza1.setPrecio(45.90);
        pieza1.setCategoria(cat1);

        Proveedor prov1 = new Proveedor();
        prov1.setCodigo(501);
        prov1.setDireccion("Polígono Juncaril, C/ Baza 12");
        prov1.setCiudad("Albolote");
        prov1.setProvincia("Granada");

        // esto sirve para registrar el suministro vinculando el proveedor y la pieza
        ProveedorSuministraPieza suministro1 = new ProveedorSuministraPieza();
        suministro1.setProveedor(prov1);
        suministro1.setPieza(pieza1);
        suministro1.setFechaHora("30/10/2026 10:30");
        suministro1.setCantidad(100);

        // esto sirve para imprimir el suministro
        suministro1.imprimeSuministro();

        System.out.println("=== 2. CREACIÓN CON CONSTRUCTORES POR PARÁMETROS ===");
        // esto sirve para crear todos los objetos pasandole los datos directamente en el constructor
        Categoria cat2 = new Categoria(2, "Motor y Transmisión");
        Proveedor prov2 = new Proveedor(502, "Avda. de la Innovación 4", "Sevilla", "Sevilla");
        Pieza pieza2 = new Pieza(102, "Filtro de aceite", "Gris", 12.50, cat2);

        ProveedorSuministraPieza suministro2 = new ProveedorSuministraPieza(prov2, pieza2, "30/10/2026 11:15", 250);
        suministro2.imprimeSuministro();

        System.out.println("=== 3. MODIFICACIÓN DE ATRIBUTOS MEDIANTE LOS SET ===");
        // aqui hacemos esto para probar que podemos modificar los datos con los metodos set
        suministro2.setCantidad(300);
        pieza2.setPrecio(14.00);

        System.out.println("He actualizado la cantidad a 300 y el precio de la pieza a 14.00€:");
        suministro2.imprimeSuministro();

        System.out.println("=== 4. DEMOSTRACIÓN DE CONSTRUCTOR POR COPIA ===");
        // esto sirve para verificar que la copia es independiente y no modifica el original
        ProveedorSuministraPieza copiaSuministro = new ProveedorSuministraPieza(suministro2);
        copiaSuministro.setCantidad(500);
        copiaSuministro.setFechaHora("31/10/2026 09:00");

        System.out.println("Datos del suministro copia (modificado):");
        copiaSuministro.imprimeSuministro();

        System.out.println("Comprobamos que el suministro2 original sigue con 300 unidades intacto:");
        suministro2.imprimeSuministro();
    }
}
