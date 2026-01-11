package banking;

public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.04;
    private static final double MIN_BALANCE = 100.0;

    public SavingsAccount(String holderName, double initialBalance) {
        super(holderName, initialBalance);
    }

    @Override
    public double calculateInterest() {
        return balance * INTEREST_RATE;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal failed: Minimum balance requirement of $" + MIN_BALANCE);
        }
    }
}
