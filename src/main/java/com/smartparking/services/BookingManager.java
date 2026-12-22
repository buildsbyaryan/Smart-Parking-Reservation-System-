package com.smartparking.services;

import com.smartparking.enums.BookingStatus;
import com.smartparking.enums.SlotStatus;

import com.smartparking.model.Booking;
import com.smartparking.model.ParkingFloor;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    private ParkingLot parkingLot;
    private VehicleManager vehicleManager;

    private List<Booking> bookings;

    private int nextBookingId = 1001;

    // Constructor
    public BookingManager(
            ParkingLot parkingLot,
            VehicleManager vehicleManager) {

        this.parkingLot = parkingLot;
        this.vehicleManager = vehicleManager;

        this.bookings = new ArrayList<>();
    }

    // =====================================
    // DAY 8: CREATE BOOKING
    // =====================================

    public Booking createBooking(String vehicleNumber) {

        Vehicle vehicle =
                vehicleManager.findVehicle(vehicleNumber);

        if (vehicle == null) {

            System.out.println("Vehicle is not registered!");

            return null;
        }

        // Check active booking
        if (hasActiveBooking(vehicleNumber)) {

            System.out.println(
                    "Vehicle already has an active booking!");

            return null;
        }

        // Check whether vehicle is already parked
        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                Vehicle parkedVehicle = slot.getParkedVehicle();

                if (parkedVehicle != null
                        && parkedVehicle.getVehicleNumber()
                        .equalsIgnoreCase(vehicleNumber)) {

                    System.out.println(
                            "Vehicle is already parked!");

                    return null;
                }
            }
        }

        // Find available slot
        for (ParkingFloor floor : parkingLot.getFloors()) {

            for (ParkingSlot slot : floor.getSlots()) {

                if (slot.getStatus() == SlotStatus.AVAILABLE) {

                    boolean reserved = slot.reserveSlot();

                    if (reserved) {

                        Booking booking = new Booking(
                                nextBookingId,
                                vehicle,
                                slot,
                                floor.getFloorNumber()
                        );

                        bookings.add(booking);

                        nextBookingId++;

                        System.out.println(
                                "Booking created successfully!");

                        booking.displayBooking();

                        return booking;
                    }
                }
            }
        }

        System.out.println("No available parking slot!");

        return null;
    }

    // =====================================
    // DAY 8: CHECK ACTIVE BOOKING
    // =====================================

    public boolean hasActiveBooking(String vehicleNumber) {

        for (Booking booking : bookings) {

            if (booking.getBookingStatus()
                    == BookingStatus.CONFIRMED
                    && booking.getVehicle()
                    .getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber)) {

                return true;
            }
        }

        return false;
    }

    // =====================================
    // DAY 8: VIEW ALL BOOKINGS
    // =====================================

    public void viewAllBookings() {

        if (bookings.isEmpty()) {

            System.out.println("No bookings found!");

            return;
        }

        for (Booking booking : bookings) {

            booking.displayBooking();
        }
    }

    // =====================================
    // DAY 8: FIND BOOKING BY ID
    // =====================================

    public Booking findBooking(int bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId() == bookingId) {

                return booking;
            }
        }

        return null;
    }

    // =====================================
    // DAY 9: CANCEL BOOKING
    // =====================================

    public boolean cancelBooking(int bookingId) {

        // Step 1: Find booking
        Booking booking = findBooking(bookingId);

        if (booking == null) {

            System.out.println("Booking not found!");

            return false;
        }

        // Step 2: Check booking status
        if (booking.getBookingStatus()
                != BookingStatus.CONFIRMED) {

            System.out.println(
                    "Booking cannot be cancelled!");

            System.out.println(
                    "Current Status: "
                            + booking.getBookingStatus());

            return false;
        }

        // Step 3: Get reserved slot
        ParkingSlot slot = booking.getParkingSlot();

        // Step 4: Release reserved slot
        slot.setStatus(SlotStatus.AVAILABLE);

        // Step 5: Update booking status
        booking.setBookingStatus(BookingStatus.CANCELLED);

        // Step 6: Display success
        System.out.println(
                "\nBooking cancelled successfully!");

        System.out.println(
                "Booking ID: " + booking.getBookingId());

        System.out.println(
                "Vehicle Number: "
                        + booking.getVehicle().getVehicleNumber());

        System.out.println(
                "Released Slot ID: " + slot.getSlotId());

        System.out.println(
                "Slot Status: " + slot.getStatus());

        System.out.println(
                "Booking Status: "
                        + booking.getBookingStatus());

        return true;
    }

    // =====================================
    // DAY 9: VIEW BOOKING STATUS
    // =====================================

    public void viewBookingStatus(int bookingId) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {

            System.out.println("Booking not found!");

            return;
        }

        System.out.println("\n========== BOOKING STATUS ==========");

        System.out.println(
                "Booking ID: " + booking.getBookingId());

        System.out.println(
                "Vehicle Number: "
                        + booking.getVehicle().getVehicleNumber());

        System.out.println(
                "Booking Status: "
                        + booking.getBookingStatus());

        System.out.println("====================================");
    }
}