/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yourclimateapp;

import java.sql.*;

/**
 *
 * @author User
 */
public class User {

    
    //data fields(user id and password)
    private String username;
    private String password;
    private String email;

    public User(String username,  String email,String password) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    
    }

}
