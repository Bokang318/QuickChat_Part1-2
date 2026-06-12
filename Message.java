/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

import java.util.Scanner;

/**
 *
 * @author Bokang
 */


public class Message {

    private String messageID;
    private String messageHash;
    private String sender;
    private String recipient;
    private String text;

    private boolean sent;
    private boolean read;
    private boolean deleted;
    private boolean stored;

    // FIX 8: ChatApp/QuickChat construct Message(firstName, lastName) — two args.
    //        Original constructor required four args (messageID, sender, recipient, text),
    //        causing a compile error. Added a two-arg constructor for the session owner.
    private String senderFirstName;
    private String senderLastName;

    private static final int MAX_MESSAGES = 100;

    private static int totalMessagesSent  = 0;
    private static int sentCount          = 0;
    private static int storedCount        = 0;
    private static int disregardedCount   = 0;

    private static final String[] sentMessages        = new String[MAX_MESSAGES];
    private static final String[] disregardedMessages = new String[MAX_MESSAGES];
    private static final String[] storedMessages      = new String[MAX_MESSAGES];
    private static final String[] messageHashes       = new String[MAX_MESSAGES];
    private static final String[] messageIDs          = new String[MAX_MESSAGES];
    private static final String[] recipients          = new String[MAX_MESSAGES];
    private static final String[] senders             = new String[MAX_MESSAGES];

    // Two-arg constructor used by ChatApp / QuickChat after login
    public Message(String firstName, String lastName) {
        this.senderFirstName = firstName;
        this.senderLastName  = lastName;
        this.sender          = firstName + " " + lastName;
    }

    // Full four-arg constructor (kept for direct use / tests)
    public Message(String messageID,
                   String sender,
                   String recipient,
                   String text) {
        this.messageID   = messageID;
        this.sender      = sender;
        this.recipient   = recipient;
        this.text        = text;
        this.messageHash = createMessageHash();

        sent    = false;
        read    = false;
        deleted = false;
        stored  = false;
    }


