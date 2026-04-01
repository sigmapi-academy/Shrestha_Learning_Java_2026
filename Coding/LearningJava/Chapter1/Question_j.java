package Chapter1;
import java.util.*;

/**
 * Write a description of class Question_j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_j
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N;
        System.out.print("\fEnter number of terms: ");
        N = sc.nextInt();
        printSeriesWithSum(N, 1, 1, 0);
    }

    public static void printSeriesWithSum(int n, int start, int sign,
    double sum){
        int numer = start*2;
        double deno = start*2+1;
        if(start < n){
            if(start % 2 != 0){
                System.out.print(numer+"/"+(int)deno+" - ");
            }
            else{
                System.out.print(numer+"/"+(int)deno+" + ");
            }
            sum += (numer/deno)*sign;
            printSeriesWithSum(n, start+1, sign*-1, sum);
        }
        else{
            sum += (numer/deno)*sign;
            System.out.print(numer+"/"+(int)deno+" = "+
                String.format("%.2f",sum));
        }
    }
}