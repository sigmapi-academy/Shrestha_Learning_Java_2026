package MyArrays;
import java.util.*;


/**
 * Write a description of class ArrayDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDemo
{
    public static void storeRandomValues(int A[]){
        Random r = new Random();
        int Q;
        for(Q = 0; Q < A.length; Q++){
            A[Q] = r.nextInt(10, 100);
        }
        
    }
    
    public static void printRandomValues(int A[], String msg){
        System.out.print("\n"+msg+"\n[");
        StringBuffer sb = new StringBuffer(); //hw study regarding StringBuffer class
        for(int var : A){
            sb.append(var);
            sb.append(", "); //process the var
        }
        sb.delete(sb.lastIndexOf(","), sb.length());
        System.out.print(sb + "]\n");
    }
    
    public static void main(String[] args){
        System.out.print("\f");
        Scanner sc = new Scanner(System.in);
        int[] A, B, C; //here all the variables has attain array property.
        int Q; 
        System.out.print("\nEnter number of elements you want to store in A[]: ");
        A = new int[sc.nextInt()]; //Allocating the memory for the array at runtime.
        System.out.print("\nEnter number of elements you want to store in B[]: ");
        B = new int[sc.nextInt()]; //Allocating the memory for the array at runtime.
        System.out.print("\nEnter number of elements you want to store in C[]: ");
        C = new int[sc.nextInt()]; //Allocating the memory for the array at runtime.
        
        storeRandomValues(A);
        storeRandomValues(B);
        storeRandomValues(C);
        //printing values of A[]
        printRandomValues(A, "A[]: ");
        //printing values of B[]
        printRandomValues(B, "B[]: ");     
        //printing values of C[]
        printRandomValues(C, "C[]: ");
    }
}