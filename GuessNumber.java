import java.util.Scanner;
import java.util.Random;

public class GuessNumber{
    public static void main ( String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secret = rand.nextInt(100)+1;
        int guess = 101;
        int attempts = 0;
        while (secret != guess){
            attempts++;
            System.out.println("Enter your guess: ");
            guess = sc.nextInt();
            if (guess > secret){
                System.out.println("Go Lower");
            }
            else if (guess < secret){
                System.out.println("Go Higher");
            }
        }
        System.out.println("You've Guessed The Secret Correctly");
        System.out.println("Your Attempts : " + attempts);
    }
}