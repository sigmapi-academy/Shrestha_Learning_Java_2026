package ClassAndObjects;

/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    int mobileNumber;
    String name;
    //parameterized constructor
    public Person(int mnum, String nm){
        mobileNumber = mnum;
        name = nm;
    }

    public void setMobileNumber(int mnum){
        mobileNumber = mnum;
    }

    public void setName(String nm){
        name = nm;
    }
}