package com.bookmystay;

import java.util.HashMap;

// Room class
class Room {
    int id;
    String type;
    boolean available;

    Room(int id, String type) {
        this.id = id;
        this.type = type;
        this.available = true;
    }
}

// Main logic class
public class HotelBookingApp {

    HashMap<Integer, Room> rooms = new HashMap<>();
    BookingQueueManager queueManager = new BookingQueueManager();

    // Add room
    public void addRoom(int id, String type) {
        rooms.put(id, new Room(id, type));
    }

    // Book room
    public void bookRoom(String name, int id) {
        if (rooms.containsKey(id) && rooms.get(id).available) {
            rooms.get(id).available = false;
            System.out.println("Room booked for " + name);
        } else {
            queueManager.addToQueue(name);
        }
    }

    // Cancel booking
    public void cancelBooking(int id) {
        if (rooms.containsKey(id)) {
            rooms.get(id).available = true;
            System.out.println("Room " + id + " is now available");

            // Assign to next waiting customer
            if (queueManager.hasWaiting()) {
                String next = queueManager.getNextCustomer();
                bookRoom(next, id);
            }
        }
    }
}

