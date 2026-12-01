import java.util.Scanner;   
public class Guess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = 7; // The number to guess
        int guess;
        System.out.print("Guess a number between 1 and 10: ");
        guess = sc.nextInt();
        if (guess == number) {
            System.out.println("Congratulations! You guessed the correct number.");
        } else {
            System.out.println("Sorry, that's not correct. The correct number was " + number + ".");
        }
        sc.close();
    }
}
