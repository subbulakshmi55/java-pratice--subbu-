
import java.util.Scanner;

class test3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //COMPOUND INTEREST CALCULATOR
        int principal;
        double rate;
        int timescompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount: $");
        principal = scanner.nextInt();

        System.out.print("Enter the interest rate:");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the number of times to be compounded:");
        timescompounded = scanner.nextInt();

        System.out.print("Enter the number of years it compounded:");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timescompounded, timescompounded * years);
        System.out.print("The compounded interest amount will be:$ " + amount);
        amount = scanner.nextDouble();

        scanner.close();

    }
};
