package com.smartparking.model;

import com.smartparking.enums.BookingStatus;

public class Booking {

    private int bookingId;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private int floorNumber;
    private BookingStatus bookingStatus;

    // Constructor
    public Booking(int bookingId,
                   Vehicle vehicle,
                   ParkingSlot parkingSlot,
                   int floorNumber) {

        this.bookingId = bookingId;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.floorNumber = floorNumber;
        this.bookingStatus = BookingStatus.CONFIRMED;
    }

    // Getters
    public int getBookingId() {
        return bookingId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    // Update booking status
    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    // Display booking details
    public void displayBooking() {

        System.out.println("\n========== BOOKING DETAILS ==========");

        System.out.println("Booking ID: " + bookingId);

        System.out.println(
                "Vehicle Number: "
                        + vehicle.getVehicleNumber()
        );

        System.out.println("Floor Number: " + floorNumber);

        System.out.println(
                "Slot ID: "
                        + parkingSlot.getSlotId()
        );

        System.out.println(
                "Booking Status: "
                        + bookingStatus
        );

        System.out.println("=====================================");
    }
}