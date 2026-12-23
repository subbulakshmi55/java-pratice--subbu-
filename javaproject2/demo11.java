package javaproject2;
import java.util.Random;
import java.util.Scanner;
public class demo11 {
    public static void main(String[] args){
        //number guessing game
        Random random=new Random();
        Scanner scanner=new Scanner(System.in);
        int guess;
        int attempts=0;
        int randomnumber=random.nextInt(1,11);

        do { 
            System.out.println("Number Guessing Game!");
            System.out.print("Enter your guess:");
            guess=scanner.nextInt();
            attempts++;
            if(guess<randomnumber){
                System.out.println("TOO LOW! TRY AGAIN!");
            }else if(guess>randomnumber){
                System.out.println("TOO HIGH! TRY AGAIN!");
            }else{
                System.out.print("YOU HAVE GUESSED THE CORRECT NUMBER " + randomnumber);
                System.out.println("# OF ATTEMPTS WILL BE: " + attempts);
            }
            
        } while(guess != randomnumber);
        scanner.close();
    }
    
}
