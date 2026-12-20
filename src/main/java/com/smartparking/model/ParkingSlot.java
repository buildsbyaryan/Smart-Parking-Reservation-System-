
package com.smartparking;

import com.smartparking.model.Vehicle;
import com.smartparking.service.SlotStatus;

public class ParkingSlot {

    private int slotId;
    private Vehicle vehicle;
    private SlotStatus status;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.vehicle = null;
        this.status = SlotStatus.AVAILABLE;
    }

    public int getSlotId() {
        return slotId;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isOccupied() {
        return status == SlotStatus.OCCUPIED;
    }

    public boolean isAvailable() {
        return status == SlotStatus.AVAILABLE;
    }

    public boolean parkVehicle(Vehicle vehicle) {

        if (!isAvailable()) {
            return false;
        }

        this.vehicle = vehicle;
        this.status = SlotStatus.OCCUPIED;

        return true;
    }

    public boolean removeVehicle() {

        if (!isOccupied()) {
            return false;
        }

        this.vehicle = null;
        this.status = SlotStatus.AVAILABLE;

        return true;
    }

    public void setStatus(SlotStatus status) {

        if (status == SlotStatus.OCCUPIED && vehicle == null) {
            System.out.println("Cannot mark empty slot as OCCUPIED!");
            return;
        }

        if (status == SlotStatus.AVAILABLE && vehicle != null) {
            System.out.println("Remove vehicle before making slot AVAILABLE!");
            return;
        }

        this.status = status;
    }

    public void displaySlot() {

        System.out.println("-------------------------");
        System.out.println("Slot ID: " + slotId);
        System.out.println("Status: " + status);

        if (vehicle != null) {
            System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
            System.out.println("Owner: " + vehicle.getOwnerName());
            System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        }
    }
}
