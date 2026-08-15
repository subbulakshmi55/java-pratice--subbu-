
import java.util.Scanner;

class test4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //LARGEST OF TWO NUMBERS AND THREE NUMBERS
        int m1;
        int m2;
        int m3;

        System.out.println("ENTER A NUMBER:");
        m1 = scanner.nextInt();
        System.out.println("ENTER A NUMBER:");
        m2 = scanner.nextInt();
        System.out.println("ENTER A NUMBER:");
        m3 = scanner.nextInt();

        if (m1 >= m2 && m1 >= m3) {
            System.out.println("THE LARGEST NUMBER IS: " + m1);
        } else if (m2 >= m1 && m2 >= m3) {
            System.out.println("THE LARGEST NUMBER IS: " + m2);
        } else {
            System.out.println("THE LARGEST NUMBER IS: " + m3);
        }
        scanner.close();

    }
};
