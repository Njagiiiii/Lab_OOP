public class Sportscar extends Vehicle implements Automobile{
    private int horsepower;

    public Sportscar(String brand, int year, String color, int horsepower) {
        super(brand, year, color);
        this.horsepower = horsepower;
    }

    @Override
    public void accelerate(int speed) {
        System.out.println("SportsCar " + brand + " ROCKETS to " + speed + " km/h! (" + horsepower + "HP)");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar " + brand + " screeches to a halt!");
    }

    @Override
    public void gas(double liters) {
        System.out.println("SportsCar " + brand + " uses premium fuel: " + liters + "L added.");
    }

    @Override
    public void openDoors() {
        System.out.println("SportsCar scissor doors open upward!");
    }

    @Override
    public void closeDoors() {
        System.out.println("SportsCar scissor doors close.");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar: HOOOONK!");
    }

    @Override
    public String getTransmissionType() {
        return "Automatic (Sport Mode)";
    }
}
