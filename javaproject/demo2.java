package javaproject;
import java.util.Scanner;
public class demo2 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        double temp;
        double newTemp;
        String unit;

        System.out.println("Enter a temperature:");
        temp=scanner.nextDouble();
        System.out.println("Enter the type of conversion:");
        unit=scanner.next().toUpperCase();

        newTemp=(unit.equals("C"))? (temp-32)*5/9 : (temp*9/5)+32;
        System.out.printf("%.1f %s",newTemp,unit);
        scanner.close();
    }
}
