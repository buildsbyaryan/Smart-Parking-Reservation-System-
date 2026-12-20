
package com.smartparking.model;

import com.smartparking.enums.VehicleType;

public class EV extends Vehicle {

    public EV(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName, VehicleType.EV);
    }
}
