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
        int numberCorrectAnswers = 0;

        for (int i = 0; i < 5; i++) {
            int a = random.nextInt(1, 11);
            int b = random.nextInt(1, 11);
            System.out.print("How much is " + a + " + " + b + "? ");
            int answer = scanner.nextInt();
            int correctAnswer = a + b;

            if (isAnswerCorrect(answer, correctAnswer)) {
                System.out.println("Well done! " + correctAnswer + " is correct.");
                numberCorrectAnswers++;
            } else {
                System.out.println("Wrong. " + a + " + " + b + " is " + correctAnswer + ".");
            }
        }

        System.out.println("Good job, " + playerName + "! " +
                "You answered " + numberCorrectAnswers + " out of 5. See you soon!");
    }

    static boolean isAnswerCorrect(int answer, int correctAnswer) {
        return answer == correctAnswer;
    }
}