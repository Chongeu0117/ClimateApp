package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.*;
import static com.mycompany.yourclimateapp.Food.foodMall;
import static com.mycompany.yourclimateapp.ChoiceHandler.resetButton;

public class Mall {
    public static void arriveMall() {      
        goneOut = true;
        position = "arriveMall";
        if(!fullBelly) {
            resetButton(ateAtMall, choice1);
        } else {
            choice1.setEnabled(false);
        }
        resetButton(shoppedClothes, choice2);
        resetButton(shoppedPhone, choice3);
        
        if(mallChoiceCounter > 0) { 
            
        } else {
            mainTextArea.setText("You've arrived at the mall.\nYour first action is to...");
        }

        choice1.setText("Eat " + mealTime);
        choice2.setText("Shop for clothes");
        choice3.setText("Shop for phone");
        choice4.setText("Go home");
    }
    
    public static void eatMall() {
        if(fullBelly) {
            mainTextArea.setText("You already ate " + mealTime + "! You're still full.");
            choice1.setEnabled(false);
        } else {
            if(!ateAtMall) { choice1.setEnabled(true); }
            foodMall();
        }
    }
    
    public static void shopClothes() {
        if(shoppedClothes) {
            mainTextArea.setText("You already ate " + mealTime + "! You're still full.");
            choice2.setEnabled(false);
        } else {
            clothesChoice();
        }
    }
    
    public static void shopPhone() {
        if(shoppedPhone) {
            mainTextArea.setText("You've already bought a phone! How many do you need?!");
            choice3.setEnabled(false);
        } else {
            phoneChoice();
        }
    }
    
    public static void clothesChoice() {
        enableAllButtons();
        position = "clothesChoice";
        mainTextArea.setText("You got the budget, just not the style. Which will it be?");
        
        choice1.setText("H&M");
        choice2.setText("Nike");
        choice3.setText("Prada");
        choice4.setText("<");
    }
    
    public static void choseClothes() {
        mallScreenCounter++;
        shoppedClothes = true;
        position = "choseClothes";
        mainTextArea.setText("That'll cover the new few months of your fashion... let's see what else we can do.");
        
        choice1.setText(">");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }
    
    public static void phoneChoice() {
        enableAllButtons();
        position = "phoneChoice";
        mainTextArea.setText("Your current phone is already 10 years old... time to buy a new one. iPhone sounds good, but which model?");
        
        choice1.setText("iPhone 10");
        choice2.setText("iPhone 13 PRO MAX");
        choice3.setText("iPhone 15");
        choice4.setText("<");
    }
    
    public static void chosePhone() {
        mallScreenCounter++;
        shoppedPhone = true;
        position = "chosePhone";
        mainTextArea.setText("That was a bit of a hefty price... let's see what else we can do.");
        
        choice1.setText(">");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }
}
