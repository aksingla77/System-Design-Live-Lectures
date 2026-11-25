package f19_sequence_atm;

public class Account {
    private int balance;

    public Account(int balance) {
        this.balance = balance;
    }

    public boolean withdraw(int amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
