public class Bus extends Vehicle {

    private int capacity;

    public Bus(String brand, int year, String color, int capacity) {
        super(brand, year, color);
        this.capacity = capacity;
    }


    @Override
    public void accelerate(int speed) {
        System.out.println("Bus " + brand + " is slowly accelerating to " + speed + " km/h...");
    }

    @Override
    public void stop() {
        System.out.println("Bus " + brand + " is stopping at the bus stop.");
    }

    @Override
    public void gas(double liters) {
        System.out.println("Filling bus " + brand + " with " + liters + "L of diesel.");
    }

    public int getCapacity() {
        return capacity;
    }
}
