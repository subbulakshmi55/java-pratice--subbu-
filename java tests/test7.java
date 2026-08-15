
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name:");
        String name = scanner.nextLine();

        System.out.print("Enter your age:");
        int age = scanner.nextInt();

        System.out.print("What's your gpa?");
        double gpa = scanner.nextDouble();

        System.out.print("Are you a student(true/false)");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("good morning! " + " " + name
        );
        System.out.println(name + " " + "is" + " " + age + " " + "years old!");
        scanner.close();
        System.out.println(name + "'s gpa is " + gpa);

        if (isStudent) {
            System.out.println("Your are a student!");
        } else {
            System.out.println("You are not a student!");
        }
        scanner.close();
    }
};
