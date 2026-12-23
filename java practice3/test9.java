
import java.util.Scanner;

class test9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //nested if
        int num;
        System.out.print("Enter a number:");
        num = scanner.nextInt();

        if (num > 0) {
            if (num % 2 == 0) {
                System.out.println("The given number is an even positive number!");
            } else {
                System.out.println("The given number is just a positive number!");
            }
        } else {
            System.out.println("The given number is neither a positive number nor an even number!");
        }
    }
};
