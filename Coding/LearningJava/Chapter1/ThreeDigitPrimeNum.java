package Chapter1;

import FunctionsInJava.FunctionExample1;

/**
 * Write a description of class ThreeDigitPrimeNum here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ThreeDigitPrimeNum
{
    public void printThreeDigitPrimeNumber(){
        System.out.print("\f");
        int i, count = 1 ;
        FunctionExample1 fe = new FunctionExample1();
        System.out.print("\n Printing all two digits prime numbers:\n");
        for(i = 101; i < 999; i++){
            if(fe.isPrime(i)){
                System.out.print(i+" ");
                if(count % 10 == 0){
                    System.out.print("\n");
                }
                count++;
            }
        }
    }
}