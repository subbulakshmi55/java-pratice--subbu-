package javaproject3;
import java.util.Scanner;
public class demo26 {
   static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args){

        //Banking program

        double balance=0;
        boolean isRunning=true;
        int choice;
        while(isRunning){
             System.out.println("BANKING PROGRAM!");
             System.out.println("1.SHOW BALANCE");
             System.out.println("2.DEPOSIT");
             System.out.println("3.WITHDRAW");
             System.out.println("4.EXIT");
             System.out.print("ENTER A CHOICE (1-4):");
             choice=scanner.nextInt();
        switch(choice){
            case 1 -> showbalance(balance);
            case 2 -> balance= balance+ acceptdeposit(balance);
            case 3 -> balance=balance-withdraw(balance);
            case 4 -> isRunning=false;
            default -> System.out.println("INVALID CHOICE");

        }

        }
        System.out.println("END OF BANKING PROGRAM😒");

       

        
    }
    static void showbalance(double balance){
        System.out.printf("$%.2f\n",balance);
    
    }
    static double acceptdeposit(double balance){
        double amount;
        System.out.print("ENTER THE AMOUNT TO BE DEPOSITED:$");
        amount=scanner.nextDouble();
        
        if(amount<0){
            System.out.println("AMOUNT CANNOT BE NEGATIVE!");
            return 0;
        }else{
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.print("ENTER THE AMOUNT TO BE WITHDRAWN:$");
        amount=scanner.nextDouble();

        if(amount>balance){
            System.out.println("INSUFFICIENT FUNDS!");
            return 0;
        }else if (amount<0){
            System.out.println("AMOUNT CANNOT BE NEGATIVE!");
            return 0;
        }else{
            return amount;
        }
    }
    

    
    

    
}
