
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("good morning! " + " " + name
        );
        scanner.close();
    }
};
