public interface Automobile {
    int MAX_PASSENGERS = 5;
    int MAX_DOORS = 4;

    void openDoors();
    void closeDoors();
    void honk();
    String getTransmissionType();
}
