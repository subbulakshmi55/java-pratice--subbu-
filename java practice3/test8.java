
import java.util.Scanner;

class test8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mark;
        System.out.println("ENTER A NUMBER:");
        mark = scanner.nextInt();

        // nested if
        if (mark >= 40) {
            if (mark >= 80) {
                System.out.println("A");
            } else {
                System.out.println("B");
            }
        } else {
            System.out.println("F");
        }
    }
}
