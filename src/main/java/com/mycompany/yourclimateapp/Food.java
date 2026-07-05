package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.*;

public class Food {
    public static void goodMeal(String place) {
        position = "goodMeal" + place;
        fullBelly = true;
        timePassed();
        mainTextArea.setText("Ahhh... that was a delicious meal. Let's see what else we can do.");

        choice1.setText(">");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
        
        switch(place) {
            case "Mall":
                mallScreenCounter++;
                mallChoiceCounter++;
                ateAtMall = true;
                break;
            case "Supermarket":
                supermarketScreenCounter++;
                supermarketChoiceCounter++;
                ateAtSupermarket = true;
                break;
        }
    }
    
    public static void foodMall() {
        enableAllButtons();
        position = "foodMall";
        mainTextArea.setText("You're starting to feel hungry... it's already time for " + mealTime + ".\nWhere do you feel like eating?");

        choice1.setText("Domino's Pizza");
        choice2.setText("Chipotle");
        choice3.setText("McDonald's");
        choice4.setText("<");
    }
    
    public static void foodSupermarket() {
        enableAllButtons();
        position = "foodSupermarket";
        mainTextArea.setText("You're starting to feel hungry... it's already time for " + mealTime + ".\nWhere do you feel like eating?");

        choice1.setText("Local Cafe nearby");
        choice2.setText("Foreign restaurant");
        choice3.setText("Go to the mall");
        choice4.setText("<");
    }
}
