package interfaces_impl;

import interfaces.vehicle;
import interfaces.vehicleType;

public class truck implements vehicle {
    private final String vehicleNumber;

    public truck (String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber(){
        return vehicleNumber;
    }

    public vehicleType getVehicleType(){
        return vehicleType.TRUCK;
    }
}
