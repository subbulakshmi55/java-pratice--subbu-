
import java.util.Scanner;

class test6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //checking if a number is divisible by 5 & 10
        int n;
        System.out.println("Enter a number:");
        n = scanner.nextInt();

        if (n % 5 == 0 && n % 10 == 0) {
            System.out.println("THE NUMBER IS DIVISIBLE BY 5 AND 10");
        } else {
            System.out.println("THE NUMBER IS NOT DIVISIBLE BY BOTH 5 AND 10");
        }
        scanner.close();
    }
};
