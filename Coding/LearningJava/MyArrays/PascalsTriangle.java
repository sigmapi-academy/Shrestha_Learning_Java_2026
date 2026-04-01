package MyArrays;
import java.util.*;


/**
 * Write a description of class PascalsTriangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PascalsTriangle
{
    /**
     * @param n is number of rows
     */
    public void pascalsTriangle(int n){
        int[][] A = new int[n][];
        int i, j;
        A[0] = new int[1];
        A[0][0] = 1; //element for the first row.
        for(i = 1; i < n ;i++){
            A[i] = new int[i+1]; 
            A[i][0] = 1;//starting element
            for(j = 1; j < i; j++){
                A[i][j] = A[i-1][j-1] + A[i-1][j];
            }
            A[i][j] = 1; //ending element
        }
        
        //print the A[][]
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter number of rows: ");
        int r = sc.nextInt();
        new PascalsTriangle().pascalsTriangle(r);
    }
}