
import java.util.Scanner;

class test4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String product;
        int quantity;
        int price;
        int total;

        System.out.println("Enter a product:");
        product = scanner.nextLine();
        System.out.println("Enter the quantity:");
        quantity = scanner.nextInt();
        System.out.println("Enter the price of each product:");
        price = scanner.nextInt();
        total = price * quantity;
        System.out.println("The total price would be:$" + total);
        total = scanner.nextInt();

        scanner.close();
    }
};
