import java.util.Random;
import java.util.Scanner;

public class RussianRoulette {

    public boolean play() {

        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        String[] slots = {"Safe", "Safe", "Safe",
                          "Safe", "Safe", "Eliminated"};

        int round = 0;

        System.out.println("Welcome to Russian Roulette!");

        while (true) {

            System.out.println("Enter play or quit");
            String choice = scan.next();

            // checks if the player wants to quit
            if (choice.equals("quit")) {
                System.out.println("Rounds completed: " + round);
                return true;
            }

            // picks a random slot
            if (choice.equals("play")) {

                int num = rand.nextInt(6);
                round++;

                System.out.printf("Round %d: %s%n", round, slots[num]);

                if (slots[num].equals("Eliminated")) {
                    System.out.println("Game over!");
                    return false;
                }

            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    public static void main(String[] args) {

        RussianRoulette game = new RussianRoulette();
        game.play();
    }
}