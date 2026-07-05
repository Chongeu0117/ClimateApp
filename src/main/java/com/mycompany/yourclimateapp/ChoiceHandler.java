package com.mycompany.yourclimateapp;

import javax.swing.JButton;
import static com.mycompany.yourclimateapp.Game.*;
import static com.mycompany.yourclimateapp.Mall.*;
import static com.mycompany.yourclimateapp.Supermarket.*;
import static com.mycompany.yourclimateapp.Transport.*;
import static com.mycompany.yourclimateapp.Score.*;
import static com.mycompany.yourclimateapp.Home.*;
import static com.mycompany.yourclimateapp.Food.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChoiceHandler implements ActionListener {
    public void actionPerformed(ActionEvent event) {
        String userChoice = event.getActionCommand();

        switch(position) {
            case "arriveHome":
                switch(userChoice) {
                    case "c1":
                        checkMallOptions(position);
                        break;
                    case "c2":
                        checkSupermarketOptions();
                        break;
//                    case "c3": study(); break;
                    case "c4":
                        break;
                }
                break;
            
            case "toMall":
                switch(userChoice) {
                    case "c1":
                        transportScore(position, choice1.getText());
                        arriveMall();
                        break;
                    case "c2": 
                        transportScore(position, choice2.getText());  
                        arriveMall();
                        break;
                    case "c3": 
                        transportScore(position, choice3.getText());
                        arriveMall();
                        break;
                    case "c4":
                        arriveHome();
                        break;
                }
                break;

            case "arriveMall":
                if(mallScreenCounter != 0) { timePassed(); }
                switch(userChoice) {
                    case "c1":
                        resetButton(ateAtMall, choice1);
                        eatMall();
                        break;
                    case "c2":
                        resetButton(shoppedClothes, choice2);
                        shopClothes();
                        break;
                    case "c3":
                        resetButton(shoppedPhone, choice3);
                        shopPhone();
                        break;
                    case "c4":
                        if(mallChoiceCounter == 0) {
                            mainTextArea.setText("You just got here! It's way too early to go home\nright now. Go do something else.");
                            choice4.setEnabled(false);
                        } else {
                            enableAllButtons();
                            toHome();
                        }
                        break;
                }
                break;

            case "foodMall":
                switch(userChoice) {
                    case "c1":
//                        environmentalScore += 1;
//                        goodMeal("Mall");
                        foodScore(position, choice1.getText());
                        break;
                    case "c2":
//                        environmentalScore += 9;
//                        goodMeal("Mall");
                        foodScore(position, choice2.getText());
                        break;
                    case "c3":
//                        environmentalScore += 5;
//                        goodMeal("Mall");
                        foodScore(position, choice3.getText());
                        break;
                    case "c4":
                        arriveMall();
                        break;
                }
                updateScore();
                break;

            case "toSupermarket":
                switch(userChoice) {
                    case "c1": 
                        transportScore(position, choice1.getText());
                        break;
                    case "c2": 
                        transportScore(position, choice2.getText());
                        break;
                    case "c3": 
                        transportScore(position, choice3.getText());
                        break;
                    case "c4":
                        arriveHome();
                        break;
                }
                break;
            
            case "arriveSupermarket":
                switch(userChoice) {
                    case "c1":
                        buyTomato();
                        break;
                    case "c2":
                        foodSupermarket();
                        break;
                    case "c3":
                        if(supermarketChoiceCounter == 0) {
                            mainTextArea.setText("You just got here! It's way too early to go home\nright now >:( Go do something else.");
                            choice3.setEnabled(false);
                        } else {
                            enableAllButtons();
                            toHome();
                        }
                        break;
                }
                break;
                
            case "foodSupermarket":
                switch(userChoice) {
                    case "c1":
                        foodScore(position, choice1.getText());
                        break;
                    case "c2":
                        foodScore(position, choice2.getText());
                        break;
                    case "c3":
                        foodScore(position, choice3.getText());
                        break;
                    case "c4":
                        checkMallOptions(position);
                        break;
                }
                break;
                
            case "toHome":
                switch(userChoice) {
                    case "c1":
                        arriveHome();
                        break;
                    case "c2":
                        arriveHome();
                        break;
                    case "c3":
                        arriveHome();
                        break;
                    case "c4":
                        arriveMall();
                        break;
                }
                break;

            case "goodMealMall":
                switch(userChoice) {
                    case "c1":
                        arriveMall();
                }
                break;
                
            case "clothesChoice":
                switch(userChoice) {
                    case "c1":
                        clothesScore(choice1.getText());
                        break;                        
                    case "c2":
                        clothesScore(choice2.getText());
                        break;                        
                    case "c3":
                        clothesScore(choice3.getText());
                        break;                        
                    case "c4":
                        arriveMall();
                        break;
                }
                break;
            
            case "choseClothes":
                switch(userChoice) {
                    case "c1":
                        arriveMall();
                        break;
                }
                break;
            
            case "phoneChoice":
                switch(userChoice) {
                    case "c1":
                        phoneScore(choice1.getText());
                        break;                        
                    case "c2":
                        phoneScore(choice2.getText());
                        break;                        
                    case "c3":
                        phoneScore(choice3.getText());
                        break;
                    case "c4":
                        arriveMall();
                        break;
                }
                break;
                
            case "chosePhone":
                switch(userChoice) {
                    case "c1":
                        arriveMall();
                        break;
                }
                break;
        }
        updateScore();
    }
        
    public static void resetButton(boolean check, JButton buttonChoice) {
        if(check) {
            buttonChoice.setEnabled(false);
        } else {
            buttonChoice.setEnabled(true);
        }
    }
}
