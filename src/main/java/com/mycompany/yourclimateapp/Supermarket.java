package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.position;
import static com.mycompany.yourclimateapp.Game.*;

public class Supermarket {
    public static void arriveSupermarket() {
        goneOut = true;
        position = "arriveSupermarket";
        mainTextArea.setText("Giant is always a reliable and cheap supermarket. This time you came here to...");
        
        choice1.setText("Buy groceries");
        choice2.setText("Eat " + mealTime);
        choice3.setText("Go home");
        choice4.setText("");
    }
    
    public static void buyTomato() {
        position = "groceryList";
        mainTextArea.setText("Let's see... first thing's first is tomato sauce. Looks like there are some on Aisle 4. Which brand will you buy?");
        
        choice1.setText("Heinz");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }
    
    public static void buyOnion() {
        
    }
    
    public static void buyMilk() {
        
    }
    
    public static void buy() {
        
    }
}
