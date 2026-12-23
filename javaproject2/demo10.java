package javaproject2;
import java.util.Scanner;
public class demo10 {
    public static void main(String[] args){
        // while & do while loops
        Scanner scanner=new Scanner(System.in);
        int number=0;
       do{
            System.out.print("Enter a number between 1-10:");
            number=scanner.nextInt();
        } while(number<1 || number>10);
        System.out.println("your number is " + number);
        scanner.close();

    }
    
}
