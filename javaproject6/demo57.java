import java.util.Random;
import java.util.Scanner;

public class demo57 {
    public static void main(String[] args){
        //WORD GUESSING GAME
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        String[] words={"starwberry🍓","mango🥭","blueberry🫐","kiwi🥝"};
        String myChoice=" ";
        String computersChoice=" ";
        String playAgain=" ";
        do{
        System.out.print("ENTER YOUR WORD OF CHOICE:");
        myChoice=scanner.nextLine().toLowerCase();
        computersChoice=words[random.nextInt(1,4)];
        System.out.print("COMPUTER's CHOICE WOULD BE:" + computersChoice);
        if(!myChoice.equals(computersChoice)){
            System.out.println("WORDS DID NOT MATCHED!");
        }else if(myChoice.equals(computersChoice)){
            System.out.println("WORDS MATCHED!");
        }
        System.out.println("Do you wish to play again?:");
        playAgain=scanner.nextLine().toLowerCase();
    }while(playAgain.equals("yes"));
    System.out.println("END OF THE GAME!");
    }

}
