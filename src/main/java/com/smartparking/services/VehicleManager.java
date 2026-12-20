
package com.smartparking.services;

import com.smartparking.model.Vehicle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class VehicleManager {

    private final List<Vehicle> vehicles = new ArrayList<>();

    // Add Vehicle
    public boolean registerVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            System.out.println("Vehicle cannot be null.");
            return false;
        }

        if (findVehicle(vehicle.getVehicleNumber()) != null) {
            System.out.println("Vehicle already registered!");
            return false;
        }

        vehicles.add(vehicle);

        System.out.println("Vehicle registered successfully!");
        return true;
    }

    // View All Vehicles
    public void viewAllVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered yet.");
            return;
        }

        System.out.println("\n========== REGISTERED VEHICLES ==========");

        for (Vehicle vehicle : vehicles) {
            vehicle.displayVehicle();
        }
    }

    // Search Vehicle
    public Vehicle findVehicle(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            return null;
        }

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber.trim())) {

                return vehicle;
            }
        }

        return null;
    }

    // Delete Vehicle
    public boolean deleteVehicle(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            System.out.println("Vehicle number cannot be empty.");
            return false;
        }

        Iterator<Vehicle> iterator = vehicles.iterator();

        while (iterator.hasNext()) {

            Vehicle vehicle = iterator.next();

            if (vehicle.getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber.trim())) {

                iterator.remove();

                System.out.println("Vehicle deleted successfully!");
                return true;
            }
        }

        System.out.println("Vehicle not found.");
        return false;
    }

    // Total Vehicles
    public int getTotalVehicles() {
        return vehicles.size();
    }

    // Get All Vehicles
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }
}
