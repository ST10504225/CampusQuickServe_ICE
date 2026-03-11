

package com.mycompany.icetask1;
//Allows the program to use JOptionPane class
import javax.swing.JOptionPane;

public class IceTask1 {

    public static void main(String[] args) {
        
        String name = JOptionPane.showInputDialog(null, "Enter your full name:");
        
        String STnumber = JOptionPane.showInputDialog(null, "Please enter your ST Number:");

        
        
    
    
     
    
     JOptionPane.showMessageDialog(null,
            "Name: " + name +
            "\nSTnumber: " + STnumber , "ORDER",
             
     JOptionPane.PLAIN_MESSAGE
     );
     System.exit(0);
}  
}
    
    
    
    

        
