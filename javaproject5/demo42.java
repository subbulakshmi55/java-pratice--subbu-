package javaproject5;
import java.util.Scanner;
public class demo42 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int age;
        System.out.print("ENTER YOUR AGE:");
        age=scanner.nextInt();
        if(age%2==0){
            System.out.println("YOU CAN VOTE!");
        }else{
            System.out.println("YOU CANNOT VOTE!");
        }
        scanner.close();

    }
    
}
