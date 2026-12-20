
package com.smartparking.services;

import com.smartparking.model.Vehicle;

public class VehicleManager {

    private Vehicle[] vehicles;
    private int vehicleCount;

    public VehicleManager() {
        vehicles = new Vehicle[100];
        vehicleCount = 0;
    }

    public boolean registerVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            System.out.println("Vehicle cannot be null.");
            return false;
        }

        if (vehicleCount == vehicles.length) {
            System.out.println("Vehicle storage is full.");
            return false;
        }

        if (findVehicleByNumber(vehicle.getVehicleNumber()) != null) {
            System.out.println("Vehicle already registered.");
            return false;
        }

        vehicles[vehicleCount] = vehicle;
        vehicleCount++;

        System.out.println("Vehicle registered successfully.");
        return true;
    }

    public Vehicle findVehicleByNumber(String vehicleNumber) {
        if (vehicleNumber == null) {
            return null;
        }

        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber.trim())) {
                return vehicles[i];
            }
        }

        return null;
    }

    public void viewAllVehicles() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles registered.");
            return;
        }

        for (int i = 0; i < vehicleCount; i++) {
            vehicles[i].displayVehicle();
        }
    }

    public int getTotalVehicles() {
        return vehicleCount;
    }
}
