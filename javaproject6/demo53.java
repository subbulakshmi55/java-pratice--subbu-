import java.util.Scanner;
public class demo53 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("ENTER A VALUE FOR A:");
        System.out.print("ENTER A VALUE FOR B:");
        int a=scanner.nextInt();
        int b=scanner.nextInt();
        System.out.println(add(a,b));
    }
        

    }static void add(int a,int b){
        System.out.println(a+b);
    }static void sub(int a,int b){
        System.out.println(a-b);
    }static void multiply(int a,int b){
        System.out.println(a*b);
    }static void divide(int a,int b){
         System.out.println(a/b);
    
    }
    
}
