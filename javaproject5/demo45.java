package javaproject5;
import java.util.Random;
import java.util.Scanner;
public class demo45 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        //rock paper scissors game
        String[] choices={ "rock","paper","scissors"};
        String playersChoice;
        String computerChoice;
        String playAgain;
        do{
        System.out.print("ENTER YOUR CHOICE:");
        playersChoice=scanner.nextLine().toLowerCase();
        if(!playersChoice.equals("rock") && !playersChoice.equals("paper") &&
         !playersChoice.equals("scissors")){
            System.out.println("INVALID!");
         }
         computerChoice=choices[random.nextInt(1,3)];
         System.out.print("COMPUTER CHOOSES:" + computerChoice);
         if(playersChoice.equals("rock") && computerChoice.equals("scissors") || 
         playersChoice.equals("paper")&& computerChoice.equals("rock")||
         playersChoice.equals("scissors")&& computerChoice.equals("paper")){
            System.out.println("YOU WIN!");
         }else if(playersChoice.equals(computerChoice)){
            System.out.println("IT'S A TIE!");
         }else{
            System.out.println("COMPUTER WON!");
         }
         System.out.println("DO YOU WISH TO PLAY AGAIN?");
         playAgain=scanner.nextLine().toLowerCase();
        }while(playAgain.equals("yes"));
        System.out.println("the end!");
        scanner.close();


    }
    
}
