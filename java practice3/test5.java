
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // LEAP YEAR
        int year;
        System.out.print("Enter a year:");
        year = scanner.nextInt();

        if (year % 4 == 0) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is a non leap year");
        }
    }
};
