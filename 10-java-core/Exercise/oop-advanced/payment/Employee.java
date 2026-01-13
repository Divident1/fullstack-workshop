package payment;

public class Employee implements Payable, Taxable {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public double calculateTax() {
        return salary * Taxable.getTaxRate();
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public void printPaymentInfo() {
        System.out.printf("Employee: %s | Salary: $%.2f | Tax (18%%): $%.2f%n",
                name, salary, calculateTax());
    }
}
