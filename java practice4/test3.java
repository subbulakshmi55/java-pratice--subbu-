
import java.util.Scanner;

class test3 {

    public static void main(String[] args) {
        //substrings()
        Scanner scanner = new Scanner(System.in);
        String email;
        System.out.println("Enter an email:");
        email = scanner.nextLine();
        if (email.contains("@")) {
            System.out.println("Your email is valid!");

        } else {
            System.out.println("Your email is invalid!");
        }

    }
};
