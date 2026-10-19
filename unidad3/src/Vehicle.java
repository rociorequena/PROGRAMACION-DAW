public class Vehicle {
    private boolean usedFlag;
    private String model;
    private int numTires;

    public Vehicle(boolean used, String themodel, int tires) {
        this.usedFlag = used;
        this.model = themodel;
        this.numTires = tires;
    }

    public void start() {}
    public void turnLeft() {}
    public void turnRight() {}
    public void stop() {}
    public void forward(int speed) {}

    public static void main(String[] args) {
        Vehicle motorcycle = new Vehicle(false, "Honda", 2);
        Vehicle car1 = new Vehicle(false, "Toyota", 4);
        Vehicle motorcycle1 = new Vehicle(false, "Honda", 2);

        motorcycle1.start();
        car1.start();
        motorcycle1.forward(20);
    }
}