
import java.util.Scanner;

class test10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //circumference of a circle

        double radius;
        double circumference;

        System.out.println("Enter the radius:");
        radius = scanner.nextDouble();
        circumference = 2 * Math.PI * radius;
        System.out.println("The circumference will be: " + circumference + " cm");
        circumference = scanner.nextDouble();

        scanner.close();
    }
};
