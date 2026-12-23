package javaproject5;
import java.util.Scanner;
public class demo43 {
    public static void main(String[] args){
        //GRADE
        Scanner scanner= new Scanner(System.in);
        String name="Subbu";
        int marks;
        char grade;

        System.out.print("ENTER MARK OF THE STUDENT:");
        marks=scanner.nextInt();
        System.out.print("ENTER THE GRADE:");
        grade=scanner.next().charAt(0);
        
        if(marks>=80){
            System.out.println(name + "'s " + "grade will be " + grade );
        }else if(marks>=60 || marks<=70){
            System.out.println(name + "'s " + "grade will be " + grade);
        }else if(marks>=50 || marks<=70){
            System.out.println(name + "'s " + "grade will be " + grade);
        }else{
            System.out.println(name + "'s " + "grade will be " + grade);
        }
        scanner.close();
    }
    
}
