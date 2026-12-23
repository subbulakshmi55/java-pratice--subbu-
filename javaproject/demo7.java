package javaproject;
import java.util.Scanner;
public class demo7 {
    public static void main(String[] args){
        //while loop

        Scanner scanner= new Scanner (System.in);
        String name=" ";
        while(name.isEmpty()){
            System.out.print("Enter your name:");
            name=scanner.nextLine();
        }
        System.out.println("Hello! " + name);
        }
        
    }
    

