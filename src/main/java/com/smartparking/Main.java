
package com.smartparking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingSlot[] slots = new ParkingSlot[5];

        for (int i = 0; i < slots.length; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }

        int choice;

        do {
            System.out.println("\n===== SMART PARKING SYSTEM =====");
            System.out.println("1. View Parking Slots");
            System.out.println("2. Park Vehicle");
            System.out.println("3. Remove Vehicle");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n--- PARKING SLOT STATUS ---");

                    for (ParkingSlot slot : slots) {
                        slot.displaySlot();
                    }

                    break;

                case 2:

                    System.out.print("Enter Slot ID: ");
                    int parkId = sc.nextInt();

                    if (parkId < 1 || parkId > slots.length) {
                        System.out.println("Invalid Slot ID!");
                        break;
                    }

                    ParkingSlot parkSlot = slots[parkId - 1];

                    if (parkSlot.isOccupied()) {
                        System.out.println("Slot already occupied!");
                        break;
                    }

                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNumber = sc.next();

                    parkSlot.parkVehicle(vehicleNumber);

                    System.out.println("Vehicle parked successfully!");

                    break;

                case 3:

                    System.out.print("Enter Slot ID: ");
                    int removeId = sc.nextInt();

                    if (removeId < 1 || removeId > slots.length) {
                        System.out.println("Invalid Slot ID!");
                        break;
                    }

                    ParkingSlot removeSlot = slots[removeId - 1];

                    if (!removeSlot.isOccupied()) {
                        System.out.println("Slot is already empty!");
                        break;
                    }

                    removeSlot.removeVehicle();

                    System.out.println("Vehicle removed successfully!");

                    break;

                case 4:

                    System.out.println("Thank you for using Smart Parking System!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
