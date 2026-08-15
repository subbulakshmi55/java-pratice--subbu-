
import java.util.Scanner;

class test6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // biggest of two numbers
        int n1;
        int n2;

        System.out.print("Enter a value for number 1:");
        n1 = scanner.nextInt();
        System.out.print("Enter a value for number 2:");
        n2 = scanner.nextInt();

        scanner.close();

        if (n1 >= n2) {
            System.out.println("THE BIGGEST NUMBER IS: " + n1);
        } else {
            System.out.println("THE BIGGEST NUMBER IS: " + n2);
        }
    }
};
