import java.util.Scanner;
import java.util.ArrayList;

class Budget {
    private double amount;

    Budget(double amount) {
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }
}

public class BudgetTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        String[] periods = {
            "Prelims", "Midterms", "Prefinals", "Finals"
        };

        double[] expenses = new double[4];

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
            double amount = sc.nextDouble();
    
            if (amount <= 0) {
                System.out.println("Invalid budget!");
                sc.close();
                return;
            }

        Budget budget = new Budget(amount);
        int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Dashboard");
            System.out.println("2. Add Expense");
            System.out.println("3. View Expenses");
            System.out.println("4. Semester Report");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 4:
                    double total = 0;

                    System.out.println("\n===== DASHBOARD =====");
                    System.out.println("User: " + user);
                    System.out.println("Semester: " + semester);

                    for (int i = 0; i < 4; i++) {
                        total += expenses[i];

                        System.out.println("\n" + periods[i]);
                        System.out.printf("Budget: PHP %.2f%n",
                                budget.getAmount() / 4);
                        System.out.printf("Expenses: PHP %.2f%n",
                                expenses[i]);
                        System.out.printf("Remaining: PHP %.2f%n",
                                budget.getAmount() / 4 - expenses[i]);
                    }

                    System.out.printf("\nTotal Budget: PHP %.2f%n",
                            budget.getAmount());
                    System.out.printf("Total Expenses: PHP %.2f%n", total);
                    System.out.printf("Remaining: PHP %.2f%n",
                            budget.getAmount() - total);
                    break;

                case 2:
                    System.out.println("\nChoose Grading Period:");

                    for (int i = 0; i < 4; i++)
                        System.out.println((i + 1) + ". " + periods[i]);

                    System.out.print("Choose: ");
                    int period = sc.nextInt();

                    if (period < 1 || period > 4) {
                        System.out.println("Invalid period!");
                        break;
                                            }

                    sc.nextLine();

                    System.out.print("Expense Type: ");
                    String type = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    System.out.print("Amount: PHP ");
                    double expense = sc.nextDouble();

                    if (expense <= 0) {
                        System.out.println("Invalid amount!");
                        break;
                    }

                    expenses[period - 1] += expense;

                    records.add(periods[period - 1] + " | " +
                            type + " | " + description + " | " +
                            date + " | PHP " + expense);

                    System.out.println("Expense added!");
                    break;

                case 3:
                    System.out.println("\n===== EXPENSE RECORDS =====");

                    if (records.isEmpty())
                        System.out.println("No expenses recorded.");

                    for (String record : records)
                        System.out.println(record);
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
}