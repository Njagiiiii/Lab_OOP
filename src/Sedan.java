public class Sedan extends Vehicle implements Automobile {

    private String transmissionType;

    public Sedan(String brand, int year, String color, String transmissionType) {
        super(brand, year, color);
        this.transmissionType = transmissionType;
    }


    @Override
    public void accelerate(int speed) {

        System.out.println("Sedan " + brand + " accelerates smoothly to " + speed + " km/h.");
    }


    public void accelerate(int speed, String mode) {
        System.out.println("Sedan " + brand + " accelerates to " + speed + " km/h in " + mode + " mode.");
    }

    public void accelerate() {
        System.out.println("Sedan " + brand + " accelerates at default pace.");
    }

    @Override
    public void stop() {
        System.out.println("Sedan " + brand + " applies brakes and stops safely.");
    }

    @Override
    public void gas(double liters) {
        System.out.println("Sedan " + brand + " refueled with " + liters + "L.");
    }


    @Override
    public void openDoors() {
        System.out.println("Sedan doors are opening.");
    }

    @Override
    public void closeDoors() {
        System.out.println("Sedan doors are closing.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan: Beep beep!");
    }

    @Override
    public String getTransmissionType() {
        return transmissionType;
    }
}
