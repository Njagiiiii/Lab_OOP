public abstract class Vehicle {
    protected String brand;
    protected int year;
    protected String color;

    public Vehicle(String brand, int year, String color) {
        this.brand = brand;
        this.year = year;
        this.color = color;
    }
    public abstract void accelerate(int speed);
    public abstract void stop();
    public abstract void gas(double liters);

    public String getInfo() {
        return brand + " (" + year + ") - " + color;
    }
}
