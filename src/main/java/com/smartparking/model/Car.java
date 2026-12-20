
package com.smartparking.model;

import com.smartparking.enums.VehicleType;

public class Car extends Vehicle {

    public Car(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName, VehicleType.CAR);
    }
}
