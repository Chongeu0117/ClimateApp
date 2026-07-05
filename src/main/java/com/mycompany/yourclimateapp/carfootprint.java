/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yourclimateapp;

/**
 *
 * @author chloe
 */
public class carfootprint {
    public double mileage;
    
    public carfootprint (double mileage){
        this.mileage = mileage;
    }
    public double calculateCarFootprint() {
        return (mileage * 0.79);
    }
}


