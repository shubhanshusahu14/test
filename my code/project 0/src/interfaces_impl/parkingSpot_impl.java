package interfaces_impl;

import interfaces.parkingSpot;
import interfaces.vehicle;

public class parkingSpot_impl implements parkingSpot {

    private static String spotID;
    private vehicle parkedVehicle;

    public parkingSpot_impl(){
        this.spotID = spotID;
    }

    @Override
    public String getSpotID() {
        return spotID;
    }

    @Override
    public boolean isAvailable() {
        return parkedVehicle==null;
    }

    @Override
    public void parkVehicle(vehicle vehicle) {
        if(!isAvailable()){
            throw new IllegalStateException("parking spot already occupied");
        }
        else {
            this.parkedVehicle = vehicle;
        }

    }

    @Override
    public void removeVehicle() {
        this.parkedVehicle = null;
    }

    @Override
    public vehicle getParkedVehicle() {
        return parkedVehicle;
    }
}
