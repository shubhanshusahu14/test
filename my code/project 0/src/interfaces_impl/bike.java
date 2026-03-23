package interfaces_impl;

import interfaces.vehicle;
import interfaces.vehicleType;

public class bike implements vehicle {

    private final String vehicleNumber;

    public bike (String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }
    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public vehicleType getVehicleType() {
        return vehicleType.BIKE;
    }
}
