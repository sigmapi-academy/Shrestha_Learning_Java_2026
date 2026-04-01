package FunctionsInJava;


/**
 * Write a description of class StudentMarks here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentMarks
{
    public void displayMarks(int rollNum, String name, int...marks){
        System.out.print("\nRoll number: " + rollNum);
        System.out.print("\nName: " + name);
        int t = 0;
        for(int m : marks){
            System.out.print("\n" + m);
            t += m;
        }
        System.out.print("\n-------");
        System.out.print("\nTotal marks: " + t);        
        System.out.print("\n-------\n");
    }
}