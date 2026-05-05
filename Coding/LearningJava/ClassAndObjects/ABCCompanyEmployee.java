package ClassAndObjects;
import java.util.*;

/**
 * Write a description of class ABCCompanyEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ABCCompanyEmployee
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int eid;
        float sal;
        System.out.print("\fEnter employee-ID: ");
        eid = sc.nextInt();
        System.out.print("Enter salary: ");
        sal = sc.nextFloat();

        Employee e1 = new Employee();
        e1.setData(eid, sal);
        System.out.print("\neid = " + e1.getEmpID()+
            "\nsalary = " + e1.getSalary());
    }
}