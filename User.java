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
    // FIX 19: fields were package-private; should be private with accessors
    private String username;
    private String password;
    private String phone;
    private String firstName;
    private String lastName;

    public User(String username, String password, String phone) {
        this.username = username;
        this.password = password;
        this.phone    = phone;

        String[] parts  = username.split("_", 2);
        this.firstName  = parts[0];
        this.lastName   = (parts.length > 1) ? parts[1] : "";
    }

    public String getUsername()  { return username; }
    public String getPassword()  { return password; }
    public String getPhone()     { return phone; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
}

