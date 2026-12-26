package mathapp;

import java.util.ArrayList;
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
            String question = "Task " + (i + 1) + ". How much is " + a + " + " + b;
            correctAnswersWarmUp1 += round(scanner, question, a + b);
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
            String question = "Task " + (i + 1) + ". How much is " + a + " * " + b + " + " + c + " * " + d;
            correctAnswersWarmUp2 += round(scanner, question, a * b + c * d);
        }

        System.out.println("Good job, " + playerName + "! " +
                "You answered " + correctAnswersWarmUp2 + " out of 5.");
        int totalCorrectAnswersWarmUp = correctAnswersWarmUp1 + correctAnswersWarmUp2;
        System.out.println();
        System.out.println("In total " + totalCorrectAnswersWarmUp + " out of 10.");

        System.out.println("Your session:");
        for (String record : history) {
            System.out.println(record);
        }

        int totalTasks = history.size();
        int percent = (totalCorrectAnswersWarmUp * 100) / totalTasks;
        System.out.println("In total " + totalCorrectAnswersWarmUp + " out of " +
                totalTasks + " (" + percent + "%). See you soon!");
    }

    static boolean isAnswerCorrect(int answer, int correctAnswer) {
        return answer == correctAnswer;
    }

    // Session history: one line per answered task.
    static ArrayList<String> history = new ArrayList<>();


    // Asks a question, reads the answer and checks it.
    // Returns 1 if correct, 0 otherwise.

    static int round(Scanner scanner, String question, int correctAnswer) {
        System.out.print(question + "? ");
        int answer = scanner.nextInt();
        boolean correct = isAnswerCorrect(answer, correctAnswer);
        history.add(question + "? " + answer + (correct ? " - correct" : " - wrong"));
        if (correct) {
            System.out.println("Well done! " + correctAnswer + ".");
            return 1;
        }
        System.out.println("Wrong. Correct answer is " + correctAnswer + ".");
        return 0;
    }
}