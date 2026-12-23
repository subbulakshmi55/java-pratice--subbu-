package javaproject4;
import java.util.Scanner;
public class demo31 {
    public static void main(String[] args){
        //ACCEPTING USER INPUT FOR AN ARRAY
        Scanner scanner=new Scanner(System.in);
        String[] foods=new String[3];
        for(int i=0;i<foods.length;i++){
            System.out.print("ENTER THE FOODS:");
            foods[i]=scanner.nextLine();
        }
        for(String food : foods){
            System.out.print(food + " ");
        }
    }
    
}
