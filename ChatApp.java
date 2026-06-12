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

public class ChatApp {

    private Login login;
    private Message message;

    public ChatApp() {
        login = new Login();
    }

    public void registerUser() {
        boolean registered = login.registerUser();   // now calls interactive registerUser()
        if (registered) {
            System.out.println("\nRegistration successful.");
            System.out.println("Please login to continue.");
        }
    }

    public boolean loginUser() {
        boolean loginStatus = login.loginUser();     // interactive loginUser()
        // FIX 12: returnLoginStatus now takes boolean, not two Strings
        System.out.println(login.returnLoginStatus(loginStatus));

        if (loginStatus) {
            // FIX 13: Message(firstName, lastName) — two-arg constructor now exists
            message = new Message(login.getFirstName(), login.getLastName());
            return true;
        }
        return false;
    }

    public void startChatSession() {
        if (message == null) {
            System.out.println("You must login first.");
            return;
        }
        message.messageMenu();
    }

    public void runApplication() {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=========================");
            System.out.println("        QUICKCHAT");
            System.out.println("=========================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Quit");
            System.out.print("Enter Choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next();
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    if (loginUser()) startChatSession();
                    break;
                case 3:
                    System.out.println("\nThank you for using QuickChat.");
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("\nIncorrect option chosen. Please try again.");
            }

        } while (choice != 3);
    }

    public Login   getLogin()   { return login; }
    public Message getMessage() { return message; }
}
