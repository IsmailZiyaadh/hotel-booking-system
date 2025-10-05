package com.mycompany.hotelbookingsystem;

import java.util.*;

// This class represents a customer in the system, inheriting from User.
class Customer extends User {
    private List<String> bookedRooms;
    private List<String> selectedAddons;

    Customer(String username, String password) {
        super(username, password);
        bookedRooms = new ArrayList<>();
        selectedAddons = new ArrayList<>();
    }

    public void view_available_rooms(Hotel hotel) {
        System.out.println("Available rooms at " + hotel.getName() + ":");
        Map<String, Double> availableRooms = hotel.getAvailableRooms();
        for (Map.Entry<String, Double> entry : availableRooms.entrySet()) {
            String room = entry.getKey();
            double price = entry.getValue();
            System.out.println(room + " - $" + price);
        }
    }

    public void book_Room(Hotel hotel, String room, Administrator admin) {
        if (hotel.getAvailableRooms().containsKey(room)) {
            bookedRooms.add(room);
            admin.update_bookedRooms_report("Room booked: " + room);
            System.out.println("Room " + room + " booked.");
        } else {
            System.out.println("Room " + room + " not available.");
        }
    }

    public void view_available_addons(Hotel hotel) {
        System.out.println("Available addons at " + hotel.getName() + ":");
        Map<String, Double> availableAddons = hotel.getAddons();
        for (Map.Entry<String, Double> entry : availableAddons.entrySet()) {
            String addon = entry.getKey();
            double price = entry.getValue();
            System.out.println(addon + " - $" + price);
        }
    }

    public void add_Addon(Hotel hotel, String addon, Administrator admin) {
        if (hotel.getAddons().containsKey(addon)) {
            selectedAddons.add(addon);
            admin.update_addedAddons_report("Addon added: "+addon);
            System.out.println("Addon " + addon + " added.");
        } else {
            System.out.println("Addon " + addon + " not available.");
        }
    }

    public double calculate(Hotel hotel) {
        double total = 0;

        for (String room : bookedRooms) {
            total += hotel.getAvailableRooms().get(room);
        }

        for (String addon : selectedAddons) {
            total += hotel.getAddons().get(addon);
        }

        return total;
    }

    public void selectPaymentMethod() {
        Scanner input = new Scanner(System.in);
        System.out.println("Select Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Bank Transfer");
        System.out.println("3. Cash (Dollar)");

        int paymentChoice = input.nextInt();
        input.nextLine();  // Consume newline

        switch (paymentChoice) {
            case 1:
                System.out.println("Please swipe, insert or tap the card."
                        + "\nThank you for choosing La Casa"
                        + "\n Have a nice day");
                break;
            case 2:
                System.out.println("Account number(USD): 77730000423372"
                                  +"\nViber number: 9811307"
                                  + "\nplease send transfer slip to this viber number or email to habibi101@gmail.com");
                System.out.println();
                System.out.print("Enter total price of your booking! ");
                double numUSD = input.nextDouble();
                System.out.println("$"+numUSD+" has been processed with Bank Transfer to Account number(USD): 77730000423372."
                        + "\n Thank you for choosing La Casa"
                        + "\n Have a nice day :)");
                
                break;
            case 3:
                System.out.println("Please Pay the total amount at the register Thank you :)");
                break;
            default:
                System.out.println("Invalid payment method choice.");
        }
    }

    public void register_user(String username, String password) {
        if (isUnique_username(username) && Login_Validation(username, password)) {
            Customer newCustomer = new Customer(username, password);
            userList.add(newCustomer);
            System.out.println("Registration successful.");
        }
    }

    
}