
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
            System.out.println("1. View Parking Slots");
            System.out.println("2. Register Vehicle");
            System.out.println("3. View All Vehicles");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Park Vehicle");
            System.out.println("6. Remove Vehicle");
            System.out.println("7. Exit");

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
                            break;
                    }

                    if (typeChoice < 1 || typeChoice > 3) {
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
                        System.out.println("Slot already occupied!");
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

                    if (!slots[removeId - 1].isOccupied()) {
                        System.out.println("Slot is already empty!");
                        break;
                    }

                    slots[removeId - 1].removeVehicle();

                    System.out.println("Vehicle removed successfully!");

                    break;

                case 7:

                    System.out.println("Thank you for using Smart Parking System!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
