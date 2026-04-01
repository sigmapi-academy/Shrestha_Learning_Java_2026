package Chapter1;
import javax.swing.*;

/**
 * Write a description of class Q18Alternative here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q18Alternative
{
    public static void main(String args[]){
        double discountPer = 0, discount, price=0, finalAmount;
        String _message_ = "Press 'L or l' for Laptop"+
            "\nPress 'D or d' for Desktop\n";
        String ch = JOptionPane.showInputDialog(null, _message_, 
                "Enter your choice", JOptionPane.OK_CANCEL_OPTION);
        switch(ch.charAt(0)){
            case 'L':
            case 'l':
                _message_ = "Enter the price of Laptop: ";
                price = Double.parseDouble(JOptionPane.showInputDialog(null, _message_, 
                        "Input", JOptionPane.OK_CANCEL_OPTION));
                if(price <= 25000){
                    discountPer = 0;
                }
                if(price <= 50000){
                    discountPer = 0.05;
                }
                else if(price <= 100000){
                    discountPer = 0.07;
                }
                else{
                    discountPer = 0.1;
                }
                break;
            case 'D':
            case 'd':
                _message_ = "Enter the price of Desktop: ";
                price = Double.parseDouble(JOptionPane.showInputDialog(null, _message_, 
                        "Input", JOptionPane.OK_CANCEL_OPTION));
                if(price <= 25000){
                    discountPer = 0.05;
                }
                if(price <= 50000){
                    discountPer = 0.075;
                }
                else if(price <= 100000){
                    discountPer = 0.1;
                }
                else{
                    discountPer = 0.15;
                }
                break;
            default:
                _message_ = "Wrong choice!";
                JOptionPane.showMessageDialog(null, _message_, 
                    "Wrong input", JOptionPane.ERROR_MESSAGE);
                return; //exit from main
        }

        _message_ = "Enter the customer name: ";
        String name= JOptionPane.showInputDialog(null, _message_, 
                "Input", JOptionPane.OK_CANCEL_OPTION);
        discount = price * discountPer;
        finalAmount = price - discount;

        String output = "\n----------------Bill----------------"+
            "\nCustomer name: " + name +
            "\nPrice: \u20b9"+String.format("%.2f", price)+   
            "\nDiscount"+String.format("(%d%%): \u20b9%.2f",(int)(discountPer*100),
                discount)+"\n------------------------------------"+
            "\nFinal amount: "+String.format("\u20b9%.2f",finalAmount)+
            "\n------------------------------------";

        JOptionPane.showMessageDialog(null, output, "Bill", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}
