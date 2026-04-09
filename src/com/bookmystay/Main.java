package com.bookmystay;

public class Main {
    public static void main(String[] args) {

        HotelBookingApp app = new HotelBookingApp();

        // Add rooms
        app.addRoom(101, "Single");

        // Booking attempts
        app.bookRoom("Alice", 101);
        app.bookRoom("Bob", 101);
        app.bookRoom("Charlie", 101);

        // Cancel booking
        System.out.println("\nCancelling booking...\n");
        app.cancelBooking(101);
    }
}