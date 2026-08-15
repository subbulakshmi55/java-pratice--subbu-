
import java.util.Scanner;

class test11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //volume of a circle

        double radius;
        double volume;

        System.out.println("ENTER THE RADIUS: ");
        radius = scanner.nextDouble();
        volume = 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
        System.out.println("THE VOLUME WILL BE: " + volume + " cm^3");
        volume = scanner.nextDouble();

        scanner.close();
    }
};
