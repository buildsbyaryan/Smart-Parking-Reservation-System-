
package com.smartparking.model;

import com.smartparking.enums.SlotStatus;

public class ParkingSlot {

    private int slotId;
    private SlotStatus status;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.status = SlotStatus.AVAILABLE;
        this.parkedVehicle = null;
    }

    public int getSlotId() {
        return slotId;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean parkVehicle(Vehicle vehicle) {
        if (status != SlotStatus.AVAILABLE) {
            System.out.println("Slot is not available.");
            return false;
        }

        if (vehicle == null) {
            System.out.println("Vehicle cannot be null.");
            return false;
        }

        parkedVehicle = vehicle;
        status = SlotStatus.OCCUPIED;

        System.out.println("Vehicle parked successfully.");
        return true;
    }

    public Vehicle removeVehicle() {
        if (status != SlotStatus.OCCUPIED || parkedVehicle == null) {
            System.out.println("No vehicle is parked in this slot.");
            return null;
        }

        Vehicle removedVehicle = parkedVehicle;
        parkedVehicle = null;
        status = SlotStatus.AVAILABLE;

        System.out.println("Vehicle removed successfully.");
        return removedVehicle;
    }

    public void setStatus(SlotStatus status) {
        if (status == SlotStatus.AVAILABLE
                && parkedVehicle != null) {
            System.out.println("Remove vehicle before making slot available.");
            return;
        }

        this.status = status;
    }

    public void displaySlot() {
        System.out.println("-------------------------");
        System.out.println("Slot ID: " + slotId);
        System.out.println("Status: " + status);

        if (parkedVehicle != null) {
            System.out.println("Vehicle: "
                    + parkedVehicle.getVehicleNumber());
        } else {
            System.out.println("Vehicle: None");
        }

        System.out.println("-------------------------");
    }

    public boolean reserveSlot() {

        if (status != SlotStatus.AVAILABLE) {
            return false;
        }

        status = SlotStatus.RESERVED;

        System.out.println("Slot reserved successfully!");

        return true;
    }
}
