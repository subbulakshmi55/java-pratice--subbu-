
import java.util.Scanner;

class test1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //GRADES OF A STUDENT
        String name;
        System.out.println("ENTER YOUR NAME:");
        name = scanner.nextLine();

        String grade;
        grade = scanner.nextLine();

        int m1;
        System.out.println("ENTER NUMBER1:");
        m1 = scanner.nextInt();

        int n1;
        System.out.println("ENTER NUMBER2:");
        n1 = scanner.nextInt();

        int avg = m1 + n1 / 2;
        System.out.println("THE AVG WILL BE:" + avg);
        avg = scanner.nextInt();

        if (avg >= 80) {
            System.out.println("A " + " will be" + name + "'s grade " + grade + avg);
        } else if (avg >= 70 && avg < 80) {
            System.out.println("B " + " will be" + name + "'s grade " + grade + avg);
        } else if (avg >= 60 && avg < 70) {
            System.out.println("C " + " will be" + name + "'s grade " + grade + avg);
        } else {
            System.out.println("F " + " will be" + name + "'s grade " + grade + avg);
        }
        scanner.close();
    }
};
