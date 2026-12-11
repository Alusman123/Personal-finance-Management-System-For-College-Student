public abstract class Budget {
    private double amount;

    Budget(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    abstract void dashboard();
}