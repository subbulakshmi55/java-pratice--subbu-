package javaproject7;
import java.util.Scanner;
import java.util.scanner;
public class demo62 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1=0;
        int n2=0;
        int n3=0;
        System.out.println("ENTER NUMBER 1:");
        n1=scanner.nextInt();
        System.out.println("ENTER NUMBER 2:");
        n2=scanner.nextInt();
        System.out.println("ENTER NUMBER 3:");
        n3=scanner.nextInt();
        if (n1>n2 && n1>n3){
            System.out.println(n1+" IS THE LARGEST NUMBER!");
        } else if(n2>n1 && n2>n3){
            System.out.println(n2 + " IS THE LARGEST NUMBER!");
        }else{
            System.out.println(n3 +" IS THE LARGEST NUMBER!");
        }



    }
    
}
