package interfaces_impl;

import interfaces.vehicle;
import interfaces.vehicleType;

public class car implements vehicle {

    private final String vehicleNumber;

    public car (String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }
    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public vehicleType getVehicleType() {
        return vehicleType.CAR;
    }
}
