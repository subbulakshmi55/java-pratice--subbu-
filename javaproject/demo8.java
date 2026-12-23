package javaproject;
import java.util.Scanner;
public class demo8 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        //while loop
        String response= " ";

        while(!response.equals("Q")){
            System.out.println("YOU ARE PLAYING A GAME!");
            System.out.print("Type Q to quit:");
            response=scanner.next().toUpperCase();

        }System.out.print("You have quit the game!");
        scanner.close();
    }
    
}
