package banking;

public class CheckingAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 500.0;

    public CheckingAccount(String holderName, double initialBalance) {
        super(holderName, initialBalance);
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + OVERDRAFT_LIMIT) >= amount) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal failed: Overdraft limit exceeded");
        }
    }
}
