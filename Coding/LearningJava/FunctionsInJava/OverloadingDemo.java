package FunctionsInJava;


/**
 * Write a description of class OverloadingDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OverloadingDemo
{
    public static int sum(int x, int y){
        return x + y;
    }
    
    public static float sum(int x, float y){
        return x + y;
    }
    
    public static float sum(float x, float y){
        System.out.print("\nfloat sum(...) is called.");
        return x + y;
    }
    
    public static double sum(double x, double y){
        System.out.print("\ndouble sum(...) is called.");
        return x + y;
    }
    //here number of parameters is different
    public static int sum(int x, int y, int z){ 
        return x + y + z;
    }
}