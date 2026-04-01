package MyStringPack;
import java.util.*;


/**
 * Write a description of class OneString here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OneString
{
    public static void main(String[] args){
        String sent;
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter any sentence: ");
        sent = sc.nextLine();
        
        String words[] = sent.split("[\\s.,!]");
        for(String w : words){
            System.out.print("\n"+w);
        }
        System.out.print("\nNumber of words: " + words.length);
    }
}