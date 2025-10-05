package com.mycompany.hotelbookingsystem;

import java.util.*;

class Hotel {
    private String name;
    private Map<String, Double> rooms;
    private Map<String, Double> addons;

    Hotel(String name) {
        this.name = name;
        rooms = new HashMap<>();
        addons = new HashMap<>();
        // Adding sample addons
        addons.put("WiFi", 5.0);
        addons.put("Pool Access", 10.0);
        addons.put("Meals",15.99);
        addons.put("Extra Bed", 20.99);
        // adding Sample rooms
        rooms.put("Standard, room", 150.0);
        rooms.put("Delux, room", 200.0);
        rooms.put("Suite, room", 250.0);

    }

    public String getName() {
        return name;
    }

    public void addRoom(String roomName, double roomPrice) {
        rooms.put(roomName, roomPrice);
    }

    public void addAddon(String addonName, double addonPrice) {
        addons.put(addonName, addonPrice);
    }
   

    public Map<String, Double> getAvailableRooms() {
        return rooms;
    }

    public Map<String, Double> getAddons() {
        return addons;
    }
}
