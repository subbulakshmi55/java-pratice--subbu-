
import java.util.Scanner;

class test1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age;
        System.out.println("Enter the age: ");
        age = scanner.nextInt();

        if (age > 0) {
            if (age <= 12) {
                System.out.println("you are a child");
            } else {
                System.out.println("you are a teenager");
            }
        } else {
            System.out.println("You are not even born");
        }
    }
}
