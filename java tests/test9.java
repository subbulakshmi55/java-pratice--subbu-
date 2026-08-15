
import java.util.Scanner;

class test9 {

    public static void main(String[] args) {
        //calculating the area of a rectangle
        Scanner scanner = new Scanner(System.in);

        int length = 0;
        System.out.println("Enter the length:");
        length = scanner.nextInt();

        int breadth = 0;
        System.out.println("Enter the breadth:");
        breadth = scanner.nextInt();

        int area = 0;
        area = length * breadth;
        System.out.println("the area of the rectangle is: " + " " + area);

        scanner.close();
    }
};
