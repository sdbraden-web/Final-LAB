import java.util.Random;

public class Problem1 {

    public static void main(String[] args) {

        Random rand = new Random();

        String[] slots = {"Safe", "Safe", "Safe",
                          "Safe", "Safe", "Eliminated"};

        int num = rand.nextInt(7);

        System.out.printf("Slot: %d%n", num + 1);
        System.out.printf("Result: %d%n", slots[num]);
    }
}