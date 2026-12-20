
package com.smartparking;

import com.smartparking.model.Vehicle;

import java.util.ArrayList;

public class VehicleManager {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public boolean registerVehicle(Vehicle vehicle) {

        if (findVehicle(vehicle.getVehicleNumber()) != null) {
            return false;
        }

        vehicles.add(vehicle);
        return true;
    }

    public Vehicle findVehicle(String vehicleNumber) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber)) {

                return vehicle;
            }
        }

        return null;
    }

    public void viewAllVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        for (Vehicle vehicle : vehicles) {
            System.out.println("--------------------");
            vehicle.displayVehicle();
        }
    }

    public ArrayList<Vehicle> getAllVehicles() {
        return vehicles;
    }
}
