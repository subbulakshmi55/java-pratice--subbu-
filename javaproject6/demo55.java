import java.util.Scanner;
import java.util.Random;

public class demo55 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] choices = { "rock", "paper", "scissors" };
        String playersChoice = " ";
        String computersChoice = " ";
        String playAgain = " ";
        do {
            System.out.println("ENTER YOUR CHOICE:");
            playersChoice = scanner.nextLine().toLowerCase();
            computersChoice = choices[random.nextInt(1, 3)];
            System.out.print("COMPUTERS CHOICE WILL BE:" + computersChoice);
            if (!playersChoice.equals("rock") && !playersChoice.equals("paper") &&
                    !playersChoice.equals("scissors")) {
                System.out.println("INVALID!");
                continue;
            }
            if (playersChoice.equals(computersChoice)) {
                System.out.println("TIE!");
            } else if (playersChoice.equals("rock") || computersChoice.equals("scissors")
                    && playersChoice.equals("paper") || computersChoice.equals("rock")
                            && playersChoice.equals("scissors")
                    || computersChoice.equals("paper")) {
                System.out.println("YOU WON!");
            } else {
                System.out.println("COMPUTER WON!");
            }
            System.out.println("DO YOU WISH TO PLAY AGAIN?");
            playAgain = scanner.nextLine().toLowerCase();
        } while (playAgain.equals("yes"));

    }

}
