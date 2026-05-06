import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String bankName;
    private List<Account> accounts = new ArrayList<>();

    public Bank(String name) {
        this.bankName = name;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("Account registered: " + acc.getAccountNumber());
    }

    public Account findAccount(String accNo) {
        for (Account a : accounts)
            if (a.getAccountNumber().equals(accNo)) return a;
        return null;
    }

    public void printAllAccounts() {
        System.out.println("\n=== " + bankName + " - All Accounts ===");
        for (Account a : accounts)
            a.displayInfo();
    }
}