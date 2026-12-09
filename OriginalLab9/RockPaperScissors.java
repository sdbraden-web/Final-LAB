import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    /**
     * Plays rock paper scissors against the computer.
     * @return true if you win, false if you lose
     */
    public boolean rockPaperScissors() {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        String[] choices = {"rock", "paper", "scissors"};

        while (true) {
            System.out.print("Enter rock, paper, or scissors: ");
            String player = input.next();

            int num = rand.nextInt(3);
            String computer = choices[num];

            System.out.println("Computer picked " + computer);

            if (player.equals(computer)) {
                System.out.println("Tie, try again");
            }
            else if (player.equals("rock") && computer.equals("scissors")) {
                return true;
            }
            else if (player.equals("paper") && computer.equals("rock")) {
                return true;
            }
            else if (player.equals("scissors") && computer.equals("paper")) {
                return true;
            }
            else {
                return false;
            }
        }
    }

    /**
     * Runs the game.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();

        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
