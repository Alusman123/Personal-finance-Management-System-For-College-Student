import java.util.Scanner;
import java.util.ArrayList;


enum Period {
    PRELIMS, MIDTERMS, PREFINALS, FINALS
}


interface Display {
    void dashboard();
}


abstract class Budget {

    
    private double amount;

    
    Budget(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    abstract void dashboard();
}


class StudentBudget extends Budget implements Display {

    private double[] expenses = new double[4];
    private ArrayList<String> records = new ArrayList<>();

    StudentBudget(double amount) {
        super(amount);
    }

    
    void addExpense(int period, double amount) {
        expenses[period] += amount;
    }

    void addExpense(int period, double amount, String details) {
        addExpense(period, amount);
        records.add(Period.values()[period] + " | " +
                    details + " | PHP " + amount);
    }

    
    @Override
    public void dashboard() {

        double total = 0;
        double budget = getAmount() / 4;

        System.out.println("\n===== DASHBOARD =====");

        for (Period p : Period.values()) {

            int i = p.ordinal();
            total += expenses[i];

            System.out.println("\n" + p);
            System.out.printf("Budget: PHP %.2f%n", budget);
            System.out.printf("Expenses: PHP %.2f%n", expenses[i]);
            System.out.printf("Remaining: PHP %.2f%n",
                              budget - expenses[i]);
        }
        System.out.printf("\nTotal Budget: PHP %.2f%n", getAmount());
        System.out.printf("Total Expenses: PHP %.2f%n", total);
        System.out.printf("Remaining: PHP %.2f%n",
                          getAmount() - total);
    }

    
    void showExpenses() {
        System.out.println("\n===== EXPENSE RECORDS =====");

        if (records.isEmpty())
            System.out.println("No expenses recorded.");

        for (String record : records)
            System.out.println(record);
    }
}

public class BudgetTracker {

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== PERSONAL FINANCE MANAGER ===");

        System.out.print("User: ");
        String user = sc.nextLine();

        System.out.print("6-digit PIN: ");
        String pin = sc.nextLine();

        if (!pin.matches("[0-9]{6}")) {
            System.out.println("Invalid PIN!");
            sc.close();
            return;
        }

        System.out.print("Semester (1st/2nd): ");
        String semester = sc.nextLine();

        System.out.print("Semester Budget: PHP ");
        double amount = readNumber(sc);

        if (amount <= 0) {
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

                    for (Period p : Period.values())
                        System.out.println((p.ordinal() + 1) + ". " + p);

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

                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    System.out.print("Amount: PHP ");
                    double expense = readNumber(sc);

                    if (expense <= 0) {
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

    
    static double readNumber(Scanner sc) {
        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}