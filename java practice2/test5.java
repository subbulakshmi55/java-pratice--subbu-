
import java.util.Scanner;

class test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Area of a circle
        int radius;
        double pie = 3.14;
        double area;

        System.out.println("Enter a value:");
        radius = scanner.nextInt();
        area = pie * radius * radius;
        System.out.println("Area of the circle will be: " + area + " cm^2");
        scanner.close();
    }
};
