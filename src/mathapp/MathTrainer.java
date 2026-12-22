package mathapp;

import java.util.Scanner;

public class MathTrainer {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Hello! Input your name: ");
        String playerName = scanner.nextLine();
        System.out.println("Hello, " + playerName
                + "! Let's get started.");

        int a = 7;
        int b = 8;
        System.out.print("How much is " + a + " + " + b + "? ");
        int answer = scanner.nextInt();
        int correctAnswer = a + b;

        if (isAnswerCorrect(answer, correctAnswer)) {
            System.out.println("Good job! " + correctAnswer + " is correct.");
        } else {
            System.out.println("Wrong. " + a + " + " + b + " is " + correctAnswer + ".");
        }
    }

    static boolean isAnswerCorrect(int answer, int correctAnswer) {
        return answer == correctAnswer;
    }

}