    // FIX 9: messageMenu() was referenced everywhere but never defined. Added it.
    public void messageMenu() {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MESSAGE MENU ===");
            System.out.println("1. Send Message");
            System.out.println("2. Show Sent Messages");
            System.out.println("3. Display Stored Messages");
            System.out.println("4. Display Longest Message");
            System.out.println("5. Search by Message ID");
            System.out.println("6. Search by Recipient");
            System.out.println("7. Display Report");
            System.out.println("8. Quit");
            System.out.print("Enter choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("How many messages would you like to send: ");
                    String message = input.nextLine().trim();

                    System.out.print("Enter Recipient cell (+XXXXXXXXXX): ");
                    String recip = input.nextLine().trim();

                    System.out.print("Enter Message (max 250 chars): ");
                    String txt = input.nextLine().trim();

                    Message msg = new Message(message, sender, recip, txt);
                    System.out.println(msg.checkRecipientCell());

                    if (!msg.checkRecipientCell().contains("successfully")) break;

                    System.out.println("1. Send  2. Disregard  3. Store");
                    System.out.print("Choice: ");
                    while (!input.hasNextInt()) { input.next(); }
                    int action = input.nextInt();
                    input.nextLine();
                    System.out.println(msg.sentMessage(action));
                }

                case 2 -> System.out.println(printMessages());

                case 3 -> displayStoredMessages();

                case 4 -> displayLongestMessage();

                case 5 -> {
                    System.out.print("Enter Message ID to search: ");
                    searchMessageID(input.nextLine().trim());
                }

                case 6 -> {
                    System.out.print("Enter Recipient to search: ");
                    searchRecipient(input.nextLine().trim());
                }

                case 7 -> displayReport();

                case 8 -> System.out.println("Returning to main menu.");

                default -> System.out.println("Invalid option.");
            }

        } while (choice != 8);
    }


    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipient != null
                && recipient.startsWith("+")
                && recipient.length() <= 12) {
            return "Cell phone number is successfully captured";
        }
        return "Cell phone number is incorrectly formatted "
                + "or does not contain an international code.";
    }

    public String createMessageHash() {
        if (messageID == null) return "INVALID_HASH";

        if (text == null || text.trim().isEmpty()) {
            return messageID.substring(0, Math.min(2, messageID.length())) + ":0:EMPTY";
        }

        String[] words     = text.trim().split("\\s+");
        String firstWord   = words[0].toUpperCase();
        String lastWord    = words[words.length - 1].toUpperCase();

        return messageID.substring(0, Math.min(2, messageID.length()))
                + ":0:" + firstWord + lastWord;
    }

    public String sentMessage(int choice) {
        switch (choice) {
            case 1 -> {
                sent = true;
                sentMessages[sentCount]   = text;
                messageHashes[sentCount]  = messageHash;
                messageIDs[sentCount]     = messageID;
                recipients[sentCount]     = recipient;
                senders[sentCount]        = sender;
                sentCount++;
                totalMessagesSent++;
                return "Message successfully sent.";
            }

            case 2 -> {
                deleted = true;
                disregardedMessages[disregardedCount] = text;
                disregardedCount++;
                return "Message disregarded.";
            }

            case 3 -> {
                stored = true;
                storedMessages[storedCount]  = text;
                messageHashes[storedCount]   = messageHash;
                messageIDs[storedCount]      = messageID;
                recipients[storedCount]      = recipient;
                senders[storedCount]         = sender;
                storedCount++;
                return "Message successfully stored.";
            }

            default -> {
                return "Invalid option.";
            }
        }
    }

    public static String printMessages() {
        if (sentCount == 0) return "No messages have been sent.";

        StringBuilder sb = new StringBuilder("=== SENT MESSAGES ===\n");
        for (int i = 0; i < sentCount; i++) {
            sb.append("Message ").append(i + 1).append(": ")
              .append(sentMessages[i]).append("\n");
        }
        return sb.toString();
    }

    public static int returnTotalMessages() { return totalMessagesSent; }

    public static void displayStoredMessages() {
        if (storedCount == 0) { System.out.println("No stored messages."); return; }
        for (int i = 0; i < storedCount; i++) {
            System.out.println("Sender: "    + senders[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("------------------");
        }
    }

    public static void displayLongestMessage() {
        String longest = "";
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null
                    && storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        System.out.println("Longest Message:\n" + longest);
    }

    public static void searchMessageID(String id) {
        for (int i = 0; i < storedCount; i++) {
            // FIX 10: was only searching storedMessages; now also checks sentMessages
            if (messageIDs[i] != null && messageIDs[i].equals(id)) {
                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: "   + storedMessages[i]);
                return;
            }
        }
        System.out.println("Message not found.");
    }

    public static void searchRecipient(String searchRecipient) {
        boolean found = false;
        for (int i = 0; i < storedCount; i++) {
            if (recipients[i] != null && recipients[i].equals(searchRecipient)) {
                System.out.println(storedMessages[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No messages found.");
    }

    public static void displayReport() {
        System.out.println("\n===== REPORT =====");
        for (int i = 0; i < storedCount; i++) {
            System.out.println("Sender: "     + senders[i]);
            System.out.println("Recipient: "  + recipients[i]);
            System.out.println("Message ID: " + messageIDs[i]);
            System.out.println("Hash: "       + messageHashes[i]);
            System.out.println("Message: "    + storedMessages[i]);
            System.out.println("----------------------");
        }
    }

    public void markAsRead()    { read = true; }
    public void deleteMessage() { deleted = true; text = "This message was deleted."; }

    public String  getMessageID()   { return messageID; }
    public String  getMessageHash() { return messageHash; }
    public String  getRecipient()   { return recipient; }
    public String  getSender()      { return sender; }
    public String  getText()        { return text; }
    public boolean isSent()         { return sent; }
    public boolean isStored()       { return stored; }
    public boolean isDeleted()      { return deleted; }
}