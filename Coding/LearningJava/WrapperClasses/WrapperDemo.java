package WrapperClasses;
import java.util.*;


/**
 * Write a description of class WrapperDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WrapperDemo
{
    public static void main(String[] args) throws java.io.IOException {
        int a = 10, b = 20;
        System.out.print("\f");
        //autoboxing
        Integer obj1 = a;
        Integer obj2 = b;
        
        //Using wrapper methods
        int sum = obj1.intValue() + obj2.intValue();
        System.out.print("\nSum: " + sum);
        
        Scanner sc = new Scanner(System.in);
        
        char c;
        System.out.print("\nEnter any char value: ");
        //c = sc.next().charAt(0);
        c = (char)System.in.read();
        String vowel = "aeiouAEIOU";
        if(Character.isAlphabetic(c)){
            System.out.print("\n" + c +" is an alphabet." );
            if(Character.isLowerCase(c)){
                System.out.print("\n" + c + " is lower case alphabet.");
            }
            else{
                System.out.print("\n" + c + " is upper case alphabet.");
            }
            if(vowel.indexOf(c) > -1){
                System.out.print("\n" + c + " is a vowel");
            }
            else{
                System.out.print("\n" + c + " is a consonant");
            }
        }
        else if(Character.isDigit(c)){
            System.out.print("\n" + c + " is a digit.");
        }
        else if(Character.isWhitespace(c)){
            System.out.print("\n is a whitespace character");
        }
        else{
            System.out.print("\n" + c + " is other character");
        }
        
        
    }
}