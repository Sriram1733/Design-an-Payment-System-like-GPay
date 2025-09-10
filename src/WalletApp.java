public class WalletApp {
    public static void main(String[] args) {
        System.out.println("Design an Payment System - GPay");
        System.out.println("--------------------------------");
        User alice = new User(1, "Alice");
        User bob = new User(2, "Bob");
        User charlie = new User(3, "Charlie");

        // Alice adds money
        alice.getWallet().addMoney(200); // ₹200

        // Alice pays Bob ₹50
        alice.getWallet().pay(bob, 50, "Dinner bill");

        // Bob pays Charlie ₹30
        bob.getWallet().pay(charlie, 30, "Gift");

        // Show balances
        System.out.println("\n------------------------ Balances ---------------------------");
        System.out.println(alice);
        System.out.println(bob);
        System.out.println(charlie);

        // Show histories
        System.out.println("\n----------------- Transaction Histories --------------------");
        alice.getWallet().showHistory();
        bob.getWallet().showHistory();
        charlie.getWallet().showHistory();
    }
}