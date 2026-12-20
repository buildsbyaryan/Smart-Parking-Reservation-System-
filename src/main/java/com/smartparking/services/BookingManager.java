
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

    public BookingManager(ParkingLot parkingLot,
                          VehicleManager vehicleManager) {

        this.parkingLot = parkingLot;
        this.vehicleManager = vehicleManager;
        this.bookings = new ArrayList<>();
    }

    // DAY 8: Create Booking
    public Booking createBooking(String vehicleNumber) {

        Vehicle vehicle = vehicleManager.findVehicle(vehicleNumber);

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

    // NEW: Check active booking by vehicle number
    public boolean hasActiveBooking(String vehicleNumber) {

        for (Booking booking : bookings) {

            if (booking.getBookingStatus() == BookingStatus.CONFIRMED
                    && booking.getVehicle()
                    .getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber)) {

                return true;
            }
        }

        return false;
    }

    // View All Bookings
    public void viewAllBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    // Find Booking By ID
    public Booking findBooking(int bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }

        return null;
    }
}
