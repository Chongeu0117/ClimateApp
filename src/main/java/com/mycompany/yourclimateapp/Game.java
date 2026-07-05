package com.mycompany.yourclimateapp;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;

import java.awt.Container;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game {
    public static JFrame window;
    public static Container con;
    public static JPanel titleNamePanel, startButtonPanel, exitButtonPanel, mainTextPanel, choiceButtonPanel, playerPanel;
    public static JLabel titleNameLabel, timeLabel, timeLabelNumber, scoreLabel, scoreLabelNumber;
    public static JButton startButton, exitButton, choice1, choice2, choice3, choice4;
    public static JTextArea mainTextArea;
    
    public static Font titleFont = new Font("Times New Roman", Font.PLAIN, 90);
    public static Font normalFont = new Font("Times New Roman", Font.PLAIN, 30);
    public static Font exitFont = new Font("Times New Roman", Font.PLAIN, 10);
    
    public static int environmentalScore, timeCounter, mallScreenCounter = 0, mallChoiceCounter = 0, supermarketScreenCounter = 0, supermarketChoiceCounter = 0;
    public static String position = "Home", /*destination,*/ mealTime = "breakfast";
    public static boolean goneOut = false, fullBelly = false, ateAtHome = false, ateAtMall = false, ateAtSupermarket = false, shoppedClothes = false, shoppedPhone = false, boughtGrocery = false;
    
    public static TitleScreenHandler tsHandler = new TitleScreenHandler();
    public static ChoiceHandler choiceHandler = new ChoiceHandler();
    
    public Game() {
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
        titleNameLabel = new JLabel("ONE  DAY");
        titleNameLabel.setForeground(Color.white);
        titleNameLabel.setFont(titleFont);
        
        startButtonPanel = new JPanel();
        startButtonPanel.setBounds(300, 375, 200, 50);
        startButtonPanel.setBackground(Color.black);
        
        startButton = new JButton("START");
        startButton.setBackground(Color.black);
        startButton.setForeground(Color.white);
        startButton.setFont(normalFont);
        startButton.addActionListener(tsHandler);
        startButton.setActionCommand("start");
        startButton.setFocusPainted(false);
        
        exitButtonPanel = new JPanel();
        exitButtonPanel.setBounds(725, 15, 40, 50);
        exitButtonPanel.setBackground(Color.black);
        
        exitButton = new JButton("EXIT");
        exitButton.setBackground(Color.black);
        exitButton.setForeground(Color.white);
        exitButton.setFont(exitFont);
        exitButton.addActionListener(tsHandler);
        exitButton.setActionCommand("exit");
        exitButton.setFocusPainted(false);
        
        titleNamePanel.add(titleNameLabel);
        startButtonPanel.add(startButton);
        exitButtonPanel.add(exitButton);
        
        con.add(titleNamePanel);
        con.add(startButtonPanel);
        con.add(exitButtonPanel);
        
       
    }
    
    public static void createGameScreen() {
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
    
    public static void headerSetup() {
        timeCounter = 8;
        timeLabelNumber.setText(timeCounter + " AM");
        environmentalScore = 0;
        scoreLabelNumber.setText("" + environmentalScore);
        
        Home.arriveHome();
    }
    
    public static void timePassed() {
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
                fullBelly = true;
                mealTime = "lunch";
            }
        } else if(timeLabelNumber.getText().contains("PM")) {
            timeLabelNumber.setText(timeCounter + " PM");
            if(timeCounter > 4) {
                System.out.println("now its dinner");
                fullBelly = true;
                mealTime = "dinner";
            }
        }
    }
    
    public static void enableAllButtons() {
        choice1.setEnabled(true);
        choice2.setEnabled(true);
        choice3.setEnabled(true);
        choice4.setEnabled(true);
    }

    void pack() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setLocationRelativeTo(Object object) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void dispose() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
        
}

