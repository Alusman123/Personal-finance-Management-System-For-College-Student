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
    