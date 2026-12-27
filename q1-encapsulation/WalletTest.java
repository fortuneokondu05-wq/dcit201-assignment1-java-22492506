// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Question 1: MoMoWallet Test ===");

        // Create two wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0559876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Deposit GHS 6000.00 to Ama: " + ama.deposit(6000.00));
        System.out.println("Deposit GHS -50.00 to Ama: " + ama.deposit(-50.00));
        System.out.println("Deposit GHS 0.00 to Ama: " + ama.deposit(0.00));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw GHS 200.00 (wrong PIN): " + ama.withdraw(200.00, "9999"));

        // 3. Successful withdrawal
        System.out.println("Withdraw GHS 1200.00 (correct PIN): " + ama.withdraw(1200.00, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer GHS 800.00 Ama -> Kojo: " + ama.transfer(kojo, 800.00, "1234"));
        System.out.println("Transfer to null wallet: " + ama.transfer(null, 100.00, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100.00, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw GHS 5000.00 (more than balance): " + ama.withdraw(5000.00, "1234"));

        // 6. Withdrawal that breaks daily limit (already withdrawn 1200 + 800 = 2000; limit is 5000)
        System.out.println("Withdraw GHS 3500.00 (exceeds daily limit): " + ama.withdraw(3500.00, "1234"));

        // 7. PIN change
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to invalid format: " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN to valid new PIN (5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw GHS 100.00 with old PIN: " + ama.withdraw(100.00, "1234"));
        System.out.println("Withdraw GHS 100.00 with new PIN: " + ama.withdraw(100.00, "5678"));

        // 8. Invalid phone number being caught
        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
            System.out.println("ERROR: Invalid phone number was not caught!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // Print both wallets at the end
        System.out.println("\n--- Final Wallet States ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kojo + " | Transactions: " + kojo.getTransactionCount());
    }
}