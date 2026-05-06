public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(String accNo, String owner, double balance, double overdraftLimit) {
        super(accNo, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > getBalance() + overdraftLimit) {
            System.out.printf("Cannot withdraw - exceeds overdraft limit of Rs %.2f%n", overdraftLimit);
        } else {
            setBalance(getBalance() - amount);
            System.out.printf("Withdrew Rs %.2f -> Balance: Rs %.2f%n", amount, getBalance());
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("       Type: Current | Overdraft Limit: Rs %.2f%n", overdraftLimit);
    }
}