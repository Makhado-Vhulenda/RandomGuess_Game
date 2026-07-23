/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package randomguess.java;

/**
 *
 * @author Vhulenda
 * Student number: 25024691
 */

import javax.swing.JOptionPane;
        
public class RandomGuess {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // This is a JOptionPane which will ask the user to enter a number
        int num1 = Integer.parseInt(JOptionPane.showInputDialog(null,"Hello Player!!\n---Welcome to Guess Your Digit game---  \n How to play \n 1.You are entering a random number."
                + "\n 2.The computer will generate a random number. \n 3.Then afterwards you can compare them and see if it was correct. \n\n Enter a Random Number Between 1 and 10"));
        
        //This Display the random number and also show the user the number they entered
        JOptionPane.showMessageDialog(null,"The number is: " + (1 + (int) (Math.random() * 10)) + "\n Your guess was: " + num1);
        
    }
    
}
