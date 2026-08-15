
import java.util.Random;

class test12 {

    public static void main(String[] args) {
        //random numbers
        Random random = new Random();

        int result1;
        int result2;

        result1 = random.nextInt(1, 7);
        result2 = random.nextInt(1, 7);

        System.out.println(result1);
        System.out.println(result2);

        //random numbers(boolean)
        boolean isHeads;
        isHeads = random.nextBoolean();
        if (isHeads) {
            System.out.println("HEADS");
        } else {
            System.out.println("TAILS");
        }

    }
};
