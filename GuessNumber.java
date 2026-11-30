import java.util.Scanner;
import java.util.Random;

public class GuessNumber{
    public static void main ( String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secret = rand.nextInt(100)+1;
        System.out.println("Your Guess Is : ");
        int guess = sc.nextInt();
        System.out.println(guess);
        System.out.println("Secret : " + secret);
    }
}