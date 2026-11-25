package f19_sequence_atm;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.open("1111-2222", new Account(800));
        ATM atm = new ATM(bank);

        System.out.println(atm.withdraw("1111-2222", 500));
        System.out.println(atm.withdraw("1111-2222", 500));
    }
}
