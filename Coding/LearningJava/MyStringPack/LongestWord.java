package MyStringPack;
import java.util.*;

/**
 * Write a description of class LongestWord here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LongestWord
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String sent, word="", longestWord="";
        int i, index = 0;
        System.out.print("\fEnter sentence: ");
        //added extra space at the end to captrure last word
        sent = sc.nextLine().trim()+" "; 
        for(i = 0; i < sent.length(); i = index + 1){
            index = sent.indexOf(" ", i);
            word = sent.substring(i, index);
            if(word.length() > longestWord.length()){
                longestWord = word;
            }
        }
        System.out.print("\nLongest word: " + longestWord);
        System.out.print("\nNumber of alphabets in longest word: " + 
            longestWord.length());
    }
}