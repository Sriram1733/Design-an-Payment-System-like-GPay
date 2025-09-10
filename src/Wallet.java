import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private final User owner;
    private long balance;
    private final List<Transaction> transactions;

    public Wallet(User owner) {
        this.owner = owner;
        this.transactions = new ArrayList<>();
    }

    public long getBalance() {
        return balance;
    }

    public void addMoney(long amount) {
        balance += amount;
        transactions.add(new Transaction("Add Money",0, owner.getId(), amount, "Wallet top-up"));
        System.out.println(owner.getName() + " wallet credited: " + amount);
    }

    public boolean pay(User toUser, long amount, String note) {
        if(balance < amount) {
            System.out.println("Payment failed! Insufficient balance for " + owner.getName());
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("Transfer", owner.getId(), toUser.getId(), amount, note));
        toUser.getWallet().receive(owner.getId(), amount, note);
        System.out.println(owner.getName() + " sent " + amount + " to " + toUser.getName());
        return true;
    }

    private void receive(int fromUserId, long amount, String note) {
        balance += amount;
        transactions.add(new Transaction("Receive", fromUserId, owner.getId(), amount, note));
    }

    public void showHistory() {
        System.out.println("Transaction history of " + owner.getName() + ":");
        for (Transaction t : transactions) {
            System.out.println(" " + t);
        }
    }
}
