package com.smartparking;

public class ParkingFloor {

    private int floorNumber;
    private ParkingSlot[] slots;

    public ParkingFloor(int floorNumber, int totalSlots) {

        this.floorNumber = floorNumber;
        this.slots = new ParkingSlot[totalSlots];

        for (int i = 0; i < slots.length; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public ParkingSlot[] getSlots() {
        return slots;
    }

    public ParkingSlot getSlot(int slotId) {

        if (slotId < 1 || slotId > slots.length) {
            return null;
        }

        return slots[slotId - 1];
    }

    public void displayFloor() {

        System.out.println("\n===== FLOOR " + floorNumber + " =====");

        for (ParkingSlot slot : slots) {
            slot.displaySlot();
        }
    }

    public int getAvailableSlots() {

        int count = 0;

        for (ParkingSlot slot : slots) {

            if (slot.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public int getTotalSlots() {
        return slots.length;
    }
}