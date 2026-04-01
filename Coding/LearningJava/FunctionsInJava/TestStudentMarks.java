package FunctionsInJava;


/**
 * Write a description of class TestStudentMarks here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TestStudentMarks
{
    public static void main(String[] args){
        StudentMarks sm = new StudentMarks();
        System.out.print("\f");
        sm.displayMarks(1, "Satyen", 85, 90, 88);
        sm.displayMarks(2, "John", 90, 88);
        sm.displayMarks(3, "Emy", 90, 88, 77, 81);
    }
}