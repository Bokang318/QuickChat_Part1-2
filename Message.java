/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author Bokang
 */
public class Message {
    String messageID;
    String messageHash;
    String sender;
    String recipient;
    String text;
    
    
    boolean sent;
    boolean read;
    boolean deleted;
    boolean stored;
    
    private static int totalMessagesSent = 0;
    private static String[] sentMessages = new String[100];
    private static String[] disregardedMessages = new String[100];
    private static String[] storedMessages = new String[100];
    private static String[] messageHashes = new String[100];
    private static String[] messageIDs = new String[100];
    
    
    private static int sentCount = 0;
    private static int storedCount = 0;
    private static int disregardedCount = 0;
    
    
    public Message(String messageID,String sender,String recipient,String text)
    {
        
        this.sender = sender;
        this.recipient = recipient;
        this.text = text;
        this.messageHash = createMessageHash();
        
        this.sent = false;
        this.read = false;
        this.deleted = false;
        this.stored = false;
    }
    public boolean checkMessageID()
    {
        return messageID != null && messageID.length()<= 10;
    }
    
    public String checkRecipientCell()
    {
        if(recipient != null && recipient.startsWith("+") && recipient.length() <= 12)
        {
            //+27 + 9 digits= 12 characters
            return "Cell phone number is successfully captured";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again";
    }
    public String createMessageHash()
    {
        if(text == null || text.trim().isEmpty())
        {
            return messageID.substring(0,2)+ ":0:EMPTY";
        }
        String[] words = text.trim().split("\\s+");
        
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        return messageID.substring(0,2)+
                ":0:"+
                firstWord+
                lastWord;
    }
    
    public String sentMessage(int choice)
    {
        switch(choice)
        {
            case 1:
                sent=true;
                totalMessagesSent++;
                sentMessages[sentCount] = text;
                messageHashes[sentCount] = messageHash;
                messageIDs[sentCount] = messageID;
                sentCount++;
                return "Message successfully sent.";
                
                
            case 2:
                deleted = true;
                disregardedMessages[disregardedCount] = text;
                return "Press 0 to delete message";
                
            case 3:
                stored = true;
                storedMessages[storedCount++] = text;
                return "Message successfully stored.";
                
            default:
                return "invalid option. Plaese choose 1(Send), 2 (Disregarded) or 3 (Store)";
                     
        }
    }
    
    
    
    public static String printMessages()
    {
        if(sentCount == 0)
        {
            return "No messages have been sent";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== Messages Sent This Session ===\n");
        for(int i=0; i < sentCount; i++)
        {
            sb.append("Message ").append(i+1).append(": ").append(sentMessages[i]).append("\n");
        }
        return sb.toString();
    }
    
    
    public static int returnTotalMessages()
    {
        return totalMessagesSent;
    }
   
    
    
    public void displayMessage()
    {
        System.out.println("---------------------------");
        System.out.println("Message ID: "+ messageID);
        System.out.println("Message Hash: "+ messageHash);
        System.out.println("Sender: "+ sender);
        System.out.println("Recipient : "+ recipient);
        System.out.println("Text: "+ text);
        System.out.println("Sent: "+ sent);
        System.out.println("Read: "+ read);
        System.out.println("Deleted: "+ deleted);
        System.out.println("---------------------------");
        
    }
    
    public static String[] getsentMessages() {return sentMessages;}
    public static String[] getstoredMessages() {return storedMessages;}
    public static String[] getDisregardedMessages() {return disregardedMessages;}
    public static String[] getMessageHashes() {return messageHashes;}
    public static String[] getMessageIDs() {return messageIDs;}
    public static int getSentCount(){return sentCount;}
    public static int getStoredCount(){return storedCount;}
    public static int getDisregardedCount(){return disregardedCount;}
    
    
    public void markAsRead(){read = true;}
    public void deleteMessage()
    {
        deleted = true;
        text = "This message was deleted.";
    }
}
