package com.mycompany.hotelbookingsystem;

import java.util.*;


class User {
    String username;
    String password;
    static List<User> userList = new ArrayList<>();

    User() {

    }

    User(String username, String password) {
        this.username = username.toLowerCase();
        this.password = password.toLowerCase();
        userList.add(this);
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    //this checks if the pass is unique
    static boolean isUnique_username(String username) {
        for (User user : userList) {
            if (user.getUsername().equals(username.toLowerCase())) {
                return true; // Username already exists
            }
        }
        return false; // Username is unique
    }

    boolean Login_Validation(String username, String password) {
        for (User user : userList) {
            if (user.username.equals(username.toLowerCase()) && user.password.equals(password.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    //this checks if the password is strong
    boolean isPassword_strong(String password) {
        if (password.length() < 8) {
            return false;
        }

        int lowerCaseCount = 0;
        int upperCaseCount = 0;
        int digitCount = 0;
        int specialCharCount = 0;

        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) {
                lowerCaseCount++;
            } else if (Character.isUpperCase(c)) {
                upperCaseCount++;
            } else if (Character.isDigit(c)) {
                digitCount++;
            } else {
                specialCharCount++;
            }
        }

        return lowerCaseCount > 0 && upperCaseCount > 0 && digitCount > 0 && specialCharCount > 0;
    }
}
