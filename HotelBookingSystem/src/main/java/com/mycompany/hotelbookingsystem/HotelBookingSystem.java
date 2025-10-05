package com.mycompany.hotelbookingsystem;

import java.util.*;

public class HotelBookingSystem {
    public static void main(String[] args) {
        // Initialization of system components
        Scanner input = new Scanner(System.in);
        User user = new User();
        Hotel NewHotel = new Hotel("La Casa");
        Staff staff = null;
        Administrator administrator = new Administrator("admin", "Admin@123");
        Customer customer = null;

        List<User> user_accounts = new ArrayList<>();
        System.out.println("*******************************************************");
        System.out.println("Welcome to the Hotel La Casa!\n"
                + "\nPLease use our mail and whatsApp number to get more information"
                + "\nmail: LaCasa404@gmail.com"
                + "\nwhatsApp: +14089811307"
                         + "\n*******************************************************");
        System.out.println();
        while (true) {
            System.out.println("Select user role:");
            System.out.println("1. Staff");
            System.out.println("2. Administrator");
            System.out.println("3. Customer");
            System.out.println("0. Exit");

            int roleChoice = input.nextInt();
            input.nextLine(); // Consume newline

            switch (roleChoice) {
                case 1:
                    // Staff login and registration
                    if (staff == null) {
                        System.out.print("Enter staff username: ");
                        String staff_username = input.nextLine();
                        if(User.isUnique_username(staff_username)){
                            System.out.print("Enter staff password: ");
                            String staffPassword = input.nextLine();
                            if (administrator.isPassword_strong(staffPassword)) {
                                if (administrator.Login_Validation(staff_username, staffPassword)) {
                                    staff = new Staff(staff_username, staffPassword);
                                    System.out.println("You are now logged in!");
                                } else {
                                    System.out.println("Account for staff has not been created. "
                                                 + "Please send an email to admin101@gmail.com regarding this issue.");
                                }
                            } 
                            else {
                               System.out.println("Password must be at least 8 characters long and include lowercase, uppercase, digit, and special character.");
                            }
                        }
                        else{
                            System.out.println("Username already exists, choose another name");
                        }
                    }
                    else {
                        staff_menu(input, NewHotel, staff, administrator );
                    }
                    break;
                case 2:
                    // Administrator login and menu
                    admin_menu(input, administrator, user_accounts, staff, customer);
                    break;
                case 3:
                    // Customer login and registration
                    if (customer == null) {
                        System.out.println("You are not registered. Register to log in.");
                        System.out.print("Enter a username: ");
                        String username = input.nextLine();
                        System.out.print("Enter a password: ");
                        String password = input.nextLine();

                        if (user.isPassword_strong(password)) {
                            if (!user.Login_Validation(username, password)) {
                                customer = new Customer(username, password);
                                System.out.println("Registration successful. You are now logged in.");
                            } else {
                                System.out.println("Username already exists. Please choose another username.");
                            }
                        } else {
                            System.out.println("Password must be at least 8 characters long and include lowercase, uppercase, digit, and special character.");
                        }
                    } else {
                        customer_menu(input, NewHotel, customer, administrator);
                    }
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void staff_menu(Scanner input, Hotel hotel, Staff staff, Administrator admin) {
        boolean isStaff_loggedin = true;
        while(isStaff_loggedin){
            System.out.println("Staff Menu:");
            System.out.println("1. Add Hotel Information");
            System.out.println("2. Approve Booking");
            System.out.println("3. View Available Rooms");
            System.out.println("0. Back to Main Menu");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter room name: ");
                    String roomName = input.nextLine();
                    System.out.print("Enter room price: ");
                    double roomPrice = input.nextDouble();
                    input.nextLine();
                    System.out.print("Enter Add-on name: ");
                    String addonName = input.nextLine();
                    System.out.print("Enter Add-on price: ");
                    double addonPrice = input.nextDouble();
                    
                    staff.add_hotel_Info(hotel, roomName, roomPrice, addonName, addonPrice, admin);
                break;
                case 2:
                System.out.print("Enter booking to approve: ");
                String bookingToApprove = input.nextLine();
                staff.approve_booking(bookingToApprove, hotel);
                
              //  staff.approveBooking(bookingToApprove);
                break;
            case 3:
                staff.viewAvailableRooms(hotel);
                break;
            case 0:
                isStaff_loggedin = false;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        }       
    }

    private static void admin_menu(Scanner scanner, Administrator administrator, List<User> userAccounts, Staff staff, Customer customer) {
        boolean isadmin_Logged = true;
        while(isadmin_Logged){
            System.out.println("Administrator Menu:");
            System.out.println("1. Create User Account");
            System.out.println("2. Generate Report");
            System.out.println("3. Remove User Access");
            System.out.println("0. Back to Main Menu");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
            case 1:
                System.out.println("Enter user name");
                String new_username = scanner.nextLine();
                System.out.println("Create a password for this user");
                String new_password = scanner.nextLine();
                administrator.create_account_user(new_username, new_password, userAccounts);
                break;
            case 2:
                administrator.generate_report();
                break;
            case 3:
                System.out.println("Enter username to remove");
                String usernameToRemove = scanner.nextLine();
                administrator.remove_access_to_user(usernameToRemove, userAccounts, staff, customer);
                break;
            case 0:
                isadmin_Logged = false;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
            }
        }

    }

    private static void customer_menu(Scanner scanner, Hotel hotel, Customer customer, Administrator admin) {
        boolean isCustomer_logged = true;
        while(isCustomer_logged){
            System.out.println("Customer Menu:");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Available Addons");
            System.out.println("4. Add Addons");
            System.out.println("5. View Total Price");
            System.out.println("6. Select Payment Method");
            System.out.println("0. Back to Main Menu");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
            case 1:
                customer.view_available_rooms(hotel);
                break;
            case 2:
                System.out.print("Enter room to book: ");
                String roomToBook = scanner.nextLine();
                customer.book_Room(hotel, roomToBook, admin);
                break;
            case 3:
                customer.view_available_addons(hotel);
                break;
            case 4:
                customer.view_available_addons(hotel);
                System.out.print("Enter addon to add: ");
                String addonToAdd = scanner.nextLine();
                customer.add_Addon(hotel, addonToAdd, admin);
                break;
            case 5:
                double totalPrice = customer.calculate(hotel);
                System.out.println("Total price: $" + totalPrice);
                break;
            case 6:
                customer.selectPaymentMethod();
                break;
            case 0:
                isCustomer_logged = false;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}