
package com.smartparking.model;

public class ParkingFloor {

    private int floorNumber;
    private ParkingSlot[] slots;

    public ParkingFloor(int floorNumber, int totalSlots) {
        this.floorNumber = floorNumber;
        this.slots = new ParkingSlot[totalSlots];

        for (int i = 0; i < totalSlots; i++) {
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

    public int getTotalSlots() {
        return slots.length;
    }

    public int getAvailableSlots() {
        int count = 0;

        for (ParkingSlot slot : slots) {
            if (slot.getStatus()
                    == com.smartparking.enums.SlotStatus.AVAILABLE) {
                count++;
            }
        }

        return count;
    }

    public void displayFloor() {
        System.out.println("\nFloor Number: " + floorNumber);

        for (ParkingSlot slot : slots) {
            slot.displaySlot();
        }
    }
}
