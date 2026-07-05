package com.mycompany.yourclimateapp;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;

import java.awt.Container;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.awt.GridLayout;

public class Game1 {
    JFrame window;
    Container con;
    JPanel titleNamePanel, startButtonPanel, mainTextPanel, choiceButtonPanel, playerPanel;
    JLabel titleNameLabel, timeLabel, timeLabelNumber, scoreLabel, scoreLabelNumber;
    Font titleFont = new Font("Times New Roman", Font.PLAIN, 90);
    Font normalFont = new Font("Times New Roman", Font.PLAIN, 30);
    JButton startButton, choice1, choice2, choice3, choice4;
    JTextArea mainTextArea;
    
    int environmentalScore, timeCounter, mallChoiceCounter = 0;
    String position = "Home", destination, location = "Home", mealTime = "breakfast";
    boolean hungry = true, ateAtMall = false, ateAtHome = false, shoppedAtMall = false, goneOut = false;
    
    TitleScreenHandler tsHandler = new TitleScreenHandler();
    ChoiceHandler choiceHandler = new ChoiceHandler();
    
    public Game1() {
        window = new JFrame();
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(Color.black);
        window.setLayout(null);
        window.setVisible(true);
        con = window.getContentPane();
        
        titleNamePanel = new JPanel();
        titleNamePanel.setBounds(100, 100, 600, 150);
        titleNamePanel.setBackground(Color.black);
        titleNameLabel = new JLabel("HUMAN");
        titleNameLabel.setForeground(Color.white);
        titleNameLabel.setFont(titleFont);
        
        startButtonPanel = new JPanel();
        startButtonPanel.setBounds(300, 400, 200, 100);
        startButtonPanel.setBackground(Color.black);
        
        startButton = new JButton("START");
        startButton.setBackground(Color.black);
        startButton.setForeground(Color.white);
        startButton.setFont(normalFont);
        startButton.addActionListener(tsHandler);
        startButton.setFocusPainted(false);
        
        titleNamePanel.add(titleNameLabel);
        startButtonPanel.add(startButton);
        
        con.add(titleNamePanel);
        con.add(startButtonPanel);
    }
    
    public void createGameScreen() {
        titleNamePanel.setVisible(false);
        startButtonPanel.setVisible(false);
        
        mainTextPanel = new JPanel();
        mainTextPanel.setBounds(100, 100, 600, 250);
        mainTextPanel.setBackground(Color.black);
        con.add(mainTextPanel);
        
        mainTextArea = new JTextArea();
        mainTextArea.setBounds(100, 100, 600, 250);
        mainTextArea.setBackground(Color.black);
        mainTextArea.setForeground(Color.white);
        mainTextArea.setFont(normalFont);
        mainTextArea.setLineWrap(true);
        mainTextArea.setEditable(false); 
        mainTextPanel.add(mainTextArea);
        
        choiceButtonPanel = new JPanel();
        choiceButtonPanel.setBounds(250, 350, 300, 150);
        choiceButtonPanel.setBackground(Color.black);
        choiceButtonPanel.setLayout(new GridLayout(4, 1));
        con.add(choiceButtonPanel);
        
        choice1 = new JButton();
        choice1.setBackground(Color.black);
        choice1.setForeground(Color.white);
        choice1.setFont(normalFont);
        choice1.setFocusPainted(false);
        choice1.addActionListener(choiceHandler);
        choice1.setActionCommand("c1");
        choiceButtonPanel.add(choice1);
        
        choice2 = new JButton();
        choice2.setBackground(Color.black);
        choice2.setForeground(Color.white);
        choice2.setFont(normalFont);
        choice2.setFocusPainted(false);
        choice2.addActionListener(choiceHandler);
        choice2.setActionCommand("c2");
        choiceButtonPanel.add(choice2);
        
        choice3 = new JButton();
        choice3.setBackground(Color.black);
        choice3.setForeground(Color.white);
        choice3.setFont(normalFont);
        choice3.setFocusPainted(false);
        choice3.addActionListener(choiceHandler);
        choice3.setActionCommand("c3");
        choiceButtonPanel.add(choice3);
        
        choice4 = new JButton();
        choice4.setBackground(Color.black);
        choice4.setForeground(Color.white);
        choice4.setFont(normalFont);
        choice4.setFocusPainted(false);
        choice4.addActionListener(choiceHandler);
        choice4.setActionCommand("c4");
        choiceButtonPanel.add(choice4);
        
        playerPanel = new JPanel();
        playerPanel.setBounds(100, 15, 600, 50);
        playerPanel.setBackground(Color.black);
        playerPanel.setLayout(new GridLayout(1, 4));
        con.add(playerPanel);
        
        timeLabel = new JLabel("TIME:");
        timeLabel.setForeground(Color.white);
        timeLabel.setFont(normalFont);
        playerPanel.add(timeLabel);
        
        timeLabelNumber = new JLabel();
        timeLabelNumber.setForeground(Color.white);
        timeLabelNumber.setFont(normalFont);
        playerPanel.add(timeLabelNumber);
        
        scoreLabel = new JLabel("SCORE:");
        scoreLabel.setForeground(Color.white);
        scoreLabel.setFont(normalFont);
        playerPanel.add(scoreLabel);
        
        scoreLabelNumber = new JLabel();
        scoreLabelNumber.setForeground(Color.white);
        scoreLabelNumber.setFont(normalFont);
        playerPanel.add(scoreLabelNumber);
        
//        System.out.println(Integer.parseInt(energyLabelNumber.getText()));
        headerSetup();
    }

