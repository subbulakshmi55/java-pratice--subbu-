package javaoopproject4;
import java.util.Scanner;
public class Bankcustomer {
    Scanner scanner = new Scanner(System.in);
    String name;
    int accNum;
    double balance;

    Bankcustomer(String name,int accNum,double balance){
        this.name=name;
        this.accNum=accNum;
        this.balance=balance;
    }
    double deposit(){
        double depositCash;
        depositCash=scanner.nextDouble();
        System.out.print("ENTER THE AMOUNT OF CASH TO BE DEPOSITED:");
        depositCash=depositCash+balance;
        System.out.print("THE NEW BALANCE WOULD BE:"+ "$" +depositCash);
    }
    double withdrawal(){
        double withdrawCash;
        withdrawCash=scanner.nextDouble();
        System.out.print("ENTER THE AMOUNT OF CASH TO BE WITHDRAWN:");
        withdrawCash=balance-withdrawCash;
        System.out.print("THE NEW BALANCE AFTER WITHDRAWAL WOULD BE:" + withdrawCash);
    } 
 
    
}
