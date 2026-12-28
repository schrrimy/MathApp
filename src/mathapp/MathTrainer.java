package mathapp;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MathTrainer {

    static final int TASKS_PER_PART = 5;
    static final int TOTAL_TASKS = 2 * TASKS_PER_PART;
    static final int MIN_NUMBER = 1;
    static final int MAX_NUMBER = 10;

    // Session history: one line per answered task.
    static ArrayList<String> history = new ArrayList<>();

    public static void main(String[] args) {

        // hello messages
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hello! Input your name: ");
        String playerName = scanner.nextLine();
        System.out.println("Hello, " + playerName
                + "! Let's get started.");

        Random random = new Random();

        // choosing mode
        System.out.println("Choose mode (input number only):");
        System.out.println("1 - Warm Up");
        System.out.println("2 - EGE (Easy)");
        System.out.println("3 - EGE (Hard)");

        int mode = scanner.nextInt();

        int correctAnswers = 0;

        if (mode == 1) {
            correctAnswers = warmUp(scanner, random);
        } else if (mode == 2) {
            correctAnswers = egeEasy(scanner, random);
        } else if (mode == 3) {
            correctAnswers = egeHard(scanner, random);
        }

        System.out.println("Good job, " + playerName + "! " +
                "You answered " + correctAnswers + " out of " + TOTAL_TASKS + ".");
        System.out.println();

        int totalTasks = history.size();
        int percent = (correctAnswers * 100) / totalTasks;
        System.out.println("Your session:");
        for (String record : history) {
            System.out.println(record);
        }
        System.out.println("In total " + correctAnswers + " out of " +
                totalTasks + " (" + percent + "%). See you soon!");
    }

    // === Warm Up. (a + b) and (a * b + c * d) tasks. ===
    static int warmUp(Scanner scanner, Random random) {

        int correctAnswers = 0;

        for (int i = 0; i < TOTAL_TASKS; i++) {
            String question;
            int correctAnswer;

            if (i < TASKS_PER_PART) {
                int a = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                int b = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                question = "Task " + (i + 1) + ". How much is " + a + " + " + b;
                correctAnswer = a + b;
            } else {
                int a = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                int b = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                int c = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                int d = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
                question = "Task " + (i + 1) + ". How much is " + a + " * " + b + " + " + c + " * " + d;
                correctAnswer = a * b + c * d;
            }

            correctAnswers += round(scanner, question, correctAnswer);
        }
        return correctAnswers;
    }

    static int egeEasy(Scanner scanner, Random random) {
        int correctAnswers = 0;
        return correctAnswers;
    }

    static int egeHard(Scanner scanner, Random random) {
        int correctAnswers = 0;
        return correctAnswers;
    }

    static boolean isAnswerCorrect(int answer, int correctAnswer) {
        return answer == correctAnswer;
    }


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