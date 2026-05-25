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
      ChatApp  app = new ChatApp();
      
      boolean registered = true;
      
      System.out.println(" Welcome to QuickChat");
      
      while(!registered)
      {
          
          System.out.println("Enter username: ");
          String username = input.nextLine();
          System.out.println("Enter password: ");
          String password = input.nextLine();
          System.out.println("Enter phone number: ");
          String phone = input.nextLine();
          registered = app.registerUser(username, password, phone);
      }
      boolean loggedIn = false;
      while(!loggedIn)
      {
          System.out.println("Enter username: ");
          String u = input.nextLine();
          System.out.println("Enter password: ");
          String p = input.nextLine();
          loggedIn = app.loginUser(u, p);    
                  
      }
      int numMessages =0;
      while(numMessages <=0)
      {
          System.out.println("\nHow many messages would you like to send this session? ");
          if(input.hasNextInt())
          {
              numMessages = input.nextInt();
              input.nextLine();
              if(numMessages <=0)
              {
                  System.out.println("Please enter a number greater than 0.");
              }
              else
              {
                  System.out.println("Please enter a valid number");
                  input.nextLine();
              }
          }
      }
                  
          
          
          
          
  
    }
}
