import java.util.ArrayList;
import java.util.Scanner;

// Question Class (DSA Object Storage)
class Question {
    String question;
    String[] options;
    int answer;

    Question(String question, String[] options, int answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}

public class SmartAssessment {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Question> questionBank = new ArrayList<>();

    public static void main(String[] args) {

        // Add default questionsstudent@gmail.com
        
        loadQuestions();

        System.out.println("=================================");
        System.out.println(" Welcome to Smart Assessment ");
        System.out.println("=================================");

        login();
    }

    // LOGIN METHOD
    static void login() {
        System.out.print("Enter Email: ");
        String email = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        if ((email.equals("admin@gmail.com") && password.equals("admin123")) ||
            (email.equals("student@gmail.com") && password.equals("student123"))) {

            System.out.println("\nLogin Successful!\n");
            dashboard();
        } else {
            System.out.println("Invalid Login! Try again.\n");
            login();
        }
    }

    // DASHBOARD
    static void dashboard() {
        System.out.println("===== DASHBOARD =====");
        System.out.println("1. Question Bank");
        System.out.println("2. Start Test");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                showQuestionBank();
                break;
            case 2:
                startTest();
                break;
            case 3:
                System.out.println("Thank you!");
                System.exit(0);
            default:
                dashboard();
        }
    }
    // DISPLAY QUESTION BANK
    static void showQuestionBank() {
        System.out.println("\n--- QUESTION BANK ---");
        for (int i = 0; i < questionBank.size(); i++) {
            System.out.println((i + 1) + ". " + questionBank.get(i).question);
        }
        System.out.println();
        dashboard();
    }

    // START TEST
    static void startTest() {
        int score = 0;

        System.out.println("\n--- START TEST ---");

        for (int i = 0; i < questionBank.size(); i++) {
            Question q = questionBank.get(i);

            System.out.println("\nQ" + (i + 1) + ". " + q.question);
            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Your answer: ");
            int userAns = sc.nextInt();

            if (userAns - 1 == q.answer) {
                score++;
            }
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Score: " + score + " / " + questionBank.size());
        System.out.println("==================\n");

        dashboard();
    }

    // ADD 10 EASY DSA QUESTIONS
    static void loadQuestions() {
        questionBank.add(new Question(
                "FIFO is used in?",
                new String[]{"Stack", "Queue", "Tree", "Graph"},
                1));

        questionBank.add(new Question(
                "LIFO is used in?",
                new String[]{"Queue", "Stack", "Array", "List"},
                1));

        questionBank.add(new Question(
                "Which is linear data structure?",
                new String[]{"Tree", "Graph", "Array", "Heap"},
                2));

        questionBank.add(new Question(
                "Which data structure uses push and pop?",
                new String[]{"Queue", "Stack", "Tree", "Graph"},
                1));

        questionBank.add(new Question(
                "Queue deletion happens at?",
                new String[]{"Front", "Rear", "Middle", "End"},
                0));

        questionBank.add(new Question(
                "Which structure uses nodes?",
                new String[]{"Array", "Linked List", "Stack", "Queue"},
                1));

        questionBank.add(new Question(
                "BFS uses which DS?",
                new String[]{"Stack", "Queue", "Array", "Tree"},
                1));

        questionBank.add(new Question(
                "Which is NOT linear?",
                new String[]{"Array", "Stack", "Queue", "Tree"},
                3));

        questionBank.add(new Question(
                "Which DS follows FIFO?",
                new String[]{"Stack", "Queue", "Tree", "Array"},
                1));

        questionBank.add(new Question(
                "Recursion uses?",
                new String[]{"Queue", "Stack", "Array", "List"},
                1));
    }
}