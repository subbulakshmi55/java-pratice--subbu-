import java.util.Scanner;
class demo4{
    public static void main(String[] args){
        //calculator program
        Scanner scanner=new Scanner(System.in);
        double num1;
        double num2;
        char operator;
        double result=0;

        System.out.print("Enter number1:");
        num1=scanner.nextDouble();
        System.out.print("Enter an operator(+,-,*,/,^)");
        operator=scanner.next().charAt(0);
        System.out.print("Enter number2:");
        num2=scanner.nextDouble();

        switch (operator) {
            case '+' -> result=num1+num2;
            case '-' -> result=num1-num2;
            case '*' -> result=num1*num2;
            case '/' -> result=num1/num2;
            case '^' -> result=Math.pow(num1,num2);
            default -> result=0;
            
        }
            System.out.println(result);
            scanner.close();
        
        


    }
}