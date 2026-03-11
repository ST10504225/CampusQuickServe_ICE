

package com.mycompany.icetask1;
//Allows the program to use JOptionPane class
import javax.swing.JOptionPane;

public class IceTask1 {
    
    public static final double VAT = 0.15;

    public static void main(String[] args) {
        //gui input 
       
        String name = JOptionPane.showInputDialog(null, "Enter your full name:");
        
        String STnumber = JOptionPane.showInputDialog(null, "Please enter your ST Number:");
        
       String Item = JOptionPane.showInputDialog(null, "What would you like to order");
        
        String Order = JOptionPane.showInputDialog(null, "How many burgers would you like");
        
        
       //calculates the quantity of burgers total price 
       int Quantity = Integer.parseInt(Order);
       double Total = Quantity * 45.5;
      //calculates the vat amount
       double VatAmount = Quantity * 45.5 * VAT; 
    //adds vat and subtotal together
       double AfterTax = VatAmount + Total;
    
     
    //gui output
     JOptionPane.showMessageDialog(null,
            "Customer: " + name +
            "\nSTnumber: \n" + STnumber + 
                 "\n Item Ordered: " + Item + 
                 "\n Quantity: " + Order +
                    "\n Price Per Item: 45.50 "
             + "\n Subtotal: " + Total
             + "\n VAT (15%):  "  + VatAmount +
                    "\n Total: " + AfterTax + "\n Thank you for your order!\n------------------------"
             
                    ,
            
            "     ----------CAMPUS QUICKSERVE------- ",
            
            
           //idk what this do  
     JOptionPane.PLAIN_MESSAGE
     );
     System.exit(0);
}  
}
    
    
    
    

        
