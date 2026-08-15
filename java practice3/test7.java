
import java.util.Scanner;

class test7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //grades of students
        int mark;
        System.out.println("Enter a number:");
        mark = scanner.nextInt();

        if (mark >= 90) {
            System.out.println("GRADE A!");
        } else if (mark >= 80) {
            System.out.println("GRADE B!");
        } else if (mark >= 70) {
            System.out.println("GRADE C!");
        } else {
            System.out.println("FAIL!");
        }
        scanner.close();
    }
};
