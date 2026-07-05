package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.*;
import static com.mycompany.yourclimateapp.Transport.*;

public class Home {
    public static void arriveHome() {
        mallScreenCounter = 0;
        supermarketScreenCounter = 0;
        mallChoiceCounter = 0;
        supermarketChoiceCounter = 0;
        
        position = "arriveHome";
        
        if(!goneOut) {
            mainTextArea.setText("It's a brand new day! You have the day off so\nyou're feeling energetic. What shall we do today?");
        } else {
            mainTextArea.setText("Back home again. You still have some energy\nleft... what else can we do?");
        }
        
        choice1.setText("Head to the mall"); // 
        choice2.setText("Buy groceries"); // missing some meat. go to local market
        choice3.setText("Study climate change");
        choice4.setText("Make " + mealTime);
    }
    
    public static void study() {
        
    }
    
    public static void checkMallOptions(String position) {
        if(shoppedClothes && shoppedPhone && ateAtMall && fullBelly) {
            if(position.equals("arriveHome")) {
                choice1.setEnabled(false);
            } else {
                choice3.setEnabled(false);
            }
            mainTextArea.setText("There's nothing left to do at the mall. Check again later.");
            System.out.println("Right path");
        } else {
            System.out.println("Wrong path");
            System.out.println("clothes " + shoppedClothes);
            System.out.println("phone " + shoppedPhone);
            System.out.println("food " + ateAtMall);
            System.out.println("hungry" + fullBelly);
            toMall();
        }
    }
    
    public static void checkSupermarketOptions() {
        if(supermarketChoiceCounter >= 2 && fullBelly == false) {
            choice2.setEnabled(false);
            mainTextArea.setText("Done the groceries. Not feeling very hungry either...");
        } else {
            toSupermarket();
        }
    }
}
