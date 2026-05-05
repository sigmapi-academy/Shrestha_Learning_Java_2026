package ClassAndObjects;


/**
 * Write a description of class Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employee
{
    //Fields
    private int empID;
    private float salary;
    
    //behaviors
    public void setData(int eid, float sal){
        empID = eid;
        salary = sal;
    }
    
    public int getEmpID(){
        return empID;
    }
    
    public float getSalary(){
        return salary;
    }
}