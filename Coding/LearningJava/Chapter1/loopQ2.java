package Chapter1;
import java.util.*;

/**
 * Write a description of class q here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class loopQ2
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int pos=0 , neg=0 , n=10 , d;
        String posNum = "", negNum = "";
        System.out.print("\f");
        for(;n>0;n--){
            System.out.print("Enter any number :" ); 
            d=sc.nextInt();
            if(d>=0){
                pos++;
                posNum += d+" ";    //Concatenation
            }
            else if(d<0){
                neg++;
                negNum += d + " "; //Concatenation 
            }
        }
        System.out.print("\nPositive numbers: " + posNum);
        System.out.print("\nCount of positive numbers: " + pos);
        System.out.print("\nNegative numbers: " +negNum);
        System.out.print("\nCount of negative numbers: " + neg);
    }
}