package FunctionsInJava;
import java.util.*;


/**
 * Write a description of class Test here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Test
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        /*int num;
        System.out.print("\fEnter any integer value: ");
        num = sc.nextInt();
        FunctionExample1 obj1 = new FunctionExample1();
        boolean isp = obj1.isPrime(num);
        if(isp){
            System.out.print("\nPrime Number.");
        }
        else{
            System.out.print("\nNot a prime Number.");
        }
        */
        int x;
        double y, res;
        System.out.print("\fEnter integer value: ");
        x = sc.nextInt();
        System.out.print("\nEnter any double value: ");
        y = sc.nextDouble();
        res = OverloadingDemo.sum(x, y);
        System.out.print("\nSum = " + res);
        int a, b;
        System.out.print("\nEnter integer value: ");
        a = sc.nextInt();
        System.out.print("\nEnter integer value: ");
        b = sc.nextInt();
        res = OverloadingDemo.sum(a, b);
        System.out.print("\nSum = " + res);
    }
}