package javaproject;
import java.util.Scanner;
public class demo6 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        //VALIDATING AN USERNAME
        String username;
        System.out.print("Enter an username:");
        username=scanner.nextLine();

        if(username.length()<4 || username.length()>12){
            System.out.println("USERNAME MUST CONTAIN ONLY 4-12 LETTERS!");
        }else if(username.contains(" ") || username.contains("_")){
            System.out.println("USERNAME MUST NOT CONTAIN SPACES OR UNDERSCORES!");
        }else{
            System.out.println("Welcome! "  + username);
        }
    }
    
}
