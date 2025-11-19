 import java.util.Scanner;

// Class to store each question
class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

// Main class
public class quizapps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create quiz questions
        Question[] quiz = {
            new Question(
                "Which language is used for Android development?",
                new String[]{"1. Java", "2. Python", "3. HTML", "4. C"},
                1
            ),
            new Question(
                "Which data type is used to store decimal numbers?",
                new String[]{"1. int", "2. float", "3. char", "4. boolean"},
                2
            ),
            new Question(
                "Java is a ___ language.",
                new String[]{"1. Compiled", "2. Interpreted", "3. Both", "4. None"},
                3
            )
        };

        int score = 0;

        System.out.println("===== JAVA QUIZ APPLICATION =====\n");

        // Loop through each question
        for (int i = 0; i < quiz.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + quiz[i].question);

            // Show options
            for (String opt : quiz[i].options) {
                System.out.println(opt);
            }

            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt();

            // Check answer
            if (answer == quiz[i].correctAnswer) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + quiz[i].correctAnswer + "\n");
            }
        }

        // Final Score
        System.out.println("===== QUIZ FINISHED =====");
        System.out.println("Your Total Score: " + score + " out of " + quiz.length);

        sc.close();
    }
}
 
    

