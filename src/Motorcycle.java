public class Motorcycle extends Vehicle{
    private boolean hasSidecar;

    public Motorcycle (String brand, int year, String color, boolean hasSidecar) {
        super(brand, year, color);
        this.hasSidecar = hasSidecar;
    }


    @Override
    public void accelerate(int speed) {
        System.out.println("Motorcycle " + brand + " is accelerating to " + speed + " km/h - Vroom!");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle " + brand + " is braking and stopping.");
    }

    @Override
    public void gas(double liters) {
        System.out.println("Adding " + liters + "L of gas to Motorcycle " + brand);
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

}
