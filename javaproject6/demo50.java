import java.util.Scanner;
public class demo50{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        String password="";
        String correctPassword="SUBBU@#$2008";
        while(!password.equals(correctPassword)){
             System.out.print("ENTER YOUR PASSWORD:");
             password=scanner.nextLine().toUpperCase();
        }
        System.out.println("LOGIN SUCCESSFUL!");
    }
}