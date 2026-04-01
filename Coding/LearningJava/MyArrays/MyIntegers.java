package MyArrays;
import java.util.*;

/**
 * Write a description of class MyIntegers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MyIntegers
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int rows, columns;
        System.out.print("\fEnter number of rows: ");
        rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        columns = sc.nextInt();
        //declaring and allocating memory for the array
        int[][] arr = new int[rows][columns];

        //user input, in rowwise fashion
        for(rows = 0; rows < arr.length; rows++){
            for(columns = 0; columns < arr[rows].length; columns++){
                System.out.print("Enter int value in ["+rows+"]["+columns+"]: ");
                arr[rows][columns] = sc.nextInt();
            }
        }
        String msg = "arr[][] in rowwise:";
        //displaying the array
        System.out.print("\n" +msg + "\n");
        for(rows = 0; rows < arr.length; rows++){
            for(columns = 0; columns < arr[rows].length; columns++){
                System.out.print("\t"+arr[rows][columns]);
            }
            System.out.print("\n");
        }

        msg = "arr[][] in columnwise:";
        //displaying the array
        System.out.print("\n" +msg + "\n");
        for(columns = 0; columns < arr[0].length; columns++){
            for(rows = 0; rows < arr.length; rows++){
                System.out.print("\t"+arr[rows][columns]);
            }
            System.out.print("\n");
        }

    }
}