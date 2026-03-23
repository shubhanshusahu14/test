package interfaces;

public interface parkingSpot {
    String getSpotID();
    boolean isAvailable();
    void parkVehicle(vehicle vehicle);
    void removeVehicle();
    vehicle getParkedVehicle();


}
