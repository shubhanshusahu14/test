package interfaces;

import java.util.List;

public interface ParkingFloor {

    String getFloorID();
    boolean hasAvailableSpot(vehicle vehicle);
    parkingSpot parkVehicle(vehicle vehicle);
    void removeVehicle(parkingSpot parkingSpot);
    List<parkingSpot> getParkingSpot();
}
