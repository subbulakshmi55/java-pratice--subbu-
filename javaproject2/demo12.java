package javaproject2;
import java.util.Random;
import java.util.Scanner;
public class demo12 {
    public static void main(String[] args){
        Random random=new Random();
        Scanner scanner=new Scanner(System.in);
        int guess;
        int randomnumber=random.nextInt(1,56);
        int attempts=0;

        do { 
            System.out.print("NUMBER GUESSING GAME!");
            System.out.print("Enter a guess:");
            guess=scanner.nextInt();
            attempts++;
            if(guess<randomnumber){
                System.out.println("TOO LOW! TRY AGAIN!");
            }else if(guess>randomnumber){
                System.out.println("TOO HIGH! TRY AGAIN!");
            }else{
                System.out.println("YOU HAVE GUESSED THE CORRECT NUMBER! " + randomnumber);
                System.out.println("# of attempts will be " + attempts);
            }
        } while (guess != randomnumber);
        scanner.close();
    }
    
}
