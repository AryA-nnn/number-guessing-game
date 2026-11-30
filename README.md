## Number Guessing Game

In this program the computer picks a secret number from 1 to 100. The player keeps guessing up to 7 attempts. After each wrong guess, the game says "Go Higher" or "Go Lower". When the player guesses correctly or exceeds the 7 attempts limit, the game prints how many attempts it took. 

# How to Run the Code

``` 
javac GuessNumber.java
java GuessNumber
```

# Output

```
PS C:\Users\Asus\java-learning\number-guessing-game> javac GuessNumber.java
PS C:\Users\Asus\java-learning\number-guessing-game> java GuessNumber
Enter your guess:
50
Go Lower
Enter your guess:
40
Go Higher
Enter your guess:
49
Go Lower
Enter your guess:
48
Go Lower
Enter your guess:
45
Go Lower
Enter your guess:
46
Go Lower
Enter your guess:
41
You've Guessed The Secret Correctly
Your Attempts : 7
PS C:\Users\Asus\java-learning\number-guessing-game> javac GuessNumber.java
PS C:\Users\Asus\java-learning\number-guessing-game> java GuessNumber
Enter your guess:
50
Go Higher
Enter your guess:
60
Go Lower
Enter your guess:
59
Go Lower
Enter your guess:
58
Go Lower
Enter your guess:
57
Go Lower
Enter your guess:
56
Go Lower
Enter your guess:
55
Go Lower
You Lose
The Secret was : 53
```