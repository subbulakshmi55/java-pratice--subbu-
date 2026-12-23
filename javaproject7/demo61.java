package javaproject7;
import java.util.Scanner;
public class demo61 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        System.out.println("Enter a number:");
        n=scanner.nextInt();
    
        if (n%2==0){
            System.out.println("EVEN NUMBER!");


        }
        else{
            System.out.println("ODD NUMBER!");
        }
        

    }
    
    
}
