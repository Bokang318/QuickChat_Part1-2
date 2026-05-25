/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

import java.util.List;
import java.util.Random;
import java.util.Scanner;


/**
 *
 * @author Bokang
 */
public class ChatApp {
    
    private static final int MAX_USERS = 100;
    private static final int MAX_MESSAGES = 100;
    
    
    User[] users = new User[MAX_USERS];
    Message[] messages = new Message[MAX_MESSAGES];
    Login login = new Login();
    StoredMessage storedMessage = new StoredMessage();
    
    private String loggedInUser = " ";
    int userCount = 0;
    int messageCount = 0;
    
    public ChatApp()
    {
        List<Message> loaded = storedMessage.loadedMessages();
        for (Message m : loaded)
        {
            if(messageCount < MAX_MESSAGES)
            {
                messages[messageCount++] = m;
            }
        }
    }
    
    
    
    public boolean registerUser(String username, String password, String phone)
    {
        if(userCount >= MAX_USERS)
        {
            System.out.println("Maximum umber of users has been reached.");
            return false;
        }
        
        String result = login.registerUser(username, password, phone);
        System.out.println(result);
        
        if(result.startsWith("Username successfully"))
        {
            users[userCount++] = new User(username, password, phone);
            return true;
        }
        return false;
    }
    
    
    public boolean loginUser(String username,String password)
    {
        String status = login.returnLoginStatus(username,password);
        System.out.println(status);
        if(login.loginUser(username, password))
        {
           loggedInUser = username;
           return true;
        }
        
        return false;
    }
    
    public boolean checkRecipientCell(String recipient)
    {
        return recipient.matches("\\+\\d{10}");
    }
    
    
    public String generateMessageID()
    {
        Random random = new Random();
        long number = 1000000000L + (long) (random.nextDouble());
        return String.valueOf(number);
    }
    
    
    public String validateMessageLength(String text)
    {
        if(text.length() > 250)
        {
            int extra = text.length() -250;
            return "Message exceeds 250 characters by "+ extra 
                    +"; please reduce the size.";
        }
        return "Message is ready to send.";
    }
    
    public void runMessageSession(int numMessages, Scanner input)
    {
        for( int i = 0; i < numMessages; i++ )
        {
            System.out.println("\n--- Message" + (i + 1) + " of " + numMessages + "---");
            
            System.out.print("Enter recipient cell number: ");
            String recipient = input.nextLine();
            if(!checkRecipientCell(recipient))
            {
                System.out.print("Cell phone number is incorrectly formatted or "
                + "does not contain an international code."
                        +" Please correct the numer and try again.");
                i--;
                continue;
            }
            
            System.out.print("Enter message (max 250 characters): ");
            String text = input.nextLine();
            String lengthCheck = validateMessageLength(text);
            if(!lengthCheck.equals("Message is ready to send"))
            {
                
                i--;
                continue;
            }
            System.out.print(lengthCheck);
            
            String id = generateMessageID();
            Message msg = new Message(id, loggedInUser, recipient,text);
            System.out.print("Message Id generated: "+ id);
            
            System.out.print("Message Id: "+ msg.messageID);
            System.out.print("Message Hash: "+ msg.messageHash);
            System.out.print("Recipient: "+ msg.recipient);
            System.out.print("Message: "+ msg.text);
            
            
            System.out.print("\nWhat would you like to do with this message?");
            System.out.print("1) Send Message ");
            System.out.print("2) Disregard Message");
            System.out.print("3) Store messages to send later ");
            System.out.print("Enter choice: ");
            
            int choice = 0;
            if(input.hasNextInt())
            {
                choice = input.nextInt();
                input.nextLine();
            }
            else
            {
                input.nextLine();
            }
            
            String outcome = msg.sentMessage(choice);
            System.out.println(outcome);
            
            if(msg.sent || msg.stored)
            {
                messages[messageCount++] = msg;
                storedMessage.saveMessages(messages, messageCount);
            }
        }
    }
    
    
}
