import java.util.Scanner;
import java.util.Random;

public class demo56 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        // number guessing game
        int number = random.nextInt(1, 100);
        int guess = 0;
        do {
            System.out.print("ENTER YOUR GUESS:");
            guess = scanner.nextInt();
            if (guess < number) {
                System.out.println("TOO LOW!");
            } else if (guess > number) {
                System.out.println("TOO HIGH!");
            } else if (guess == number) {
                System.out.println("YOU GUESSED IT RIGHT!");
            }
        } while (guess != number);

    }

}
