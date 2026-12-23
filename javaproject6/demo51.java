import java.util.Scanner;
public class demo51{
    public static void main(String[] args){
        //SIMPLE CALCULATOR 
        Scanner scanner=new Scanner(System.in);
         String exit;
        do{
        int num1;
        System.out.print("ENTER THE FIRST NUMBER: ");
        num1=scanner.nextInt();
        int num2;
        System.out.print("ENTER THE SECOND NUMBER:");
        num2=scanner.nextInt();
        char operator;
        System.out.println("ENTER AN OPERATOR(+,-,*,%,/):");
        operator=scanner.next().charAt(0);
        if(operator=='+'){
            System.out.println("RESULT=" + (num1+num2));
        }else if(operator=='-'){
            System.out.println("RESULT=" + (num1-num2));
        }else if(operator=='*'){
            System.out.println("RESULT=" + (num1*num2));
        }else if(operator=='%'){
            System.out.println("RESULT=" + (num1%num2));
        }else if(operator=='/'){
            System.out.println("RESULT=" + (num1/num2));
        }else{
            System.out.println("INVALID!");
        }
        System.out.print("DO U WANT TO EXIT?");
        exit=scanner.nextLine().toLowerCase();
    }while(exit.equals("yes"));
    scanner.close();
    }
} 