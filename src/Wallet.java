import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private final User userOwner;       // for personal wallet
    private final Merchant merchantOwner; // for merchant wallet
    private long balance; // stored in paise/cents
    private final List<Transaction> transactions = new ArrayList<>();

    // Constructor for user wallet
    public Wallet(User owner) {
        this.userOwner = owner;
        this.merchantOwner = null;
    }

    // Constructor for merchant wallet
    public Wallet(User userOwner, Merchant merchantOwner) {
        this.userOwner = userOwner;
        this.merchantOwner = merchantOwner;
    }

    public long getBalance() { return balance; }

    public void addMoney(long amount) {
        balance += amount;
        transactions.add(new Transaction("Add Money", 0, getOwnerId(), amount, "Wallet top-up"));
        System.out.println(getOwnerName() + " wallet credited: " + amount);
    }

    public boolean pay(User toUser, long amount, String note) {
        if (balance < amount) {
            System.out.println("Payment failed! Insufficient balance for " + getOwnerName());
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("Transfer", getOwnerId(), toUser.getId(), amount, note));
        toUser.getWallet().receive(getOwnerId(), amount, note);
        System.out.println(getOwnerName() + " sent " + amount + " to " + toUser.getName());
        return true;
    }

    public boolean payMerchant(Merchant merchant, long amount, String note) {
        if (balance < amount) {
            System.out.println("Payment failed! Insufficient balance for " + getOwnerName());
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("Pay Merchant", getOwnerId(), merchant.getId(), amount, note));
        merchant.getWallet().receive(getOwnerId(), amount, note);
        System.out.println(getOwnerName() + " paid " + amount + " to merchant " + merchant.getName());
        return true;
    }

    private void receive(int fromUserId, long amount, String note) {
        balance += amount;
        transactions.add(new Transaction("Receive", fromUserId, getOwnerId(), amount, note));
    }

    public void showHistory() {
        System.out.println("Transaction history of " + getOwnerName() + ":");
        for (Transaction t : transactions) {
            System.out.println(" " + t);
        }
    }

    private int getOwnerId() {
        return userOwner != null ? userOwner.getId() : merchantOwner.getId();
    }

    private String getOwnerName() {
        return userOwner != null ? userOwner.getName() : merchantOwner.getName();
    }
}
