
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter your age:");
        int age = scanner.nextInt();
        System.out.println("good morning! " + " " + name
        );
        System.out.println(name + " " + "is" + " " + age + " " + "years old!");
        scanner.close();
    }
};
