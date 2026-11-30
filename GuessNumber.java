import java.util.Scanner;
import java.util.Random;

public class GuessNumber{
    public static void main ( String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secret = rand.nextInt(100)+1;
        int guess = 101;
        int attempts = 0;
        while (secret != guess && attempts < 7){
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
        if (secret == guess){
            System.out.println("You've Guessed The Secret Correctly");
            System.out.println("Your Attempts : " + attempts);
        }
        else {
            System.out.println("You Lose");
            System.out.println("The Secret was : " + secret);
        }
    }
}