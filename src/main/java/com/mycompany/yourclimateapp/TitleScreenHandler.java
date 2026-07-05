package com.mycompany.yourclimateapp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TitleScreenHandler implements ActionListener {
    public void actionPerformed(ActionEvent event) {
        String userChoice = event.getActionCommand();
        
        switch(userChoice) {
            case "start":
                Game.createGameScreen();
                break;
            case "exit":
                exitButtonActionPerformed(event);
                break;
        }
    }
    
    public static void exitButtonActionPerformed(java.awt.event.ActionEvent evt) {                                            
        // TODO add your handling code here:
//        UserInterface UI = new UserInterface();
//       
//        UI.setVisible(true);
//       
//        UI.pack();
//        
//        UI.setLocationRelativeTo(null);
        
       Game.window.dispose();
    }   
}