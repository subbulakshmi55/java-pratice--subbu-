import java.util.Scanner;
public class dem054 {
    public static void main(String[] args){
        //SIMPLE CALCULATOR
        Scanner scanner=new Scanner(System.in);
        int a=0;
        int b=0;
        char operator;
        System.out.print("ENTER A NUMBER:");
        a=scanner.nextInt();
        System.out.print("ENTER A NUMBER:");
        b=scanner.nextInt();
        System.out.print("ENTER A OPERATOR:");
        operator=scanner.next().charAt(0);
        if(operator=='+'){
            System.out.println(a+b);
        }else if(operator=='-'){
            System.out.println(a-b);
        }else if(operator=='*'){
            System.out.println(a*b);
        }else if(operator=='/'){
            System.out.println(a/b);
        }else{
            System.out.println("INVALID OPERATOR!");
        }

    }
    
}
