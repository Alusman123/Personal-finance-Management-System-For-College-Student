import java.util.Scanner;
import java.io.Console;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class BudgetTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== PERSONAL FINANCE MANAGER ===");

        System.out.print("User: ");
        String user = sc.nextLine();

        // PIN VALIDATION
        String pin;
        Console console = System.console();

        if (console != null) {
            char[] password = console.readPassword("6-digit PIN: ");
            pin = new String(password);
            java.util.Arrays.fill(password, '\0');
        } else {
            System.out.print("6-digit PIN: ");
            pin = sc.nextLine();
        }

        if (!pin.matches("[0-9]{6}")) {
            System.out.println("Invalid PIN!");
            sc.close();
            return;
        }

        // SEMESTER VALIDATION
        System.out.print("Semester (1st/2nd): ");
        String semester = sc.nextLine();

        if (!semester.equals("1st") && !semester.equals("2nd")) {
            System.out.println("Invalid semester!");
            sc.close();
            return;
        }

        System.out.print("Semester Budget: PHP ");
        double amount = readNumber(sc);

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid budget!");
            sc.close();
            return;
        }

        StudentBudget student = new StudentBudget(amount);

        int choice;

        do {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Dashboard");
            System.out.println("2. Add Expense");
            System.out.println("3. View Expenses");
            System.out.println("4. Semester Report");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = (int) readNumber(sc);

            switch (choice) {

                case 1:
                    student.dashboard();
                    break;

                case 2:

                    System.out.println("\nChoose Grading Period:");

                    for (Period p : Period.values()) {
                        System.out.println((p.ordinal() + 1) + ". " + p);
                    }

                    System.out.print("Choose: ");
                    int period = (int) readNumber(sc);

                    if (period < 1 || period > 4) {
                        System.out.println("Invalid period!");
                        break;
                    }

                    System.out.print("Expense Type: ");
                    String type = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    // DATE VALIDATION
                    System.out.print("Date (MM/DD/YYYY): ");
                    String date = sc.nextLine();

                    if (!validDate(date)) {
                        System.out.println("Invalid date!");
                        break;
                    }

                    // AMOUNT VALIDATION
                    System.out.print("Amount: PHP ");
                    double expense = readNumber(sc);

                    if (expense <= 0 || !Double.isFinite(expense)) {
                        System.out.println("Invalid amount!");
                        break;
                    }

                    student.addExpense(period - 1, expense,
                            type + " | " + description + " | " + date);

                    System.out.println("Expense added!");
                    break;

                case 3:
                    student.showExpenses();
                    break;

                case 4:
                    System.out.println("\n===== SEMESTER REPORT =====");
                    System.out.println("User: " + user);
                    System.out.println("Semester: " + semester);
                    student.dashboard();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    // CHECK IF AMOUNT IS A VALID NUMBER
    static double readNumber(Scanner sc) {
        try {
            String input = sc.nextLine();

            if (!input.matches("[0-9]+(\\.[0-9]+)?")) {
                return -1;
            }

            return Double.parseDouble(input);

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // CHECK IF DATE IS VALID
    static boolean validDate(String date) {
        try {
            DateTimeFormatter format = DateTimeFormatter
                    .ofPattern("MM/dd/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

            LocalDate.parse(date, format);
            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }
}