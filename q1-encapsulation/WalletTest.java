// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 1: Encapsulation in Java


public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        //Valid and invalid deposits
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));

        //Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "0000"));

        //Successful withdrawal
        System.out.println("Successful withdraw (1000): " + ama.withdraw(1000.0, "1234"));

        //Transfer between wallets
        System.out.println("Transfer to Kwame (500): " + ama.transfer(kwame, 500.0, "1234"));

        //Withdrawal larger than balance
        System.out.println("Withdraw > balance (10000): " + ama.withdraw(10000.0, "1234"));

        //Withdrawal breaking daily limit (withdrawnToday is 1500; +4000 = 5500 > 5000)
        System.out.println("Withdraw > daily limit (4000): " + ama.withdraw(4000.0, "1234"));

        //PIN change
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN after change: " + ama.withdraw(100.0, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(100.0, "5678"));

        //Invalid phone number caught
        try {
            new MoMoWallet("Kofi Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        //Print both wallets at the end
        System.out.println("\nFinal Wallet States:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
