package com.mycompany.hotelbookingsystem;

import java.util.*;



class Administrator extends User {
    private List<String> bookedRooms_Report;
    private List<String> addedAddons_Report;
    private int user_AddedCount;
    private int user_RemovedCount;
    
    Administrator(String username, String password) {
        super(username, password);
        bookedRooms_Report = new ArrayList<>();
        addedAddons_Report = new ArrayList<>();
        user_AddedCount = 0;
        user_RemovedCount = 0;
    }

    public void create_account_user(String newUsername, String newPassword, List<User> user_acc) {
        User new_user = new User(newUsername, newPassword);
        user_acc.add(new_user);
        user_AddedCount++;
        System.out.println("User account created for " + newUsername);
    }

    public void generate_report() {
        System.out.println("Generating the daily report at Hotel La Casa!");
        System.out.println("Booked Rooms Report:");
        for (String room : bookedRooms_Report) {
            System.out.println(room);
        }

        System.out.println("\nAdded Addons Report:");
        for (String addon : addedAddons_Report) {
            System.out.println(addon);
        }
        System.out.println();
        System.out.println("Users added and removed report"
                + "\nUsers Added: " + user_AddedCount
                + "\nUsers Removed: "+user_RemovedCount);
        System.out.println();

    }
    public void update_bookedRooms_report(String room) {
        bookedRooms_Report.add(room);
    }

    public void update_addedAddons_report(String addon) {
        addedAddons_Report.add(addon);
    }

    public void remove_access_to_user(String username_removal, List<User> user_accounts, Staff staff, Customer customer) {
        User user_removal = null;       
        
        for (User user : user_accounts) {
            if (user.getUsername().equals(username_removal)) {
                user_removal = user;
            break;
            }
        }
        if (user_removal != null) {
        user_accounts.remove(user_removal);
        user_RemovedCount++;
        System.out.println("User access for " + username_removal + " has been removed!");
        } else {
        System.out.println("Username " + username_removal + " not found or has been removed!");
        }
    
    }
}
