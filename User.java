/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author Bokang
 */
public class User {
    String username;
    String password;
    String phone;
    String firstName;
    String lastName;
    
    public User(String username, String password, String phone)
    {
        this.username = username;
        this.password = password;
        this.phone = phone;
        
        String[] parts = username.split("_", 2);
        
        this.firstName = parts[0];
        this.lastName = (parts.length > 1) ? parts[1] : "";
    }
}
