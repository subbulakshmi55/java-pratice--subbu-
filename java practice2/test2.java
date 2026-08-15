
import java.util.Scanner;

class test2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun;
        String adjective2;
        String verb;

        System.out.println("Enter an adjective (description):");
        adjective1 = scanner.nextLine();
        System.out.println("Enter a noun(name):");
        noun = scanner.nextLine();
        System.out.println("Enter an adjective(2):");
        adjective2 = scanner.nextLine();
        System.out.println("Enter a verb(action word ending in ing):");
        verb = scanner.nextLine();

        System.out.println("Yesterday, I went to a " + adjective1 + " icecream shop!");
        System.out.println("I saw a tiny " + noun + " there.");
        System.out.println("The " + noun + "was so " + adjective2);
        System.out.println("It was " + verb + " here and there~");

        scanner.close();
    }
};
