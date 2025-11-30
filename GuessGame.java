package org.example;

import java.util.Random;
import java.util.Scanner;

public class GuessGame {

    static void game() {
        startGame();
    }

    static void startGame() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== Welcome to 'Guess the Number' ===");

        boolean play = true;
        while (play) {
            int maxNum = chooseLevel(sc);
            int secretNum = rand.nextInt(maxNum) + 1;

            playRound(sc, secretNum, maxNum);

            System.out.print("Do you want to play again? (y/n): ");
            String ans = sc.next().trim().toLowerCase();
            play = ans.equals("y") || ans.equals("yes");
        }

        System.out.println("Thank you for playing!");
    }

    static int chooseLevel(Scanner sc) {
        int maxNum = 100;
        while (true) {
            System.out.println("Choose difficulty level:");
            System.out.println("1. Easy (1-50)");
            System.out.println("2. Medium (1-100)");
            System.out.println("3. Hard (1-500)");
            System.out.print("Enter your choice: ");
            int choice = readInt(sc);

            if (choice == 1) {
                maxNum = 50;
                System.out.println("Easy level selected (1-50)");
                break;
            } else if (choice == 2) {
                maxNum = 100;
                System.out.println("Medium level selected (1-100)");
                break;
            } else if (choice == 3) {
                maxNum = 500;
                System.out.println("Hard level selected (1-500)");
                break;
            } else {
                System.out.println("Invalid choice! Please enter 1, 2 or 3.");
            }
        }
        return maxNum;
    }

    static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void playRound(Scanner sc, int secretNum, int maxNum) {
        int attempts = 0;
        boolean guessed = false;

        System.out.println("I have chosen a number from 1 to " + maxNum + ". Try to guess it!");

        while (!guessed) {
            System.out.print("Your guess: ");
            int guess = readInt(sc);
            attempts++;

            if (guess < 1 || guess > maxNum) {
                System.out.println("Your number must be between 1 and " + maxNum + ".");
                continue;
            }

            if (guess == secretNum) {
                System.out.println("Congratulations! You guessed the number: " + secretNum);
                System.out.println("Number of attempts: " + attempts);
                guessed = true;
            } else if (guess < secretNum) {
                System.out.println("Your guess is too low.");
            } else {
                System.out.println("Your guess is too high.");
            }
        }
    }
}