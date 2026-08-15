
import java.util.Scanner;

class test7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
// leap year code
        int year;
        System.out.print("Enter a random year:");
        year = scanner.nextInt();
        if (year % 4 == 0) {
            System.out.print("The year is a leap year!");
        } else {
            System.out.print("The year is not a leap year!");
        }
        scanner.close();
    }
};
