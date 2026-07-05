/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yourclimateapp;
/**
 *
 * @author chloe
 */
public class housefootprint {
    
    // calculate carbon footprint produced by house
    double electricBill;
    double gasBill;
    double oilBill;

    public housefootprint(double electricBill, double gasBill, double oilBill) {
        this.electricBill = electricBill;
        this.gasBill = gasBill;
        this.oilBill = oilBill;
    }

    public double calculateFootprint() {
        return (electricBill * 105) + (gasBill * 105) + (oilBill * 113);
    }

   
}



