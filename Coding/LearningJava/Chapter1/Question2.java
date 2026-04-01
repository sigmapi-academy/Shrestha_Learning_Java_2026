package Chapter1;
import java.util.Scanner;

/**
 * Write a description of class q here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Question2
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first angle : ");
        int s1=sc.nextInt();
        System.out.print("Enter the second angle :");
        int s2=sc.nextInt();
        System.out.print("Enter the third angle :");
        int s3=sc.nextInt();
        if(s1+s2+s3==180 && s1>0 && s2>0 && s3>0){
            if(s1==90 || s2==90 || s3==90){
                System.out.print("Right-angled Triangle");
            } else if(s1<90 && s2<90 && s3<90){
                System.out.print("Acute-angled Triangle");
            }
        }else if((s1>90 && s1<180)|| (s2>90 && s2<180) || (s3>90 && s3<180)){
            System.out.print("Obtuse-angled Tringle");
        }
        else{
            System.out.print("A triangle is not possible ");

        }
    }
}