package FunctionsInJava;


/**
 * Write a description of class FunctionExample1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FunctionExample1
{
    public boolean isPrime(int n){
        //condition satisfy means n is not prime
        if(n == 1 || (n>2 && (n % 2 == 0))){ 
            return false;
        }
        for(int i = 3; i <= Math.sqrt(n); i+=2){
            if(n % i == 0){
                return false;
            }
        }
        return true; //n is prime
    }
}