
import java.util.Scanner;

public class Problem2 {

    public static void wordStats(String input) {
        for (int i = 0; i < input.length(); i++) {
            System.out.printf(
                "The %dth character that is %.2f of the way through %s is %c%n",
                i + 1,
                (double) (i + 1) / input.length(),
                input,
                input.charAt(i)
            );
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        wordStats(word);
        scanner.close();
    }
}

