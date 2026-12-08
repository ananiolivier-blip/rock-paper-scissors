/*
 * Program: Rock-Paper-Scissors
 * Author: Anani Amaizo
 * Course: CSD402
 * Date: December 7, 2026
 *
 * Description:
 *     The computer randomly picks 1 (Rock), 2 (Paper), or 3 (Scissors).
 *     The user is prompted to enter 1, 2, or 3. The program then displays
 *     both choices and the result (win, lose, or tie).
 */

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    private static final String[] CHOICES = {"", "Rock", "Paper", "Scissors"};

    /** Prompts until the user enters a valid value of 1, 2, or 3. */
    public static int getUserChoice(Scanner scanner) {
        while (true) {
            System.out.print("Enter 1 (Rock), 2 (Paper), or 3 (Scissors): ");
            String entry = scanner.nextLine().trim();
            if (entry.equals("1") || entry.equals("2") || entry.equals("3")) {
                return Integer.parseInt(entry);
            }
            System.out.println("Invalid input. Please enter 1, 2, or 3.");
        }
    }

    /** Returns 0 for a tie, 1 if the user wins, 2 if the computer wins. */
    public static int determineWinner(int user, int computer) {
        if (user == computer) {
            return 0;
        }
        // Rock(1) beats Scissors(3), Paper(2) beats Rock(1), Scissors(3) beats Paper(2)
        if ((user == 1 && computer == 3)
                || (user == 2 && computer == 1)
                || (user == 3 && computer == 2)) {
            return 1;
        }
        return 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== Rock-Paper-Scissors ===");
        int computer = random.nextInt(3) + 1; // 1, 2, or 3
        int user = getUserChoice(scanner);

        System.out.println();
        System.out.println("You chose:      " + CHOICES[user]);
        System.out.println("Computer chose: " + CHOICES[computer]);

        int result = determineWinner(user, computer);
        if (result == 0) {
            System.out.println("Result: It's a tie!");
        } else if (result == 1) {
            System.out.println("Result: You win! " + CHOICES[user] + " beats " + CHOICES[computer] + ".");
        } else {
            System.out.println("Result: You lose! " + CHOICES[computer] + " beats " + CHOICES[user] + ".");
        }

        scanner.close();
    }
}


