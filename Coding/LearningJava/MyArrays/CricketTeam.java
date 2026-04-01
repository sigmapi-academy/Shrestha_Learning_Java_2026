package MyArrays;
import java.util.*;

/**
 * Write a description of class CricketTeam here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CricketTeam
{
    public static void main(String args[]){
        //Declaration
        String battingOrder[] = new String[11];
        int i;
        //Initializing the array with player name at each batting position

        battingOrder[0] = "Player-1 Opener";
        battingOrder[1] = "Player-2 ";
        battingOrder[2] = "Player-3 ";
        battingOrder[3] = "Player-4 ";
        battingOrder[4] = "Player-5 ";
        battingOrder[5] = "Player-6 ";
        battingOrder[6] = "Player-7 ";
        battingOrder[7] = "Player-8 ";
        battingOrder[8] = "Player-9 ";
        battingOrder[9] = "Player-10 ";
        battingOrder[10] = "Player-11 Tailender ";
        
        //Accessing array elements by index - displaying the batting order
        System.out.print("\fThe batting order for the match: ");
        for(i = 0; i < battingOrder.length; i++){
            System.out.print("\nPosition " + (i+1) + " : " + battingOrder[i]);
        }
        
        int scores[] = new int[11];
        int totalScores = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter scores of each batsman: ");
        for(i = 0; i < scores.length; i++){
            System.out.print("\nEnter the score of batsman ["+(i+1)+"]: ");
            scores[i] = sc.nextInt();
            totalScores += scores[i];
        }
        
        System.out.print("\nPlayes score: ");
        for(i = 0; i < scores.length; i++){
            System.out.print("\nPlayer "+(i+1)+" : "+ scores[i] + " runs");
        }
        System.out.print("\nTotal Team Score: " + totalScores + " runs");
    }
}