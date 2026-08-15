
import java.util.Scanner;

class test2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age;
        System.out.print("Enter a age:");
        age = scanner.nextInt();

        //if else if example
        if (age <= 10 && age > 0) {
            System.out.println("YOU ARE A CHILD!");
        } else if (age >= 18) {
            System.out.println("YOU ARE AN ADULT!");
        } else {
            System.out.println("YOU ARE A SPIRIT!");
        }
    }
};
