
package com.smartparking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingSlot[] slots = new ParkingSlot[5];

        for (int i = 0; i < slots.length; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }

        VehicleManager vehicleManager = new VehicleManager();

        int choice;

        do {

            System.out.println("\n===== SMART PARKING SYSTEM =====");
            System.out.println("1. View All Parking Slots");
            System.out.println("2. Register Vehicle");
            System.out.println("3. View All Vehicles");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Park Vehicle");
            System.out.println("6. Remove Vehicle");
            System.out.println("7. Parking Summary");
            System.out.println("8. View Available Slots");
            System.out.println("9. Change Slot Status");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    for (ParkingSlot slot : slots) {
                        slot.displaySlot();
                    }

                    break;

                case 2:

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine().trim().toUpperCase();

                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine().trim();

                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.println("3. EV");

                    System.out.print("Select Vehicle Type: ");
                    int typeChoice = sc.nextInt();
                    sc.nextLine();

                    VehicleType type = null;

                    switch (typeChoice) {

                        case 1:
                            type = VehicleType.CAR;
                            break;

                        case 2:
                            type = VehicleType.BIKE;
                            break;

                        case 3:
                            type = VehicleType.EV;
                            break;

                        default:
                            System.out.println("Invalid vehicle type!");
                    }

                    if (type == null) {
                        break;
                    }

                    Vehicle vehicle = new Vehicle(
                            number,
                            owner,
                            type
                    );

                    if (vehicleManager.registerVehicle(vehicle)) {
                        System.out.println("Vehicle registered successfully!");
                    } else {
                        System.out.println("Vehicle already registered!");
                    }

                    break;

                case 3:

                    vehicleManager.viewAllVehicles();

                    break;

                case 4:

                    System.out.print("Enter Vehicle Number: ");
                    String searchNumber = sc.nextLine().trim();

                    Vehicle foundVehicle =
                            vehicleManager.findVehicle(searchNumber);

                    if (foundVehicle != null) {
                        foundVehicle.displayVehicle();
                    } else {
                        System.out.println("Vehicle not found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Slot ID: ");
                    int parkId = sc.nextInt();
                    sc.nextLine();

                    if (parkId < 1 || parkId > slots.length) {
                        System.out.println("Invalid Slot ID!");
                        break;
                    }

                    System.out.print("Enter Vehicle Number: ");
                    String parkNumber = sc.nextLine().trim();

                    Vehicle parkVehicle =
                            vehicleManager.findVehicle(parkNumber);

                    if (parkVehicle == null) {
                        System.out.println("Vehicle not registered!");
                        break;
                    }

                    if (slots[parkId - 1].parkVehicle(parkVehicle)) {
                        System.out.println("Vehicle parked successfully!");
                    } else {
                        System.out.println("Slot is not available!");
                    }

                    break;

                case 6:

                    System.out.print("Enter Slot ID: ");
                    int removeId = sc.nextInt();
                    sc.nextLine();

                    if (removeId < 1 || removeId > slots.length) {
                        System.out.println("Invalid Slot ID!");
                        break;
                    }

                    if (slots[removeId - 1].removeVehicle()) {
                        System.out.println("Vehicle removed successfully!");
                    } else {
                        System.out.println("Slot is not occupied!");
                    }

                    break;

                case 7:

                    int available = 0;
                    int occupied = 0;
                    int reserved = 0;
                    int maintenance = 0;

                    for (ParkingSlot slot : slots) {

                        switch (slot.getStatus()) {

                            case AVAILABLE:
                                available++;
                                break;

                            case OCCUPIED:
                                occupied++;
                                break;

                            case RESERVED:
                                reserved++;
                                break;

                            case MAINTENANCE:
                                maintenance++;
                                break;
                        }
                    }

                    System.out.println("\n===== PARKING SUMMARY =====");
                    System.out.println("Total Slots: " + slots.length);
                    System.out.println("Available: " + available);
                    System.out.println("Occupied: " + occupied);
                    System.out.println("Reserved: " + reserved);
                    System.out.println("Maintenance: " + maintenance);

                    break;

                case 8:

                    System.out.println("\n===== AVAILABLE SLOTS =====");

                    boolean found = false;

                    for (ParkingSlot slot : slots) {

                        if (slot.isAvailable()) {
                            slot.displaySlot();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No available slots!");
                    }

                    break;

                case 9:

                    System.out.print("Enter Slot ID: ");
                    int statusId = sc.nextInt();
                    sc.nextLine();

                    if (statusId < 1 || statusId > slots.length) {
                        System.out.println("Invalid Slot ID!");
                        break;
                    }

                    ParkingSlot selectedSlot = slots[statusId - 1];

                    System.out.println("Current Status: " + selectedSlot.getStatus());

                    System.out.println("1. Reserve Slot");
                    System.out.println("2. Mark for Maintenance");
                    System.out.println("3. Make Available");

                    System.out.print("Choose Status: ");
                    int statusChoice = sc.nextInt();
                    sc.nextLine();

                    switch (statusChoice) {

                        case 1:

                            if (selectedSlot.isAvailable()) {
                                selectedSlot.setStatus(SlotStatus.RESERVED);
                                System.out.println("Slot Reserved!");
                            } else {
                                System.out.println("Slot cannot be reserved!");
                            }

                            break;

                        case 2:

                            if (!selectedSlot.isOccupied()) {
                                selectedSlot.setStatus(SlotStatus.MAINTENANCE);
                                System.out.println("Slot marked for Maintenance!");
                            } else {
                                System.out.println("Remove vehicle before Maintenance!");
                            }

                            break;

                        case 3:

                            if (selectedSlot.getStatus() == SlotStatus.RESERVED
                                    || selectedSlot.getStatus() == SlotStatus.MAINTENANCE) {

                                selectedSlot.setStatus(SlotStatus.AVAILABLE);
                                System.out.println("Slot is now Available!");

                            } else {
                                System.out.println("Slot cannot be changed to Available!");
                            }

                            break;

                        default:
                            System.out.println("Invalid Status Choice!");
                    }

                    break;

                case 10:

                    System.out.println("Thank you for using Smart Parking System!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}
