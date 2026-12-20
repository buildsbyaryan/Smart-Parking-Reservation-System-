
package com.smartparking;

public class ParkingSlot {

    private int slotId;
    private boolean occupied;
    private String vehicleNumber;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.occupied = false;
        this.vehicleNumber = null;
    }

    public int getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void parkVehicle(String vehicleNumber) {
        this.occupied = true;
        this.vehicleNumber = vehicleNumber;
    }

    public void removeVehicle() {
        this.occupied = false;
        this.vehicleNumber = null;
    }

    public void displaySlot() {

        System.out.println(
                "Slot " + slotId +
                        " | Status: " +
                        (occupied ? "Occupied" : "Available") +
                        " | Vehicle: " +
                        (vehicleNumber == null ? "-" : vehicleNumber)
        );
    }
}
