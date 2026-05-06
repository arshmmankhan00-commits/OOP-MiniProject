public class Main {
    public static void main(String[] args) {

        // ── PROCEDURAL APPROACH ──
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║  PROCEDURAL APPROACH         ║");
        System.out.println("╚══════════════════════════════╝");

        ProceduralBank.createAccount("P001", "Ali Khan",   5000, "Savings");
        ProceduralBank.createAccount("P002", "Sara Malik", 3000, "Current");
        ProceduralBank.deposit("P001", 2000);
        ProceduralBank.withdraw("P001", 1000);
        ProceduralBank.withdraw("P002", 5000);
        ProceduralBank.printAll();

        // ── OOP APPROACH ──
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  OBJECT-ORIENTED APPROACH    ║");
        System.out.println("╚══════════════════════════════╝");

        Bank bank = new Bank("HBL Demo Bank");

        SavingsAccount s1 = new SavingsAccount("S001", "Ali Khan",   5000, 5.0);
        SavingsAccount s2 = new SavingsAccount("S002", "Ayesha Noor",8000, 4.5);
        CurrentAccount c1 = new CurrentAccount("C001", "Sara Malik", 3000, 2000);

        bank.addAccount(s1);
        bank.addAccount(s2);
        bank.addAccount(c1);

        s1.deposit(2000);
        s1.withdraw(6000);  // blocked - min balance rule
        s1.withdraw(1000);  // allowed
        s1.addInterest();

        c1.withdraw(4000);  // allowed - within overdraft
        c1.withdraw(2000);  // blocked - exceeds overdraft

        bank.printAllAccounts();
    }
}