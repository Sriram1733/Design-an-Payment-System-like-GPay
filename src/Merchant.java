public class Merchant {
    private final int id;
    private final String name;
    private final Wallet wallet;

    public Merchant(int id, String name) {
        this.id = id;
        this.name = name;
        this.wallet = new Wallet(null, this); // owned by merchant
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Wallet getWallet() { return wallet; }

    @Override
    public String toString() {
        return "Merchant{id=" + id + ", name='" + name + "', balance=" + wallet.getBalance() + "}";
    }
}
