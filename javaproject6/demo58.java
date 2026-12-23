import java.util.Random;
import java.util.Scanner;
public class demo58 {
    public static void main(String[] args){
        //GUESSING AN EVEN NUMBER
        Scanner scanner = new Scanner(System.in);
        Random random=new Random();
        String playAgain=" ";
        do{
        int guess=0;
        System.out.println("ENTER YOUR GUESS:");
        guess=scanner.nextInt();
        int number=0;
        number=random.nextInt(20,100);
        number+=2;
        System.out.print("COMPUTER'S GUESS WOULD BE:"  + number);
        if(guess<number){
            System.out.println("TOO LOW!");
            continue;
        }else if( guess>number){
            System.out.println("TOO HIGH!");
            continue;
        }else if(guess==number){
            System.out.println("YOU GUESSED IT RIGHT!");
            break;
        }
        System.out.println("DO YOU WANT TO PLAY AGAIN?");
        playAgain=scanner.nextLine().toLowerCase();
    }while(guess  != number && playAgain.equals("yes"));



        

        

    }
    
}
