package javaproject5;
import java.util.Random;
import java.util.Scanner;
public class demo44 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        String[] choices={"rock","paper","scissors"};
        String playerchoice;
        String computerchoice;
        String playagain=" ";

        do{
        System.out.print("ENTER YOUR CHOICE:");
        playerchoice=scanner.nextLine().toLowerCase();
        if(!playerchoice.equals("rock") && !playerchoice.equals("paper")
        && !playerchoice.equals("scissors")){
            System.out.println("INVALID");
            continue;
            
        }
        computerchoice=choices[random.nextInt(1,3)];
        System.out.print("COMPUTER'S CHOICE WILL BE: " + computerchoice);
        if(playerchoice.equals("rock")&& computerchoice.equals("scissors") || 
        playerchoice.equals("paper") && computerchoice.equals("rock")
        || playerchoice.equals("scissors")&& computerchoice.equals("paper")){
            System.out.println("YOU WON!");
        }
        else if(playerchoice.equals(computerchoice)){
            System.out.println("IT'S A TIE");
        }
        else{
            System.out.println("COMPUTER WON!");
        }
        System.out.println("DO YOU WANT TO PLAY AGAIN:");
        playagain=scanner.nextLine().toLowerCase();
    }while(playagain.equals("yes"));
    System.out.println("END OF THE GAME!");
    scanner.close();
        
        
        

    }
    
}
