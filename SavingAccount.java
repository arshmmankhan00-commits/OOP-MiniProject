public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accNo, String owner, double balance, double interestRate) {
        super(accNo, owner, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < 500) {
            System.out.println("Cannot withdraw - minimum balance of Rs 500 required.");
        } else {
            setBalance(getBalance() - amount);
            System.out.printf("Withdrew Rs %.2f -> Balance: Rs %.2f%n", amount, getBalance());
        }
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        setBalance(getBalance() + interest);
        System.out.printf("Interest added: Rs %.2f -> Balance: Rs %.2f%n", interest, getBalance());
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("       Type: Savings | Interest Rate: %.1f%%%n", interestRate);
    }
}