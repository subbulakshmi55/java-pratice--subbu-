package javaproject5;
import java.util.Random;
import java.util.Scanner;
public class demo41 {
    public static void main(String[] args){
        //ROCK PAPER SCISSORS GAME
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        String[] choice={"rock","paper","scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain="yes";

        do{
        System.out.print("ENTER YOUR CHOICE:");
        playerChoice=scanner.nextLine().toLowerCase();
        if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && 
        !playerChoice.equals("scissors")){
            System.out.println("INVALID CHOICE!");
        }
        computerChoice=choice[random.nextInt(3)];
        System.out.print("COMPUTER'S CHOICE WILL BE:" + computerChoice);
        if(playerChoice.equals("rock") && computerChoice.equals("scissors")||
           playerChoice.equals("paper") && computerChoice.equals("rock")||
           playerChoice.equals("scissors") && computerChoice.equals("paper")){
            System.out.println("I HAVE WON!");
           }
           else if (playerChoice.equals(computerChoice)){
            System.out.println("IT'S A TIE!");
           }
           else{
            System.out.println("COMPUTER HAVE WON!");
           }
        }while(playAgain.equals("yes"));
     
    }
    
}
