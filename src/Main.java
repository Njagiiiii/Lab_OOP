public class Main {

        public static void main(String[] args) {

            System.out.println("===== VEHICLE SYSTEM =====\n");


            Sedan mySedан = new Sedan("Toyota", 2022, "Silver", "Automatic");

            System.out.println("--- Sedan Info ---");
            System.out.println(mySedан.getInfo());


            System.out.println("\n-- Accelerating --");
            mySedан.accelerate(80);


            System.out.println("\n-- Accelerating  ");
            mySedан.accelerate(100, "Sport");
            mySedан.accelerate();


            System.out.println("\n-- Other Sedan actions --");
            mySedан.openDoors();
            mySedан.honk();
            mySedан.stop();
            mySedан.gas(40.5);
            System.out.println("Transmission: " + mySedан.getTransmissionType());
            System.out.println("Max Passengers : " + Automobile.MAX_PASSENGERS);



            Vehicle v1 = new Motorcycle("Harley", 2020, "Black", false);
            Vehicle v2 = new Bus("Scania", 2018, "White", 50);
            Vehicle v3 = new Sportscar("Ferrari", 2023, "Red", 700);

            v1.accelerate(120);
            v2.accelerate(60);
            v3.accelerate(250);

            System.out.println("\n===== DONE =====");
        }
}
