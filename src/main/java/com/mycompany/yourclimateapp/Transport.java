package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.*;

public class Transport {
    public static void setTransportChoice() {
        enableAllButtons();
        mainTextArea.setText("How are you going there?");
        
        choice1.setText("Self-drive");
        choice2.setText("Public Transport");
        choice3.setText("Bicycle");
        choice4.setText("<");
    }
    
    public static void toMall() {
        position = "toMall";
        setTransportChoice();
    }
    
    public static void toSupermarket() {
        position = "toSupermarket";
        setTransportChoice();
    }
    
    public static void toHome() {
        position = "toHome";
        setTransportChoice();
    }
}
