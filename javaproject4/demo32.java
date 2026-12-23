package javaproject4;
import java.util.Scanner;
public class demo32 {
    public static void main(String[] args){

        Scanner scanner=new Scanner(System.in);
        String[] foods;
        int size;
        System.out.print("ENTER THE # OF FOODS:");
        size=scanner.nextInt();
        foods=new String[size];
        for(int i=0;i<foods.length;i++){
            System.out.print("ENTER THE FOODS");
            foods[i]=scanner.nextLine();
            
        }
        for(String food : foods){
            System.out.print(food + " ");
        }
    }
    
}
