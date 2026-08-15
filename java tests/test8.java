
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        //common issue(int after string)
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age:");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Your favourite color is:");
        String color = scanner.nextLine();

        System.out.println("you are " + " " + age + " " + "years old!");
        System.out.println("You like the color " + " " + color);
        scanner.close();
    }
};
