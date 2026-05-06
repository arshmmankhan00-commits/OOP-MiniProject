public class ProceduralBank {

    static String[] accNums  = new String[10];
    static String[] owners   = new String[10];
    static double[] balances = new double[10];
    static String[] types    = new String[10];
    static int count = 0;

    static void createAccount(String num, String owner, double bal, String type) {
        accNums[count]  = num;
        owners[count]   = owner;
        balances[count] = bal;
        types[count]    = type;
        count++;
        System.out.println("[Procedural] Account created: " + num);
    }

    static void deposit(String num, double amount) {
        for (int i = 0; i < count; i++) {
            if (accNums[i].equals(num)) {
                balances[i] += amount;
                System.out.printf("[Procedural] Deposited Rs %.2f -> Balance: Rs %.2f%n", amount, balances[i]);
                return;
            }
        }
        System.out.println("[Procedural] Account not found.");
    }

    static void withdraw(String num, double amount) {
        for (int i = 0; i < count; i++) {
            if (accNums[i].equals(num)) {
                if (balances[i] >= amount) {
                    balances[i] -= amount;
                    System.out.printf("[Procedural] Withdrew Rs %.2f -> Balance: Rs %.2f%n", amount, balances[i]);
                } else {
                    System.out.println("[Procedural] Insufficient funds.");
                }
                return;
            }
        }
    }

    static void printAll() {
        System.out.println("\n--- Procedural Accounts ---");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-10s %-12s %-10s Rs %.2f%n",
                accNums[i], owners[i], types[i], balances[i]);
        }
    }
}