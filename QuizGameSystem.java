import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * A simple console-based Quiz Game System.
 *
 * Features:
 * - Menu-driven navigation
 * - Multiple-choice quiz (A/B/C/D)
 * - Input validation
 * - Score, percentage, and performance remarks
 * - Option to replay quiz
 */
public class QuizGameSystem {

    // Scanner for user input across the whole program.
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        // Main loop to keep showing menu until user exits.
        boolean running = true;

        while (running) {
            showMenu();
            int menuChoice = getMenuChoice();

            // Use switch-case as required.
            switch (menuChoice) {
                case 1:
                    startQuizFlow();
                    break;
                case 2:
                    viewInstructions();
                    break;
                case 3:
                    System.out.println("\nThank you for playing. Goodbye!");
                    running = false;
                    break;
                default:
                    // This default is a safety net (should rarely happen due to validation).
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }

        SCANNER.close();
    }

    /**
     * Displays the main menu.
     */
    private static void showMenu() {
        System.out.println("\n==============================");
        System.out.println("      QUIZ GAME SYSTEM");
        System.out.println("==============================");
        System.out.println("1. Start Quiz");
        System.out.println("2. View Instructions");
        System.out.println("3. Exit");
        System.out.print("Enter your choice (1-3): ");
    }

    /**
     * Reads and validates menu choice input.
     *
     * @return valid menu number (1 to 3)
     */
    private static int getMenuChoice() {
        while (true) {
            String input = SCANNER.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
                // Continue to show validation message below.
            }
            System.out.print("Invalid input. Enter 1, 2, or 3: ");
        }
    }

    /**
     * Shows the instructions to the user.
     */
    private static void viewInstructions() {
        System.out.println("\n========== INSTRUCTIONS ==========");
        System.out.println("1. Select 'Start Quiz' from the menu.");
        System.out.println("2. Each question has 4 options: A, B, C, and D.");
        System.out.println("3. Type only one letter: A, B, C, or D.");
        System.out.println("4. You will see 'Correct!' or 'Wrong!' after each answer.");
        System.out.println("5. Final result shows score, percentage, and remark.");
        System.out.println("==================================");
    }

    /**
     * Controls quiz play + replay loop.
     */
    private static void startQuizFlow() {
        boolean playAgain;

        do {
            int score = startQuiz();
            int totalQuestions = getQuestions().size();
            showResult(score, totalQuestions);
            playAgain = askPlayAgain();
        } while (playAgain);
    }

    /**
     * Runs one full quiz attempt.
     *
     * @return score achieved in this attempt
     */
    private static int startQuiz() {
        List<String> questions = getQuestions();
        List<List<String>> choices = getChoices();
        List<Character> answers = getAnswers();

        int score = 0;

        System.out.println("\nStarting quiz... Good luck!\n");

        // Loop through all questions.
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question " + (i + 1) + ": " + questions.get(i));

            // Display 4 options for current question.
            for (String option : choices.get(i)) {
                System.out.println(option);
            }

            // Get validated answer from user.
            char userAnswer = getValidAnswer();
            char correctAnswer = answers.get(i);

            // Check answer and update score.
            if (userAnswer == correctAnswer) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is " + correctAnswer + ".\n");
            }
        }

        return score;
    }

    /**
     * Reads and validates answer input (A/B/C/D only).
     *
     * @return validated uppercase answer character
     */
    private static char getValidAnswer() {
        while (true) {
            System.out.print("Your answer (A/B/C/D): ");
            String input = SCANNER.nextLine().trim().toUpperCase();

            // Validate single character and allowed options.
            if (input.length() == 1) {
                char answer = input.charAt(0);
                if (answer == 'A' || answer == 'B' || answer == 'C' || answer == 'D') {
                    return answer;
                }
            }

            System.out.println("Invalid input. Please enter only A, B, C, or D.");
        }
    }

    /**
     * Displays final score, percentage and remark.
     *
     * @param score score obtained
     * @param total total number of questions
     */
    private static void showResult(int score, int total) {
        double percentage = (score * 100.0) / total;

        System.out.println("========== QUIZ RESULT ==========");
        System.out.println("Total Score: " + score + "/" + total);
        System.out.printf("Percentage : %.2f%%\n", percentage);

        String remark;
        if (percentage >= 80) {
            remark = "Excellent";
        } else if (percentage >= 50) {
            remark = "Passed";
        } else {
            remark = "Failed";
        }

        System.out.println("Remark     : " + remark);
        System.out.println("=================================");
    }

    /**
     * Asks user if they want to play the quiz again.
     *
     * @return true if yes, false if no
     */
    private static boolean askPlayAgain() {
        while (true) {
            System.out.print("\nDo you want to play again? (Y/N): ");
            String input = SCANNER.nextLine().trim().toUpperCase();

            // Switch-case used for simple yes/no decision.
            switch (input) {
                case "Y":
                    return true;
                case "N":
                    return false;
                default:
                    System.out.println("Invalid input. Please enter Y or N.");
            }
        }
    }

    /**
     * Stores and returns quiz questions.
     *
     * @return list of questions
     */
    private static List<String> getQuestions() {
        return new ArrayList<>(Arrays.asList(
                "What is the capital of France?",
                "Which data type is used to store true/false values in Java?",
                "Which planet is known as the Red Planet?",
                "What does OOP stand for?",
                "Which method is the entry point of a Java program?"
        ));
    }

    /**
     * Stores and returns all options for each question.
     *
     * @return nested list of choices
     */
    private static List<List<String>> getChoices() {
        return new ArrayList<>(Arrays.asList(
                Arrays.asList(
                        "A. Berlin",
                        "B. Madrid",
                        "C. Paris",
                        "D. Rome"
                ),
                Arrays.asList(
                        "A. String",
                        "B. int",
                        "C. boolean",
                        "D. double"
                ),
                Arrays.asList(
                        "A. Venus",
                        "B. Mars",
                        "C. Jupiter",
                        "D. Saturn"
                ),
                Arrays.asList(
                        "A. Object-Oriented Programming",
                        "B. Open Operation Protocol",
                        "C. Order of Program",
                        "D. Option-Oriented Process"
                ),
                Arrays.asList(
                        "A. run()",
                        "B. start()",
                        "C. init()",
                        "D. main()"
                )
        ));
    }

    /**
     * Stores and returns correct answers for each question.
     *
     * @return list of correct answer letters
     */
    private static List<Character> getAnswers() {
        return new ArrayList<>(Arrays.asList('C', 'C', 'B', 'A', 'D'));
    }
}
