
import java.util.Scanner;

class WeightCalcu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //weight converter

        double weight;
        weight = scanner.nextDouble();
        double newWeight = scanner.nextDouble();
        int choice;

        System.out.println("Enter a choice:");
        choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("CONVERSION OF lbs INTO kg");
            System.out.println("Enter a weight(lbs):");
            newWeight = weight * 0.453592;
            System.out.println(newWeight);
        } else if (choice == 2) {
            System.out.println("CONVERSION OF kg INTO lbs");
            System.out.println("Enter a weight(kg):");
            newWeight = weight * 2.20462;
            System.out.println(newWeight);
        } else {
            System.out.println("Invalid choice");
        }
    }
};
