package MyArrays;
import java.util.*;


/**
 * Write a description of class MatrixOperation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MatrixOperation
{
    public static void input(int[][] A, String msg, Scanner sc){
        //user input, in rowwise fashion
        int rows = A.length, columns = A[0].length;
        System.out.print("\n"+msg+"\n");
        for(rows = 0; rows < A.length; rows++){
            for(columns = 0; columns < A[rows].length; columns++){
                System.out.print("Enter int value in ["+rows+"]["+columns+"]: ");
                A[rows][columns] = sc.nextInt();
            }
        }
    }
    
    public static void print2DArray(int[][] A, String msg){
        int rows = A.length, columns = A[0].length;
        System.out.print("\n" +msg + "\n");
        for(rows = 0; rows < A.length; rows++){
            for(columns = 0; columns < A[rows].length; columns++){
                System.out.print("\t"+A[rows][columns]);
            }
            System.out.print("\n");
        }
    }
    
    public static void findSumOfEachRowAndColumn(int[][] A, int[] sumR, int[] sumC){
        int rows = A.length, columns = A[0].length;
        for(rows = 0; rows < A.length; rows++){
            for(columns = 0; columns < A[rows].length; columns++){
                sumR[rows] += A[rows][columns];
            }
        }
        
        for(columns = 0; columns < A[0].length; columns++){
            for(rows = 0; rows < A.length; rows++){
                sumC[columns] += A[rows][columns];
            }
        }
    }
    
    public static void print1DArray(int[] A, String msg){
        int i;
        System.out.print("\n" + msg + "\n[");
        for(i = 0; i < A.length - 1; i++){
            System.out.print(A[i]+", ");
        }
        System.out.print(A[i]+"]\n");
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("\f");
        int rows, columns, A[][], sumOfRow[], sumOfColumns[]; //declaration of variables and array
        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        columns = sc.nextInt();
        A = new int[rows][columns]; //allocating memory during runtime
        sumOfRow = new int[rows];
        sumOfColumns = new int[columns];
        input(A, "Input values in A[][]:", sc);
        print2DArray(A, "A[][]: ");
        findSumOfEachRowAndColumn(A, sumOfRow, sumOfColumns);
        print1DArray(sumOfRow, "Sum of each row of A[][]: ");
        print1DArray(sumOfColumns, "Sum of each columns of A[][]: ");
    }
}
