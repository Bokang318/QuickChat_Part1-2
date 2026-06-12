/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;
import java.util.Scanner;
/**
 *
 * @author Bokang
 */
public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();
        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("          QUICKCHAT");
            System.out.println("=================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Quit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next();
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    // FIX 14: registerUser() is now interactive; no args needed
                    boolean registered = login.registerUser();

                    if (registered) {
                        System.out.println("\nRegistration successful.");
                        System.out.println("Please login to continue.");

                        // FIX 15: loginUser() is now interactive; no args needed
                        boolean loginStatus = login.loginUser();

                        // FIX 16: returnLoginStatus takes boolean, not two Strings
                        System.out.println(login.returnLoginStatus(loginStatus));

                        if (loginStatus) {
                            // FIX 17: Message now has a two-arg constructor
                            Message message = new Message(
                                    login.getFirstName(),
                                    login.getLastName());
                            message.messageMenu();
                        }
                    }
                    break;

                case 2:
                    // FIX 18: getUsername() replaces getStoredUsername() for null-check
                    if (login.getUsername() == null || login.getUsername().isEmpty()) {
                        System.out.println("\nNo registered user found. Please register first.");
                        break;
                    }

                    boolean loginStatus = login.loginUser();
                    System.out.println(login.returnLoginStatus(loginStatus));

                    if (loginStatus) {
                        Message message = new Message(
                                login.getFirstName(),
                                login.getLastName());
                        message.messageMenu();
                    }
                    break;

                case 3:
                    System.out.println("\nThank you for using QuickChat. Goodbye!");
                    break;

                default:
                    System.out.println("\nIncorrect option chosen. Please try again.");
            }

        } while (choice != 3);

        input.close();
    }
}
     

