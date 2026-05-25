/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

import java.util.regex.Pattern;

/**
 *
 * @author Bokang
 */
public class Login {
    private String storedUsername = "";
    private String storedPassword = "";
    private String storedFirstName = "";
    private String storedLastName = "";
    
    
    public boolean checkUsername(String username)
    {
        return username != null 
                && username.contains("_") 
                && username.length() <=5;
    }
    
    
    public boolean checkPasswordComplexity(String password)
    {
        if(password == null || password.length() < 8) return false;
        boolean capital = false, number = false, special = false;
        for(char ch: password.toCharArray())
        {
            if(Character.isUpperCase(ch)) capital = true;
            if(Character.isDigit(ch)) number = true;
            if(!Character.isLetterOrDigit(ch)) special = true;
        }
        
        return capital && number && special;
    }
    
    public boolean checkCellPhoneNumber(String cell)
    {
        if(cell == null) return false;
        return Pattern.matches("^\\+\\d{10}$",cell);
    }
    
    
    public String registerUser(String username, String password,String phone)
    {
        if(!checkUsername(username))
        {
            return "Username is not correctly formatted. "
                    +"Please ensure that your username contains"
                    +" an underscore and that is no more than five characters long.";
        }
        
        if(!checkPasswordComplexity(username))
        {
            return "Password is not correctly formatted. "
                    +"Please ensure that your password contains"
                    +" at least eight characters, a capital letter,"+
                    "a number, and a special character.";
        }
        
        if(!checkCellPhoneNumber(phone))
        {
            return "Cell phone number incorrectly formatted or "
                    +"does not contain an international code."
                    +" Please correct the nubmer and try again.";
            
        }
        
        storedUsername = username;
        storedUsername = username;
        String [] parts = username.split("_",2);
        storedFirstName = parts[0];
        storedLastName = (parts.length > 1) ? parts[1] : "";
        
        return "Username successfully captured. Password successfully captured."
                +"Cell phone number succefully added.";
    }
    
    
    public boolean loginUser(String username, String password)
    {
        return storedUsername.equals(username) && storedPassword.equals(password);
    }
    
    public String returnLoginStatus(String username, String password)
    {
        if(loginUser(username,password))
        {
            return "Welcome "+ storedFirstName +" "+storedLastName
                    + ", it is nice to see ou again";
        }
        return "Username or password is incorrect, please try again";
    }
    
    
    
    public String getStoredUsername() {return storedUsername;}
    public String getStoredFirstName() {return storedFirstName;}
    public String getStoredLastName() {return storedLastName;}
    
 
}
