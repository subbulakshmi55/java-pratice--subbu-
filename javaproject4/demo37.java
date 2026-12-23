package javaproject4;
import java.util.Scanner;
public class demo37 {
   static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println(oddOrEven(98));


    }static int oddOrEven(int num){
        System.out.print("ENTER A NUMBER:");
        num=scanner.nextInt();
        if(num%2==0){
            System.out.println("EVEN NUMBER!");
        }else{
            System.out.println("ODD NUMBER!");
        }
        return num;
        
        
    }
    
    
}
