package com.mycompany.hotelbookingsystem;

import java.util.*;

class Staff extends User {
    private List<String> pending_bookings;
    

    Staff(String username, String password) {
        super(username, password);
        pending_bookings = new ArrayList<>();
    }

    public void add_hotel_Info(Hotel hotel, String roomName, double roomPrice,String addonName, double addonPrice, Administrator admin) {
        hotel.addRoom(roomName, roomPrice);
        hotel.addAddon(addonName, addonPrice);
        admin.update_addedAddons_report("Updated Add-ons: "+addonName);
        admin.update_bookedRooms_report("updated rooms: "+roomName);
        System.out.println("Hotel information added successfully.");
    }

    public void approve_booking(String roomName, Hotel hotel) {
        if (!pending_bookings.contains(roomName)) {
            pending_bookings.add(roomName);
            hotel.getAvailableRooms().remove(roomName);
            System.out.println("Booking for " + roomName + " approved.");
        } else {
            System.out.println("Booking not found or already approved.");
        }
    }

    public void viewAvailableRooms(Hotel hotel) {
        System.out.println("Available rooms:");
        Map<String, Double> availableRooms = hotel.getAvailableRooms();
        for (Map.Entry<String, Double> entry : availableRooms.entrySet()) {
            String room = entry.getKey();
            double price = entry.getValue();
            System.out.println(room + " - $" + price);
        }
    }
}
