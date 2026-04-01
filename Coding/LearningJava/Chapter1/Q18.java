package Chapter1;
import java.util.*;

/**
 * Write a description of class Q18 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q18
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("\f");
        char ch;
        double discountPer = 0, discount, price=0, finalAmount;
        System.out.print("Press 'L or l' for Laptop");
        System.out.print("\nPress 'D or d' for Desktop\n");
        ch = sc.next().charAt(0);
        switch(ch){
            case 'L':
            case 'l':
                System.out.print("\nEnter the price of Laptop: ");
                price = sc.nextDouble();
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
                System.out.print("\nEnter the price of Desktop: ");
                price = sc.nextDouble();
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
                System.out.print("\nWrong choice!");
                return; //exit from main
        }

        System.out.print("Enter the customer name: ");
        sc.nextLine();
        String name = sc.nextLine();

        discount = price * discountPer;
        finalAmount = price - discount;

        System.out.print("\n----------------Bill----------------");
        System.out.print("\nCustomer name: " + name);
        System.out.printf("\nPrice: \u20b9%.2f", price);   
        System.out.printf("\nDiscount (%d%%): \u20b9%.2f",(int)(discountPer*100),
            discount);
        System.out.print("\n------------------------------------");
        System.out.printf("\nFinal amount: \u20b9%.2f",finalAmount);
        System.out.print("\n------------------------------------");
    }
}