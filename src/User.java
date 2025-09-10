public class User {
    private final int id;
    private final String name;
    private final Wallet wallet;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.wallet = new Wallet(this);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Wallet getWallet() {
        return wallet;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', balance=" + wallet.getBalance() + "}";
    }
}
