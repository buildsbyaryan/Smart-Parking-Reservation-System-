
package com.smartparking.services;

import com.smartparking.enums.SlotStatus;
import com.smartparking.model.ParkingFloor;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;

public class ParkingAllocationService {

    private ParkingLot parkingLot;
    private VehicleManager vehicleManager;

    // DAY 7 NEW: Constructor
    public ParkingAllocationService(
            ParkingLot parkingLot,
            VehicleManager vehicleManager) {

        this.parkingLot = parkingLot;
        this.vehicleManager = vehicleManager;
    }

    // DAY 7 NEW: Automatic Slot Allocation
    public boolean allocateSlot(String vehicleNumber) {

        // Step 1: Search vehicle in VehicleManager
        Vehicle vehicle = vehicleManager.findVehicle(vehicleNumber);

        if (vehicle == null) {
            System.out.println("Vehicle is not registered!");
            return false;
        }

        // Step 2: Check if vehicle is already parked
        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                Vehicle parkedVehicle = slot.getParkedVehicle();

                if (parkedVehicle != null
                        && parkedVehicle.getVehicleNumber()
                        .equalsIgnoreCase(vehicle.getVehicleNumber())) {

                    System.out.println("Vehicle is already parked!");
                    return false;
                }
            }
        }

        // Step 3: Search available slot floor by floor
        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.getStatus() == SlotStatus.AVAILABLE) {

                    // Step 4: Park vehicle in the available slot
                    boolean parked = slot.parkVehicle(vehicle);

                    if (parked) {

                        System.out.println("\n===== PARKING ALLOCATION =====");

                        System.out.println("Vehicle Number: "
                                + vehicle.getVehicleNumber());

                        System.out.println("Floor Number: "
                                + floor.getFloorNumber());

                        System.out.println("Slot ID: "
                                + slot.getSlotId());

                        System.out.println("Allocation Successful!");

                        return true;
                    }
                }
            }
        }

        // Step 5: No slot available
        System.out.println("No available parking slot!");
        return false;
    }
}
