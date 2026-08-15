
import java.util.Scanner;

class test8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //finding the average

        int n1 = 55;
        int n2 = 11;
        double avg;

        avg = n1 + n2 / 2;
        System.out.print("THE AVERAGE WILL BE:" + avg);
        avg = scanner.nextDouble();

        scanner.close();
    }
};
