
package com.smartparking;

public class ParkingSlot {

    private int slotId;
    private Vehicle vechicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.vechicle = null;
    }

    public int getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return vechicle != null;
    }

    public Vehicle getVechicle() {
        return vechicle;
    }

    public boolean parkVehicle(Vehicle vechicle) {
        if (isOccupied()) {
            return false;
        }
        this.vechicle = vechicle;
        return true;
    }

    public void removeVehicle() {
        this.vechicle = null;
    }

    public void displaySlot() {

        if (isOccupied()) {
            System.out.println(
                    "Slot " + slotId +
                            "| Occupied |" +
                            vechicle.getVehicleNumber() +
                            " | " + vechicle.getVehicleType()
            );
        } else {
            System.out.println(
                    "Slot " + slotId +
                            " | Available"
            );
        }
    }
}
