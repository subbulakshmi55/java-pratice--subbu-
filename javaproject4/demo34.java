package javaproject4;
import java.util.Scanner;
public class demo34 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        String[] fruits={"Apple","Orange","Banana","Pineapple"};
        System.out.print("ENTER A TARGET STRING:");
        String target= scanner.nextLine();
        boolean isFound=false;
        for(int i=0;i<fruits.length;i++){
            if(fruits[i].equals(target)){
                System.out.print("THE INDEX OF THE TARGET STRING WILL BE:" + i);
                isFound=true;
                break;
            }
        }if(!isFound){
            System.out.println("ELEMENT IS NOT FOUND!");
        }
        scanner.close();

    }
    
}
