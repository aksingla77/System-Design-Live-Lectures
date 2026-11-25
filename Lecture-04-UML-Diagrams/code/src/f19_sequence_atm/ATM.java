package f19_sequence_atm;

public class ATM {
    private final Bank bank;

    public ATM(Bank bank) {
        this.bank = bank;
    }

    // Each call below is one solid arrow in the sequence diagram,
    // each return value is one dashed arrow, and the if/else is the alt box.
    public String withdraw(String cardNumber, int amount) {
        boolean ok = bank.debit(cardNumber, amount);
        if (ok) {
            dispenseCash(amount);
            return "Please take your cash";
        } else {
            return "Insufficient balance";
        }
    }

    private void dispenseCash(int amount) {
        System.out.println("Dispensing Rs " + amount);
    }
}