    public void headerSetup() {
        timeCounter = 8;
        timeLabelNumber.setText(timeCounter + " AM");
        environmentalScore = 0;
        scoreLabelNumber.setText("" + environmentalScore);
        
        start();
    }
    
    public void start() {
        if(!goneOut) {
            mainTextArea.setText("It's a brand new day! You have the day off so you're feeling energetic. What shall we do today?");
        } else {
            mainTextArea.setText("Back home again. You still have some energy left... what else can we do?");
        }
        
        choice1.setText("Head to the mall"); // 
        choice2.setText("Buy groceries"); // missing some meat. go to local market
        choice3.setText("Study climate change");
        choice4.setText("Make " + mealTime);
    }
    
    public void transport(String destination) {
        position = "to" + destination;
        this.destination = destination;
        mainTextArea.setText("How are you going there?");
        
        choice1.setText("Self-drive");
        choice2.setText("Public Transport");
        choice3.setText("Bicycle");
        choice4.setText("<");
    }
    
    public void updateScore() {
        scoreLabelNumber.setText("" + environmentalScore);
    }
    
    public void food() {
        mainTextArea.setText("You're starting to feel hungry... it's already time for " + mealTime + ".\nWhere do you feel like eating?");
        
        if(!location.equals("Home")) {
            switch(location) {
                case "Mall":
                    position = "hungryAtMall";
                    
                    choice1.setText("Domino's Pizza");
                    choice2.setText("Chipotle");
                    choice3.setText("McDonald's");
                    choice4.setText("Burger King");
                    break;
                
                case "Supermarket":
                    position = "hungryAtSupermarket";
                    
                    choice1.setText("");
                    choice2.setText("");
                    choice3.setText("");
                    choice4.setText("Go to the mall");
                    break;
            }
            
        } else {
            choice1.setText("");
            choice2.setText("");
            choice3.setText("");
            choice4.setText("");
        }
    }
    
    public void timePassed() {
        System.out.println("timePassed() running");
        timeCounter++;
        
        if(timeCounter == 12) {
            timeLabelNumber.setText(timeCounter + " PM");
            System.out.println("test1");
            timeCounter = 0;
        } else if(timeLabelNumber.getText().contains("AM")) {
            timeLabelNumber.setText(timeCounter + " AM");
            if(timeLabelNumber.getText().equals("11 AM")) {
                System.out.println("now its lunch");
                mealTime = "lunch";
            }
        } else if(timeLabelNumber.getText().contains("PM")) {
            timeLabelNumber.setText(timeCounter + " PM");
            if(timeCounter > 4) {
                System.out.println("now its dinner");
                mealTime = "dinner";
            }
        }
    }
    
    public void transportPollution(String transport) {
        switch(transport) {
            case "Self-drive":
                environmentalScore += 1;
                
                break;
            
            case "Public Transport":
                environmentalScore += 5;
                break;
                
            case "Bicycle":
                environmentalScore += 9;
                break;
        }
    }
    
