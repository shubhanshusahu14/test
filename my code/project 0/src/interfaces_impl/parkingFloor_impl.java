package interfaces_impl;

import interfaces.ParkingFloor;
import interfaces.parkingSpot;
import interfaces.vehicle;

import java.util.Collections;
import java.util.List;

public class parkingFloor_impl implements ParkingFloor {

    private final String floorID;
    private final List<parkingSpot> parkingSpots;

    public parkingFloor_impl(String floorID, parkingSpot parkingSpots) {
        this.floorID = floorID;
        this.parkingSpots = Collections.singletonList(parkingSpots);
    }

    @Override
    public String getFloorID() {
        return floorID;
    }

    @Override
    public boolean hasAvailableSpot(vehicle vehicle) {
        for(parkingSpot spot: parkingSpots){
            if(spot.isAvailable()){
                return true;
            }
        }
        return false;
    }

    @Override
    public parkingSpot parkVehicle(vehicle vehicle) {
        for (parkingSpot spot : parkingSpots) {
            if (spot.isAvailable()) {
                spot.parkVehicle(vehicle);
                return spot;
            }
        }
        throw new IllegalStateException("No available spot on this floor");

    }

    @Override
    public void removeVehicle(parkingSpot parkingSpot) {
        parkingSpot.removeVehicle();
    }

    @Override
    public List<parkingSpot> getParkingSpot() {
        return List.of();
    }
}
