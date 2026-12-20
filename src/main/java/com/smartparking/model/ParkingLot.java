
package com.smartparking.model;

public class ParkingLot {

    private String parkingLotName;
    private ParkingFloor[] floors;

    public ParkingLot(String parkingLotName,
                      int totalFloors,
                      int slotsPerFloor) {

        this.parkingLotName = parkingLotName;
        this.floors = new ParkingFloor[totalFloors];

        for (int i = 0; i < totalFloors; i++) {
            floors[i] = new ParkingFloor(i + 1, slotsPerFloor);
        }
    }

    public String getParkingLotName() {
        return parkingLotName;
    }

    public ParkingFloor[] getFloors() {
        return floors;
    }

    public ParkingFloor getFloor(int floorNumber) {
        if (floorNumber < 1 || floorNumber > floors.length) {
            return null;
        }

        return floors[floorNumber - 1];
    }

    public int getTotalSlots() {
        int total = 0;

        for (ParkingFloor floor : floors) {
            total += floor.getTotalSlots();
        }

        return total;
    }

    public int getAvailableSlots() {
        int total = 0;

        for (ParkingFloor floor : floors) {
            total += floor.getAvailableSlots();
        }

        return total;
    }

    public void displayParkingLot() {
        System.out.println("\nParking Lot: " + parkingLotName);

        for (ParkingFloor floor : floors) {
            floor.displayFloor();
        }
    }

    public void displaySummary() {
        System.out.println("\n===== PARKING SUMMARY =====");
        System.out.println("Parking Lot: " + parkingLotName);
        System.out.println("Total Floors: " + floors.length);
        System.out.println("Total Slots: " + getTotalSlots());
        System.out.println("Available Slots: " + getAvailableSlots());
        System.out.println("Occupied Slots: "
                + (getTotalSlots() - getAvailableSlots()));
    }
}
