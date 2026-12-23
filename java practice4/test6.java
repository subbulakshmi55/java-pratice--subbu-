
import java.util.Scanner;

class test6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //TERNARY OPERATOR TEST
        int number;
        System.out.println("ENTER A NUMBER:);
        number = scanner.nextInt();

        String evenOrOdd = (number % 2 == 0) ? "EVEN NUMBER!" : "ODD NUMBER";
        System.out.println(evenOrOdd);
    }
}
