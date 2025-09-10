import java.util.UUID;

public class Transaction {
    private final String id;
    private final String type;
    private final int fromUserId;
    private final int toUserId;
    private final long amount;
    private final String note;

    public Transaction(String type, int fromUserId, int toUserId, long amount, String note) {
        this.id = UUID.randomUUID().toString().substring(0,6);
        this.type = type;
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.amount = amount;
        this.note = note;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", from=" + fromUserId +
                ", to=" + toUserId +
                ", amount=" + amount +
                ", note='" + note + '\'' +
                '}';
    }
}
