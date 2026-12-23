import java.util.Scanner;
public class demo52 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        String correctPassword="SUBBU@123";
        String password;
        System.out.print("ENTER THE PASSWORD:");
        password=scanner.nextLine();
        if(password.equals(correctPassword)){
            System.out.println("LOGIN SUCCESSFUL!");
        }else{
            System.out.println("WRONG PASSWORD!");
        }
        scanner.close();
    }
    
}
