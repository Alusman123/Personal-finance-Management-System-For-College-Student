import java.util.ArrayList;

public class StudentBudget extends Budget implements Display {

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

        if (records.isEmpty()) {
            System.out.println("No expenses recorded.");
        }

        for (String record : records) {
            System.out.println(record);
        }
    }
}