    public void arrive(String destination) {
        System.out.println(destination);
        position = destination;
        location = destination;
        timePassed();
        
        if(destination.equals("Mall")) {
            if(ateAtMall) { choice1.setEnabled(false); }
            if(shoppedAtMall) { choice2.setEnabled(false); }
            
            if(mallChoiceCounter > 0) { 
                mainTextArea.setText("Not first time at mall!");
            } else {
                mainTextArea.setText("You've arrived at the mall.\nYour first action is to...");
            } 
            
            choice1.setText("Eat " + mealTime);
            choice2.setText("Shop for clothes");
            choice3.setText("test");
            choice4.setText("Go home");
        } else if(destination.equals("Supermarket")) {
            mainTextArea.setText("");
        }
    }
    
    public void enableAllButtons() {
        choice1.setEnabled(true);
        choice2.setEnabled(true);
        choice3.setEnabled(true);
        choice4.setEnabled(true);
    }

    public class TitleScreenHandler implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            createGameScreen();
        }
    }
    
    public class ChoiceHandler implements ActionListener {
        public void actionPerformed(ActionEvent event) {
            String userChoice = event.getActionCommand();
            
            switch(position) {
                case "Home":
                    switch(userChoice) {
                        case "c1": transport("Mall"); break;
                        case "c2": transport("Supermarket"); break;
                        case "c3": transport(""); break;
                        case "c4": break;
                    }
                    break;
                    
                case "Mall":
                    switch(userChoice) {
                        case "c1":
                            if(!hungry) {
                                mainTextArea.setText("You already ate " + mealTime + "! You're still full.");
                                choice1.setEnabled(false);
                            } else {
                                if(!ateAtMall) { enableAllButtons(); }
                                food();
                            }
                            break;
                            
                        case "c2":
                            if(!shoppedAtMall) { enableAllButtons(); }
                            break;
                        case "c3":
                            break;
                        case "c4":
                            if(mallChoiceCounter == 0) {
                                mainTextArea.setText("You just got here! It's way too early to go home\nright now. Go do something else.");
                                choice4.setEnabled(false);
                            } else {
                                enableAllButtons();
                                transport("Home");
                            }
                            break;
                            
                    }
                    break;
                
                case "hungryAtMall":
                    hungry = false;
                    switch(userChoice) {
                        case "c1":
                            environmentalScore += 1;
                            break;
                            
                        case "c2":
                            environmentalScore += 9;
                            break;
                            
                        case "c3":
                            environmentalScore += 5;
                            break;
                            
                        case "c4":
                            environmentalScore += 1;
                            break;
                    }
                    
                    mallChoiceCounter++;
                    updateScore();
                    ateAtMall = true;
                    arrive(destination);
                    break;
                    
                case "toMall":
                    switch(userChoice) {
                        case "c1":
                            transportPollution(choice1.getText());
                            arrive(destination);
                            break;
                            
                        case "c2": 
                            transportPollution(choice2.getText());  
                            arrive(destination);
                            break;
                            
                        case "c3": 
                            transportPollution(choice3.getText());
                            arrive(destination);
                            break;
                            
                        case "c4": 
                            transportPollution(choice4.getText()); 
                            start();
                            break;
                    }
                    goneOut = true;
                    updateScore();
                    break;
                
                case "toSupermarket":
                    switch(userChoice) {
                        case "c1": 
                            transportPollution(choice1.getText());
                            arrive(destination);
                            break;
                            
                        case "c2": 
                            transportPollution(choice2.getText());  
                            arrive(destination);
                            break;
                            
                        case "c3": 
                            transportPollution(choice3.getText());
                            arrive(destination);
                            break;
                            
                        case "c4": 
                            transportPollution(choice4.getText()); 
                            start();
                            break;
                    }
                    goneOut = true;
                    updateScore();
                    break;
                    
                case "toHome":
                    System.out.println(destination);
                    switch(userChoice) {
                        case "c1":
                            start();
                            break;
                        
                        case "c2":
                            System.out.println("clicked2");
                            break;
                            
                        case "c4":
                            arrive(location);
                            break;
                            
                    }
            }
        }
    }
    
    
}
