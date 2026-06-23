import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {

    private final String owner;
    private int balance;
    private final LocalDateTime dateOpened;
    private boolean isBlocked;
    private final String number;

    public BankAccount(String owner) {
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be null or empty");
        }
        this.owner = owner;
        this.balance = 0;
        this.dateOpened = LocalDateTime.now();
        this.isBlocked = false;
        this.number = generateNumber();
    }

    private static String generateNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public boolean deposit(int amount) {
        if (isBlocked) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (isBlocked) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (otherAccount == null || otherAccount == this) {
            return false;
        }
        if (this.isBlocked || otherAccount.isBlocked) {
            return false;
        }
        if (amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "owner='" + owner + '\'' +
                ", number='" + number + '\'' +
                ", balance=" + balance +
                ", dateOpened=" + dateOpened +
                ", isBlocked=" + isBlocked +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(balance, that.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getDateOpened() {
        return dateOpened;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public String getNumber() {
        return number;
    }
}