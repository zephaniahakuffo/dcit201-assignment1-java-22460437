// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 1: Encapsulation (test program)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000 (valid): " + ama.deposit(8000));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 500 with wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Withdraw -10 (invalid): " + ama.withdraw(-10, "1234"));
        System.out.println("Withdraw 500 with correct PIN: " + ama.withdraw(500, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 1500 to Kofi: " + ama.transfer(kofi, 1500, "1234"));
        System.out.println("Transfer to a null wallet: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to the same wallet: " + ama.transfer(ama, 100, "1234"));

        System.out.println("--- Balance and daily limit ---");
        System.out.println("Kofi withdraws 2000 (balance is 1500): " + kofi.withdraw(2000, "4321"));
        // Ama has already used 500 + 1500 = 2000 of the 5000 limit.
        System.out.println("Ama's balance: " + ama.getBalance());
        System.out.println("Ama withdraws 3500 (total would be 5500): " + ama.withdraw(3500, "1234"));
        System.out.println("Ama withdraws 3000 (total is exactly 5000): " + ama.withdraw(3000, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN: " + kofi.changePin("1111", "5678"));
        System.out.println("New PIN too short: " + kofi.changePin("4321", "56"));
        System.out.println("Valid change: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 100 with old PIN: " + kofi.withdraw(100, "4321"));
        System.out.println("Withdraw 100 with new PIN: " + kofi.withdraw(100, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw Asare", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Asare", "0551234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final state ---");
        System.out.println(ama + ", transactions: " + ama.getTransactionCount());
        System.out.println(kofi + ", transactions: " + kofi.getTransactionCount());
    }
}
