import java.util.ArrayList;
import java.util.Scanner;

public class Studyhub {

    static Scanner sc = new Scanner(System.in);

    static String username = "";
    static String password = "";
    static boolean isRegistered = false;

    static ArrayList<String> notes = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDYHUB =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();   // consume newline

            if (choice == 1) {
                register();
            }
            else if (choice == 2) {
                login();
            }
            else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }

    static void register() {
        System.out.print("Enter Username: ");
        username = sc.nextLine();

        System.out.print("Enter Password: ");
        password = sc.nextLine();

        isRegistered = true;

        System.out.println("Registration Successful!");
    }

    static void login() {

        if (!isRegistered) {
            System.out.println("Please register first!");
            return;
        }

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful!");
            dashboard();
        } else {
            System.out.println("Invalid Credentials!");
        }
    }

    static void dashboard() {

        while (true) {
            System.out.println("\n===== DASHBOARD =====");
            System.out.println("1. View Subjects");
            System.out.println("2. Add Note");
            System.out.println("3. View Notes");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("\nSubjects:");
                System.out.println("• Data Structures");
                System.out.println("• Web Development");
                System.out.println("• DBMS");
                System.out.println("• Operating Systems");
            }
            else if (choice == 2) {
                System.out.print("Enter note: ");
                String note = sc.nextLine();
                notes.add(note);
                System.out.println("Note Added!");
            }
            else if (choice == 3) {
                if (notes.isEmpty()) {
                    System.out.println("No notes available.");
                } else {
                    System.out.println("\nYour Notes:");
                    for (int i = 0; i < notes.size(); i++) {
                        System.out.println((i + 1) + ". " + notes.get(i));
                    }
                }
            }
            else if (choice == 4) {
                System.out.println("Logged out!");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
