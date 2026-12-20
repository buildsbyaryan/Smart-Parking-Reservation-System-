
package com.smartparking;

import com.smartparking.enums.*;
import com.smartparking.model.*;
import com.smartparking.services.*;
import com.smartparking.services.ParkingAllocationService;

import java.util.Scanner;


public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static ParkingLot parkingLot =
            new ParkingLot("City Mall Parking", 2, 5);

    private static VehicleManager vehicleManager =
            new VehicleManager();

    private static UserManager userManager =
            new UserManager();



    public static void main(String[] args) {

        ParkingAllocationService allocationService =
                new ParkingAllocationService(
                        parkingLot,
                        vehicleManager
                );

        int choice;

        do {
            displayMenu();

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                // ========== USER MANAGEMENT ==========

                case 1:
                    registerUser();
                    break;

                case 2:
                    userManager.viewAllUsers();
                    break;

                case 3:
                    searchUserById();
                    break;

                case 4:
                    searchUserByEmail();
                    break;

                case 5:
                    updateUserProfile();
                    break;

                case 6:
                    deleteUser();
                    break;

                case 7:
                    System.out.println("Total Registered Users: "
                            + userManager.getTotalUsers());
                    break;


                // ========== PARKING MANAGEMENT ==========

                case 8:
                    parkingLot.displayParkingLot();
                    break;

                case 9:
                    parkingLot.displaySummary();
                    break;

                case 10:
                    displayAvailableSlots();
                    break;

                case 11:
                    displayFloors();
                    break;

                case 12:
                    displayFloorDetails();
                    break;

                case 13:
                    changeSlotStatus();
                    break;


                // ========== VEHICLE MANAGEMENT ==========

                case 14:
                    registerVehicle();
                    break;

                case 15:
                    vehicleManager.viewAllVehicles();
                    break;

                case 16:
                    searchVehicle();
                    break;

                case 17:
                    deleteVehicle();
                    break;

                case 18:
                    parkVehicleAutomatically(allocationService);
                    break;

                case 19:
                    parkVehicle();
                    break;

                case 20:
                    removeVehicle();
                    break;


                case 0:
                    System.out.println("Exiting Smart Parking System...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n==================================");
        System.out.println(" SMART PARKING & RESERVATION SYSTEM");
        System.out.println("==================================");

        System.out.println("\n========== USER MANAGEMENT ==========");
        System.out.println("1. Register User");
        System.out.println("2. View All Users");
        System.out.println("3. Search User By ID");
        System.out.println("4. Search User By Email");
        System.out.println("5. Update User Profile");
        System.out.println("6. Delete User");
        System.out.println("7. Total Registered Users");

        System.out.println("\n========== PARKING MANAGEMENT ==========");
        System.out.println("8. View Parking Lot");
        System.out.println("9. Parking Summary");
        System.out.println("10. View Available Slots");
        System.out.println("11. View Floors");
        System.out.println("12. View Floor Details");
        System.out.println("13. Change Slot Status");

        System.out.println("\n========== VEHICLE MANAGEMENT ==========");
        System.out.println("14. Register Vehicle");
        System.out.println("15. View All Vehicles");
        System.out.println("16. Search Vehicle");
        System.out.println("17. Delete Vehicle");
        System.out.println("18. Park Vehicle Automatically");
        System.out.println("19. Park Vehicle");
        System.out.println("20. Remove Vehicle");

        System.out.println("0. Exit");
        System.out.println("==================================");
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void registerVehicle() {

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = scanner.nextLine().trim();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine().trim();

        System.out.println("Select Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. EV");

        int typeChoice = readInt();

        Vehicle vehicle;

        switch (typeChoice) {

            case 1:
                vehicle = new Car(vehicleNumber, ownerName);
                break;

            case 2:
                vehicle = new Bike(vehicleNumber, ownerName);
                break;

            case 3:
                vehicle = new EV(vehicleNumber, ownerName);
                break;

            default:
                System.out.println("Invalid vehicle type.");
                return;
        }

        vehicleManager.registerVehicle(vehicle);
    }

    private static void searchVehicle() {

        System.out.print("Enter Vehicle Number: ");
        String number = scanner.nextLine().trim();

        Vehicle vehicle = vehicleManager.findVehicle(number);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
        } else {
            vehicle.displayVehicle();
        }
    }

    private static void deleteVehicle() {

        System.out.print("Enter vehicle number to delete: ");
        String vehicleNumber = scanner.nextLine();

        vehicleManager.deleteVehicle(vehicleNumber);
    }

    private static void parkVehicle() {

        System.out.print("Enter Vehicle Number: ");
        String number = scanner.nextLine().trim();

        Vehicle vehicle = vehicleManager.findVehicle(number);

        if (vehicle == null) {
            System.out.println("Please register vehicle first.");
            return;
        }

        System.out.print("Enter Floor Number: ");
        int floorNumber = readInt();

        System.out.print("Enter Slot ID: ");
        int slotId = readInt();

        ParkingFloor floor = parkingLot.getFloor(floorNumber);

        if (floor == null) {
            System.out.println("Invalid floor number.");
            return;
        }

        ParkingSlot slot = floor.getSlot(slotId);

        if (slot == null) {
            System.out.println("Invalid slot number.");
            return;
        }

        slot.parkVehicle(vehicle);
    }

    private static void removeVehicle() {

        System.out.print("Enter Floor Number: ");
        int floorNumber = readInt();

        System.out.print("Enter Slot ID: ");
        int slotId = readInt();

        ParkingFloor floor = parkingLot.getFloor(floorNumber);

        if (floor == null) {
            System.out.println("Invalid floor number.");
            return;
        }

        ParkingSlot slot = floor.getSlot(slotId);

        if (slot == null) {
            System.out.println("Invalid slot number.");
            return;
        }

        slot.removeVehicle();
    }

    private static void displayAvailableSlots() {

        System.out.println("\nAvailable Slots:");

        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.getStatus() == SlotStatus.AVAILABLE) {

                    System.out.println("Floor "
                            + floor.getFloorNumber()
                            + " | Slot "
                            + slot.getSlotId());
                }
            }
        }

        System.out.println("Total Available Slots: "
                + parkingLot.getAvailableSlots());
    }

    private static void changeSlotStatus() {

        System.out.print("Enter Floor Number: ");
        int floorNumber = readInt();

        System.out.print("Enter Slot ID: ");
        int slotId = readInt();

        ParkingFloor floor = parkingLot.getFloor(floorNumber);

        if (floor == null) {
            System.out.println("Invalid floor number.");
            return;
        }

        ParkingSlot slot = floor.getSlot(slotId);

        if (slot == null) {
            System.out.println("Invalid slot number.");
            return;
        }

        System.out.println("Select Status:");
        System.out.println("1. AVAILABLE");
        System.out.println("2. RESERVED");
        System.out.println("3. OUT_OF_SERVICE");

        int statusChoice = readInt();

        switch (statusChoice) {

            case 1:
                slot.setStatus(SlotStatus.AVAILABLE);
                break;

            case 2:
                slot.setStatus(SlotStatus.RESERVED);
                break;

            case 3:
                slot.setStatus(SlotStatus.OUT_OF_SERVICE);
                break;

            default:
                System.out.println("Invalid status.");
                return;
        }

        System.out.println("Slot status updated.");
    }

    private static void displayFloors() {

        for (ParkingFloor floor : parkingLot.getFloors()) {

            System.out.println("\nFloor Number: "
                    + floor.getFloorNumber());

            System.out.println("Total Slots: "
                    + floor.getTotalSlots());

            System.out.println("Available Slots: "
                    + floor.getAvailableSlots());
        }
    }

    private static void displayFloorDetails() {

        System.out.print("Enter Floor Number: ");
        int floorNumber = readInt();

        ParkingFloor floor = parkingLot.getFloor(floorNumber);

        if (floor == null) {
            System.out.println("Invalid floor number.");
            return;
        }

        floor.displayFloor();
    }


    private static void registerUser() {

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();

        User user = userManager.registerUser(name, email, phone);

        if (user != null) {
            System.out.println("Your User ID is: " + user.getUserId());
        }
    }

    private static void searchUserById() {

        System.out.print("Enter User ID: ");
        int userId = readInt();

        User user = userManager.findUserById(userId);

        if (user == null) {
            System.out.println("User not found.");
        } else {
            user.displayUser();
        }
    }

    private static void searchUserByEmail() {

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();

        User user = userManager.findUserByEmail(email);

        if (user == null) {
            System.out.println("User not found.");
        } else {
            user.displayUser();
        }
    }

    private static void updateUserProfile() {

        System.out.print("Enter User ID: ");
        int userId = readInt();

        User user = userManager.findUserById(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Current User Details:");
        user.displayUser();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter New Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter New Phone: ");
        String phone = scanner.nextLine().trim();

        userManager.updateUser(userId, name, email, phone);
    }

    private static void deleteUser() {

        System.out.print("Enter User ID to Delete: ");
        int userId = readInt();

        userManager.deleteUser(userId);
    }

    private static void parkVehicleAutomatically(
            ParkingAllocationService allocationService) {

        System.out.print("Enter Vehicle Number: ");

        String vehicleNumber = scanner.nextLine().trim();

        allocationService.allocateSlot(vehicleNumber);
    }
}
