package FunctionsInJava;


/**
 * Write a description of class VariableNumberAguments here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VariableNumberAguments
{
    //Variable argument function
    public int sum(int...x){
        int S = 0;
        for(int n : x){
            S += n;
        }
        return  S;
    }
}