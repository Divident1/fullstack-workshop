package banking;

public class FixedDepositAccount extends Account {
    private static final double INTEREST_RATE = 0.07;

    public FixedDepositAccount(String holderName, double initialBalance) {
        super(holderName, initialBalance);
    }

    @Override
    public double calculateInterest() {
        return balance * INTEREST_RATE;
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawals are not allowed for Fixed Deposit accounts.");
    }
}
