
import java.util.Scanner;

class test9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // area of a circle 
        double radius;
        double area;

        System.out.print("Enter a radius:");
        radius = scanner.nextDouble();
        area = Math.PI * Math.pow(radius, 2);
        System.out.println("The area will be:" + area);
        area = scanner.nextDouble();

        scanner.close();
    }
};
