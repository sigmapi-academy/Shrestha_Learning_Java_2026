package FunctionsInJava;

/**
 * Write a description of class TestVariableNumberArgument here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TestVariableNumberArguments
{
    public static void main(String args[]){
        VariableNumberAguments vna = new VariableNumberAguments();

        System.out.print("\fsum(2, 3): " + vna.sum(2, 3));
        System.out.print("\nsum(2, 3, 4): " + vna.sum(2, 3, 4));
        System.out.print("\nsum(2, 3, 4, 10, 12): " + vna.sum(2, 3, 4, 10, 12));
        System.out.print("\nsum(2, 3, 4, 5, 7, 9, 10, -7): " + vna.sum(2, 3, 4, 5, 7, 9, 10, -7));
        int arr[] = {7, 3, 2, 4, 1};
        System.out.print("\nsum(" + java.util.Arrays.toString(arr) + "): "+
            vna.sum(arr));
    }
}