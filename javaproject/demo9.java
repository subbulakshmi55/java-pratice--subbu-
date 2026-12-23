import java.util.Scanner;
public class demo9 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        //while loop
        int age=0;
        System.out.print("Enter your age:");
        age=scanner.nextInt();
        while(age<0){
            System.out.println("Your age cannot be a negative number!");
            System.out.print("Enter your age:");
            age=scanner.nextInt();


         

        }
        System.out.println("You are " + age + " years old!");
        scanner.close();

    }
    
}
