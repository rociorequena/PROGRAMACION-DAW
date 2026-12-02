package ExUD3.ejercicio1;

public class Prueba {
    public static void main(String[] args) {
        // aqui se encarga de crear los objetos vacios usando el constructor por defecto
        Cliente cliente1 = new Cliente();
        Poliza poliza1 = new Poliza();
        Vehiculo vehiculo1 = new Vehiculo();
        Siniestro siniestro1 = new Siniestro();

        // aqui rellenamos todos los datos del cliente usando sus metodos set
        cliente1.setCodCliente("CLI01");
        cliente1.setDni("45892314R");
        cliente1.setNombre("Rocio");
        cliente1.setApellidos("Lopez Garcia");
        cliente1.setEdad(21);
        cliente1.setDireccion("Calle Alhamar 12, Granada");

        // aqui rellenamos los datos de la poliza con los set
        poliza1.setCodPoliza("POL105");
        poliza1.setPrecio(385.50);
        poliza1.setCaracteristicas("Todo riesgo sin franquicia");

        // aqui rellenamos el vehiculo y le metemos el cliente y la poliza con sus set
        vehiculo1.setCodVehiculo("VEH01");
        vehiculo1.setMatricula("4829LMP");
        vehiculo1.setModelo("Seat Ibiza");
        vehiculo1.setCliente(cliente1);
        vehiculo1.setPoliza(poliza1);

        // aqui rellenamos el siniestro con sus datos, la fecha y el vehiculo implicado
        siniestro1.setCodSiniestro("SIN09");
        siniestro1.setColisionMultiple(false);
        siniestro1.setAdelantamientoIndebido(false);
        siniestro1.setExcesoVelocidad(true);
        siniestro1.setFecha("28/11/2026");
        siniestro1.setVehiculo(vehiculo1);

        // aqui mostramos por pantalla el contenido de cada objeto y los objetos relacionados
        cliente1.imprimeCliente();
        System.out.println();

        vehiculo1.imprimeVehiculo();
        System.out.println();

        siniestro1.imprimeSiniestro();
    }
}
