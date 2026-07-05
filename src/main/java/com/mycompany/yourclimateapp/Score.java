package com.mycompany.yourclimateapp;

import static com.mycompany.yourclimateapp.Game.*;
import static com.mycompany.yourclimateapp.Mall.*;
import static com.mycompany.yourclimateapp.Supermarket.arriveSupermarket;
import static com.mycompany.yourclimateapp.Home.arriveHome;
import static com.mycompany.yourclimateapp.Food.goodMeal;

public class Score {
    public static void updateScore() {
        scoreLabelNumber.setText("" + environmentalScore);
    }
    
    public static void transportScore(String position, String transport) {
        switch(transport) {
            case "Self-drive":
                environmentalScore += 1;
                System.out.println("Test 1");
                break;
            case "Public Transport":
                environmentalScore += 5;
                break;                
            case "Bicycle":
                environmentalScore += 9;
                break;
        }
        System.out.println(choice1.getText());
        System.out.println(choice2.getText());
        System.out.println(choice3.getText());
        System.out.println("Test 2");
        System.out.println(transport);
        
        switch(position) {
            case "toMall":
                arriveMall();
                break;
            case "toSupermarket":
                arriveSupermarket();
                break;
            case "toHome":
                arriveHome();
                break;
        }
    }
    
    public static void foodScore(String position, String food) {
        switch(position) {
            case "foodMall":
                switch(food) {
                    case "Domino's":
                        environmentalScore += 1;
                        break;
                    case "Chipotle":
                        environmentalScore += 9;
                        break;
                    case "McDonald's":
                        environmentalScore += 5;
                        break;
                }
                mallChoiceCounter++;
                ateAtMall = true;
                goodMeal("Mall");
                break;
            case "foodSupermarket":
                switch(food) {
                    case "food1supermarket":
                        break;
                    case "a":
                        break;
                }
                supermarketChoiceCounter++;
                ateAtSupermarket = true;
                goodMeal("Supermarket");
                break;
        }
    }
    
    public static void clothesScore(String brand) {
        switch(brand) {
            case "H&M":
                environmentalScore += 5;
                break;
            case "Nike":
                environmentalScore += 9;
                break;
            case "Prada":
                environmentalScore += 1;
                break;
        }
        choseClothes();
    }
    
    public static void phoneScore(String model) {
        switch(model) {
            case "iPhone 10":
                environmentalScore += 9;
                break;
            case "iPhone 13 PRO MAX":
                environmentalScore += 5;
                break;
            case "iPhone 15":
                environmentalScore += 1;
                break;
        }
        chosePhone();
    }
}
