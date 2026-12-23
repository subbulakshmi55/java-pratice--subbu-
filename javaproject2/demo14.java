package javaproject2;
import java.util.Scanner;
public class demo14 {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        System.out.print("ENTER HOW MANY TIMES YOU WANT TO LOOP:");
        int max=scanner.nextInt();
        for(int i=1; i<=max; i++){
            System.out.println(i);
        }
        scanner.close();

    }
    
}
