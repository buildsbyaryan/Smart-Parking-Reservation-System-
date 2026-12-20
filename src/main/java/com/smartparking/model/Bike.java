
package com.smartparking.model;

import com.smartparking.enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName, VehicleType.BIKE);
    }
}
