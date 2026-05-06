public abstract class Account {

    private String accountNumber;
    private String ownerName;
    private double balance;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName()     { return ownerName; }
    public double getBalance()       { return balance; }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited Rs %.2f -> Balance: Rs %.2f%n", amount, balance);
    }

    public abstract void withdraw(double amount);

    public void displayInfo() {
        System.out.printf("Acc: %-10s | Owner: %-12s | Balance: Rs %.2f%n",
                           accountNumber, ownerName, balance);
    }
}