package t06_exceptions;

class Wallet {
    private double balance;

    double getBalance() {
        return balance;
    }

    void addMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance += amount;
    }

    void pay(double amount) throws InsufficientBalanceException {    // new
        if (amount > balance) {
            throw new InsufficientBalanceException(amount, balance); // new
        }
        balance -= amount;
    }
}
