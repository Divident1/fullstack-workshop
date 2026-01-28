
public class BankAccount {
    private static final String BANK_NAME = "MyBank";
    private static int totalAccounts = 0;

    private final int accountNumber;
    private final String holderName;
    private double balance;

    public BankAccount(String holderName, double initialBalance) {
        this.holderName = holderName;
        this.balance = initialBalance;
        this.accountNumber = ++totalAccounts;
    }

    public static String getBankInfo() {
        return BANK_NAME + " - Total Accounts: " + totalAccounts;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Alice", 1000);
        BankAccount acc2 = new BankAccount("Bob", 500);
        System.out.println(BankAccount.getBankInfo());
        // "MyBank - Total Accounts: 2"
    }
}
