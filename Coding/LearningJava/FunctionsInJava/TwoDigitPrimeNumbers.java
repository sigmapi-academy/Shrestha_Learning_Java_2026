package FunctionsInJava;


/**
 * Write a description of class TwoDigitPrimeNumbers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TwoDigitPrimeNumbers
{
    public void printTwoDigitPrimeNumbers(){
        int i;
        FunctionExample1 fe = new FunctionExample1();
        System.out.print("\n Printing all two digits prime numbers:\n");
        for(i = 11; i < 99; i++){
            if(fe.isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
}