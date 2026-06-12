/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;



/**
 *
 * @author Bokang
 */
import java.util.Scanner;
import java.util.regex.Pattern;

public class Login {
    private String storedUsername;
    private String storedPassword;
    private String storedFirstName;
    private String storedLastName;

    private int failedAttempts = 0;        // FIX 1: track failed attempts across calls (was local, always 0)
    private static final int MAX_ATTEMPTS = 3;


    public boolean checkUsername(String username) {
        return username != null
                && username.contains("_")
                && username.length() <= 5;
    }


    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean capital = false, number = false, special = false;
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch))      capital = true;
            if (Character.isDigit(ch))          number  = true;
            if (!Character.isLetterOrDigit(ch)) special = true;
        }
        return capital && number && special;
    }
    
    
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+27[6-8]\\d{8}$");

    public boolean checkCellPhoneNumber(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    
}


    
    


    // FIX 2: registerUser() now accepts & stores firstName/lastName from parameters,
    //         not derived from username split (which was also wrong: it split the
    //         username, not the actual name fields).
    public boolean registerUser() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String firstName = input.nextLine().trim();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine().trim();

        System.out.print("Enter Username (must contain '_', max 5 chars): ");
        String username = input.nextLine().trim();

        System.out.print("Enter Password (min 8 chars, 1 uppercase, 1 digit, 1 special): ");
        String password = input.nextLine().trim();

        System.out.print("Enter Cell Phone Number (e.g. +27821234567): ");
        String phone = input.nextLine().trim();

        if (!checkUsername(username)) {
            System.out.println("Username is not correctly formatted. "
                    + "Please ensure that your username contains an underscore "
                    + "and is no more than five characters long.");
            return false;
        }

        // FIX 3: was checking checkPasswordComplexity(username) — should be password
        if (!checkPasswordComplexity(password)) {
            System.out.println("Password is not correctly formatted. "
                    + "Please ensure that your password contains at least eight characters, "
                    + "a capital letter, a number, and a special character.");
            return false;
        }

        if (!checkCellPhoneNumber(phone)) {
            System.out.println("Cell phone number incorrectly formatted or does not contain "
                    + "an international code. Please correct the number and try again.");
            return false;
        }

        storedUsername  = username;
        storedPassword  = password;
        storedFirstName = firstName;   // FIX 4: store the actual first/last name fields
        storedLastName  = lastName;

        System.out.println("Username successfully captured. "
                + "Password successfully captured. "
                + "Cell phone number successfully added.");
        return true;
    }


    // FIX 5: loginUser() was computing isValid but always returning true.
    //         Now returns the actual comparison result.
    public boolean loginUser(String username, String password) {
        if (storedUsername == null) return false;
        return storedUsername.equals(username) && storedPassword.equals(password);
    }

    // Interactive version used by ChatApp / QuickChat
    public boolean loginUser() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = input.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = input.nextLine().trim();
        return loginUser(username, password);
    }


    // FIX 6: returnLoginStatus(boolean) — original signature took two String params
    //         (username & password) which the callers in ChatApp/QuickChat never had;
    //         callers already called loginUser() and passed the boolean result.
    //         Also: count was always 0 so the lockout branch was unreachable.
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            failedAttempts = 0;
            return "Welcome " + storedFirstName + " " + storedLastName
                    + ", it is nice to see you again.";
        }

        failedAttempts++;
        int remaining = MAX_ATTEMPTS - failedAttempts;

        if (remaining > 0) {
            return "Username or password is incorrect, please try again. "
                    + "You have " + remaining + " attempt(s) left.";
        }

        return "You have entered too many incorrect attempts. Account now locked.";
    }


    // FIX 7: getters renamed to match what ChatApp/QuickChat/Message call
    public String getUsername()   { return storedUsername; }
    public String getFirstName()  { return storedFirstName; }
    public String getLastName()   { return storedLastName; }

    // Keep old names too so nothing else breaks
    public String getStoredUsername()  { return storedUsername; }
    public String getStoredFirstName() { return storedFirstName; }
    public String getStoredLastName()  { return storedLastName; }
}