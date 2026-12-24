package mathapp;

import java.util.Random;
import java.util.Scanner;

public class MathTrainer {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Hello! Input your name: ");
        String playerName = scanner.nextLine();
        System.out.println("Hello, " + playerName
                + "! Let's get started.");

        Random random = new Random();

        // === Warm Up. (a + b) and (a * b + c * d) tasks. ===

        // Warm Up. 1st part. (a + b) tasks.

        int correctAnswersWarmUp1 = 0;

        for (int i = 0; i < 5; i++) {
            int a = random.nextInt(1, 11);
            int b = random.nextInt(1, 11);
            System.out.print("Task " + (i + 1) + ". How much is " + a + " + " + b + "? ");
            int answer = scanner.nextInt();
            int correctAnswer = a + b;

            if (isAnswerCorrect(answer, correctAnswer)) {
                System.out.println("Well done! " + correctAnswer + " is correct.");
                correctAnswersWarmUp1++;
            } else {
                System.out.println("Wrong. " + a + " + " + b + " is " + correctAnswer + ".");
            }
        }

        System.out.println("Good job, " + playerName + "! " +
                "You answered " + correctAnswersWarmUp1 + " out of 5. Let's move on!");

        // Warm Up. 2nd part. (a * b + c * d) tasks.

        int correctAnswersWarmUp2 = 0;

        for (int i = 5; i < 10; i++) {
            int a = random.nextInt(1, 11);
            int b = random.nextInt(1, 11);
            int c = random.nextInt(1, 11);
            int d = random.nextInt(1, 11);

            System.out.print("Task " + (i + 1) + ". How much is " + a + " * " + b + " + " + c + " * " + d + "? ");
            int answer = scanner.nextInt();
            int correctAnswer = a * b + c * d;

            if (isAnswerCorrect(answer, correctAnswer)) {
                System.out.println("Well done! " + correctAnswer + " is correct.");
                correctAnswersWarmUp2++;
            } else {
                System.out.println("Wrong. " + a + " * " + b + " + " + c + " * " + d + " = " +
                        a * b + " + " + c * d + " = " + correctAnswer + ".");
            }
        }

        System.out.println("Good job, " + playerName + "! " +
                "You answered " + correctAnswersWarmUp2 + " out of 5.");
        int totalCorrectAnswersWarmUp = correctAnswersWarmUp1 + correctAnswersWarmUp2;
        System.out.println();
        System.out.println("In total " + totalCorrectAnswersWarmUp + " out of 10. See you soon!");
    }

    static boolean isAnswerCorrect(int answer, int correctAnswer) {
        return answer == correctAnswer;
    }
}