

package com.mycompany.icetask1;
//Allows the program to use JOptionPane class
import javax.swing.JOptionPane;

public class IceTask1 {

    public static void main(String[] args) {
        //gui input 
       
        
        String name = JOptionPane.showInputDialog(null, "Enter your full name:");
        
        String STnumber = JOptionPane.showInputDialog(null, "Please enter your ST Number:");
        
       String Item = JOptionPane.showInputDialog(null, "What would you like to order");
        
        String Order = JOptionPane.showInputDialog(null, "How many burgers would you like");
        
        
       
       int Quantity = Integer.parseInt(Order);
       double Total = Quantity * 45.5;
      
         
    
    
     
    //gui output
     JOptionPane.showMessageDialog(null,
            "Customer: " + name +
            "\nSTnumber: " + STnumber +
                 "\n Item Ordered: " + Item + 
                 "\n Quantity: " + Order +
                    "\n Price Per Item: 45.50 "
             + "/n Subtotal: " + Total
             
                    ,
            
            "     ----------CAMPUS QUICKSERVE------- ",
            
             
     JOptionPane.PLAIN_MESSAGE
     );
     System.exit(0);
}  
}
    
    
    
    

        
