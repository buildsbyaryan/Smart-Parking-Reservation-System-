
package com.smartparking.services;

import com.smartparking.enums.SlotStatus;
import com.smartparking.model.ParkingFloor;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;

public class ParkingAllocationService {

    private ParkingLot parkingLot;
    private VehicleManager vehicleManager;

    // NEW: BookingManager reference
    private BookingManager bookingManager;

    public ParkingAllocationService(
            ParkingLot parkingLot,
            VehicleManager vehicleManager) {

        this.parkingLot = parkingLot;
        this.vehicleManager = vehicleManager;
    }

    // NEW: Connect BookingManager
    public void setBookingManager(BookingManager bookingManager) {
        this.bookingManager = bookingManager;
    }

    // Automatic Slot Allocation
    public boolean allocateSlot(String vehicleNumber) {

        // Step 1: Find registered vehicle
        Vehicle vehicle = vehicleManager.findVehicle(vehicleNumber);

        if (vehicle == null) {
            System.out.println("Vehicle is not registered!");
            return false;
        }

        // Step 2: Check active booking
        if (bookingManager != null
                && bookingManager.hasActiveBooking(vehicleNumber)) {

            System.out.println(
                    "Vehicle already has an active booking!");

            System.out.println(
                    "Cannot park this vehicle through automatic allocation.");

            return false;
        }

        // Step 3: Check if vehicle is already parked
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

        // Step 4: Find available slot
        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.getStatus() == SlotStatus.AVAILABLE) {

                    boolean parked = slot.parkVehicle(vehicle);

                    if (parked) {

                        System.out.println(
                                "\n===== PARKING ALLOCATION =====");

                        System.out.println(
                                "Vehicle Number: "
                                        + vehicle.getVehicleNumber());

                        System.out.println(
                                "Floor Number: "
                                        + floor.getFloorNumber());

                        System.out.println(
                                "Slot ID: "
                                        + slot.getSlotId());

                        System.out.println(
                                "Allocation Successful!");

                        return true;
                    }
                }
            }
        }

        System.out.println("No available parking slot!");
        return false;
    }
}
