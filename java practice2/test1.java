
import java.util.Scanner;

class test1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = 0;
        System.out.print("Enter a value:");
        a = scanner.nextInt();
        if (a % 2 == 0) {
            System.out.println("THE NUMBER IS EVEN!");
        } else {
            System.out.println("THE NUMBER IS ODD!");
        }
        scanner.close();
    }
};
