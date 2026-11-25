package f19_sequence_atm;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public void open(String cardNumber, Account account) {
        accounts.put(cardNumber, account);
    }

    public boolean debit(String cardNumber, int amount) {
        Account account = accounts.get(cardNumber);
        return account.withdraw(amount);
    }
}
